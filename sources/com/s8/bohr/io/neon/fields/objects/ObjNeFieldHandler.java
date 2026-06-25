package com.s8.bohr.io.neon.fields.objects;

import java.io.IOException;

import com.s8.bohr.atom.protocol.BOHR_Types;
import com.s8.bohr.io.neon.core.BuildScope;
import com.s8.bohr.io.neon.core.NeObjectTypeFieldsBlock;
import com.s8.bohr.io.neon.core.NeOutbound;
import com.s8.bohr.io.neon.fields.NeFieldHandler;
import com.s8.bohr.io.neon.fields.NeFieldUpdate;
import com.s8.meta.api.bytes.ByteInflow;
import com.s8.meta.api.bytes.ByteOutflow;
import com.s8.meta.api.front.S8FrontObject;


/**
 * 
 *
 * @author Pierre Convert
 * Copyright (C) 2022, Pierre Convert. All rights reserved.
 * 
 */
public class ObjNeFieldHandler<T extends S8FrontObject> extends NeFieldHandler {

	public final static long SIGNATURE =  BOHR_Types.S8OBJECT;

	public @Override long getSignature() { return SIGNATURE; }

	/**
	 * 
	 * @param view
	 */
	public ObjNeFieldHandler(NeObjectTypeFieldsBlock prototype, String name) {
		super(prototype, name);
	}


	@Override
	public void publishEncoding(ByteOutflow outflow) throws IOException {
		outflow.putUInt8(BOHR_Types.S8OBJECT);
	}




	/**
	 * 
	 * @param value
	 * @return
	 */
	public NeFieldUpdate createValue(T value) {
		return new Update(value);
	}



	/**
	 * 
	 * @author pierreconvert
	 *
	 */
	public class Update extends NeFieldUpdate {

		private T value;

		public Update(T value) {
			super();
			this.value = value;
		}


		private boolean checkIfHasDelta(T value) {
			return (this.value == null && value != null) || 
					(this.value != null && value == null) ||
					(this.value != null && value != null && !this.value.vertex.getId().equals(value.vertex.getId()));

		}


		/**
		 * 
		 * @param value
		 */
		public boolean setValue(T value) {
			if(checkIfHasDelta(value)) {
				this.value = value;
				return true;
			}
			else {
				return false;
			}
		}
		
		@Override
		public void publish(NeOutbound outbound, int code, ByteOutflow outflow) throws IOException {
			publishHeader(code, outflow);
			outflow.putStringUTF8(value != null ? value.vertex.getId() : null);
		}


		@Override
		public void parse(NeOutbound inbound, ByteInflow inflow, BuildScope scope) throws IOException {

			// get index
			String index = inflow.getStringUTF8();

			if(index != null) {
				scope.appendBinding(new BuildScope.Binding() {

					@SuppressWarnings("unchecked")
					@Override
					public void resolve(BuildScope scope) throws IOException {
						value = (T) scope.retrieveObject(index);
					}
				});
			}
			else {
				value = null;
			}
		}


		@Override
		public NeFieldHandler getFieldHandler() {
			return ObjNeFieldHandler.this;
		}
	}	
}

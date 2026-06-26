package com.s8.bohr.io.neon.fields.objects;

import java.io.IOException;

import com.s8.bohr.atom.protocol.BOHR_Types;
import com.s8.bohr.io.neon.core.BuildScope;
import com.s8.bohr.io.neon.core.NeBranch;
import com.s8.bohr.io.neon.core.NeObjectTypeFieldsBlock;
import com.s8.bohr.io.neon.core.NeOutbound;
import com.s8.bohr.io.neon.core.NeSerialTypeHandler;
import com.s8.bohr.io.neon.fields.NeFieldHandler;
import com.s8.bohr.io.neon.fields.NeFieldUpdate;
import com.s8.meta.api.bytes.ByteInflow;
import com.s8.meta.api.bytes.ByteOutflow;
import com.s8.meta.api.serial.S8SerialPrototype;
import com.s8.meta.api.serial.S8Serializable;


/**
 * 
 *
 * @author Pierre Convert
 * Copyright (C) 2022, Pierre Convert. All rights reserved.
 * 
 */
public class SerializableArrayNeFieldHandler extends NeFieldHandler {

	public final static long SIGNATURE =  BOHR_Types.ARRAY << 8 & BOHR_Types.SERIAL;

	public @Override long getSignature() { return SIGNATURE; }
	
	

	public SerializableArrayNeFieldHandler(NeObjectTypeFieldsBlock prototype, String name) {
		super(prototype, name);
	}


	@Override
	public void publishEncoding(ByteOutflow outflow) throws IOException {
		outflow.putUInt8(BOHR_Types.ARRAY);
		outflow.putUInt8(BOHR_Types.SERIAL);
		
		/* publish serial signature */
		//for(byte b : serialProto.getSignature()) { outflow.putByte(b); }
	}


	
	/**
	 * 
	 * @param value
	 * @return
	 */
	public NeFieldUpdate createValue(S8Serializable[] value) {
		return new Update(value);
	}



	/**
	 * 
	 * @author pierreconvert
	 *
	 */
	public class Update extends NeFieldUpdate {

		private S8Serializable[] array;
		
		public Update(S8Serializable[] array) {
			super();
			this.array = array;
		}
		
		
		/**
		 * 
		 * @param array2
		 * @return
		 */
		private boolean checkIfHasDelta(S8Serializable[] array2) {
			if(this.array == null && array2 == null) {
				return false;
			}
			else if((this.array != null && array2 == null) || (this.array == null && array2 != null)) {
				return true;
			}
			else { /* this.value != null && value != null */
				int nLeft = this.array.length, nRight = array2.length;
				if(nLeft != nRight) {
					return true;
				}
				else {
					for(int i= 0; i<nLeft; i++) {
						S8Serializable left = this.array[i], right = array2[i];
						if((left == null && right != null) || (left != null && right == null)) {
							return true;
						}
						else if(left != null && right != null) {
							hasDelta2(left, right);
						}
						// else -> false
					}
					return false;
				}
			}
		}
		
		@SuppressWarnings("unchecked")
		private static <S extends S8Serializable> boolean hasDelta2(S8Serializable left, S8Serializable right) {
			S8SerialPrototype<S> leftProto = (S8SerialPrototype<S>) left.getSerialPrototype();
			S8SerialPrototype<S> rightProto = (S8SerialPrototype<S>) right.getSerialPrototype();
			if(leftProto != rightProto || leftProto.hasDelta((S) left, (S)right)) {
				return true;
			}
			else {
				return false;
			}
		}

		
		/**
		 * 
		 * @param value
		 */
		public boolean setValue(S8Serializable[] value) {
			if(checkIfHasDelta(value)) {
				this.array = value;
				return true;
			}
			else {
				return false;
			}
		}
		
		@Override
		public void publish(NeOutbound outbound, int code, ByteOutflow outflow) throws IOException {
			
			
			if(array != null) {
				NeBranch branch = outbound.branch;
				int n = array.length;
				NeSerialTypeHandler[] typeHandlers = new NeSerialTypeHandler[n];
				for(int i=0; i<n; i++) {
					S8Serializable serial = array[i];
					if(serial != null) {
						typeHandlers[i] = branch.getSerialTypeHandlerByProto(serial.getSerialPrototype());	
					}
				}
				
				for(int i=0; i<n; i++) { typeHandlers[i].publish_DECLARE_SERIAL_TYPE(outflow); }
				
				publishHeader(code, outflow);

				outflow.putUInt7x(n);
				for(int i=0; i<n; i++) { 
					S8Serializable value = array[i];
					if(value != null) {
						outflow.putUInt8(0x01);
						outflow.putUInt7x(typeHandlers[i].code);
						outflow.putUInt7x(value.bytecount());
						value.serialize(outflow);		
					}
					else {
						outflow.putUInt8(0x00);
					}
				}
			}
			else {
				publishHeader(code, outflow);
				outflow.putUInt7x(-1);
			}
		}

		
		@Override
		public void parse(NeOutbound inbound, ByteInflow inflow, BuildScope scope) throws IOException {
			int length = (int) inflow.getUInt7x();
			if(length >=0 ) {
				array = new S8Serializable[length];
				for(int i=0; i<length; i++) {
					int props = inflow.getUInt8();
					if(props != 0) {
						long code = inflow.getUInt7x();
						NeSerialTypeHandler typeHandler = inbound.branch.getSerialTypeHandlerByCode(code);
						if(typeHandler == null) { throw new IOException("Failed to retrieve proto for code = 0x"+Long.toHexString(code)); }
						
						long bytecount = inflow.getUInt7x();
						array[i] = typeHandler.prototype.deserialize(inflow, bytecount);	
					}
					else {
						array[i] = null;
					}
				}
			}
			else {
				array = null;
			}
		}


		@Override
		public NeFieldHandler getFieldHandler() {
			return SerializableArrayNeFieldHandler.this;
		}
	}
}

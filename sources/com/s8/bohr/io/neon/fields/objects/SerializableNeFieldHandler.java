package com.s8.bohr.io.neon.fields.objects;

import java.io.IOException;

import com.s8.bohr.atom.protocol.BOHR_Types;
import com.s8.bohr.io.neon.core.BuildScope;
import com.s8.bohr.io.neon.core.NeObjectTypeFieldsBlock;
import com.s8.bohr.io.neon.core.NeOutbound;
import com.s8.bohr.io.neon.core.NeSerialTypeHandler;
import com.s8.bohr.io.neon.fields.NeFieldHandler;
import com.s8.bohr.io.neon.fields.NeFieldUpdate;
import com.s8.meta.api.bytes.ByteInflow;
import com.s8.meta.api.bytes.ByteOutflow;
import com.s8.meta.api.serial.S8Serializable;


/**
 * 
 *
 * @author Pierre Convert
 * Copyright (C) 2022, Pierre Convert. All rights reserved.
 * 
 */
public class SerializableNeFieldHandler extends NeFieldHandler {


	public final static long SIGNATURE = BOHR_Types.SERIAL_EXPLICIT;

	public @Override long getSignature() { return SIGNATURE; }




	public SerializableNeFieldHandler(NeObjectTypeFieldsBlock block, String name) {
		super(block, name);
	}


	@Override
	public void publishEncoding(ByteOutflow outflow) throws IOException {
		outflow.putUInt8(BOHR_Types.SERIAL);

		/* publish serial signature */
		//for(byte b : serialProto.getSignature()) { outflow.putByte(b); }
	}


	/**
	 * 
	 * @param values
	 * @param value
	 */
	public Update createUpdate(S8Serializable value) {
		return new Update(value);
	}




	/**
	 * 
	 * @author pierreconvert
	 *
	 */
	public class Update extends NeFieldUpdate {

		private S8Serializable value;



		public Update(S8Serializable value) {
			super();
			this.value = value;
		}


		@Override
		public void publish(NeOutbound outbound, int code, ByteOutflow outflow) throws IOException {
			if(value != null) {

				NeSerialTypeHandler typeHandler = outbound.branch.getSerialTypeHandlerByProto(value.getSerialPrototype());

				typeHandler.publish_DECLARE_SERIAL_TYPE(outflow);

				publishHeader(code, outflow);
				outflow.putUInt8(0x01);
				outflow.putUInt7x(typeHandler.code);
				outflow.putUInt7x(value.bytecount());
				value.serialize(outflow);
			}
			else {
				publishHeader(code, outflow);
				outflow.putUInt8(0x00);
			}
		}

		@Override
		public void parse(NeOutbound inbound, ByteInflow inflow, BuildScope scope) throws IOException {
			int props = inflow.getUInt8();
			if(props != 0) {
				long typeCode = inflow.getUInt7x();
				NeSerialTypeHandler typeHandler = inbound.branch.getSerialTypeHandlerByCode(typeCode);
				if(typeHandler == null) { throw new IOException("Unknown serial type code: " + typeCode); }
				long bytecount = inflow.getUInt7x();
				value = typeHandler.prototype.deserialize(inflow, bytecount);	
			}
			else {
				value = null;
			}
		}
		

		@Override
		public NeFieldHandler getFieldHandler() {
			return SerializableNeFieldHandler.this;
		}
	}
}

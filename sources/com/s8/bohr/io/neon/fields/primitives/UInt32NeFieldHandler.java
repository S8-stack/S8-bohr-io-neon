package com.s8.bohr.io.neon.fields.primitives;

import java.io.IOException;

import com.s8.bohr.atom.protocol.BOHR_Types;
import com.s8.bohr.io.neon.core.BuildScope;
import com.s8.bohr.io.neon.core.NeObjectTypeFieldsBlock;
import com.s8.bohr.io.neon.core.NeOutbound;
import com.s8.bohr.io.neon.fields.NeFieldHandler;
import com.s8.meta.api.bytes.ByteInflow;
import com.s8.meta.api.bytes.ByteOutflow;


/**
 * 
 *
 * @author Pierre Convert
 * Copyright (C) 2022, Pierre Convert. All rights reserved.
 * 
 */
public class UInt32NeFieldHandler extends PrimitiveNeFieldHandler {

	
	public final static long SIGNATURE = BOHR_Types.UINT32;

	public @Override long getSignature() { return SIGNATURE; }



	public UInt32NeFieldHandler(NeObjectTypeFieldsBlock prototype, String name) {
		super(prototype, name);
	}


	@Override
	public void publishEncoding(ByteOutflow outflow) throws IOException {
		outflow.putUInt8(BOHR_Types.UINT32);
	}

	
	/**
	 * 
	 * @param values
	 * @param value
	 */
	public Update createValue(long value) {
		return new Update(value);
	}
	
	
	/**
	 * 
	 * @author pierreconvert
	 *
	 */
	public class Update extends PrimitiveNeFieldHandler.Update {
		
		private long value;
	
		public Update(long value) {
			super();
			this.value = value;
		}
			
		
		@Override
		public void publish(NeOutbound outbound, int code, ByteOutflow outflow) throws IOException {
			publishHeader(code, outflow);
			outflow.putUInt32(value);
		}
		

		@Override
		public void parse(NeOutbound inbound, ByteInflow inflow, BuildScope scope) throws IOException {
			value = inflow.getUInt32();
		}

		@Override
		public NeFieldHandler getFieldHandler() {
			return UInt32NeFieldHandler.this;
		}
	}
}

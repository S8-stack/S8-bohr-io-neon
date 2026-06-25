package com.s8.bohr.io.neon.fields.primitives;

import java.io.IOException;

import com.s8.bohr.atom.protocol.BOHR_Types;
import com.s8.bohr.io.neon.core.BuildScope;
import com.s8.bohr.io.neon.core.NeObjectTypeFieldsBlock;
import com.s8.bohr.io.neon.core.NeOutbound;
import com.s8.bohr.io.neon.fields.NeFieldHandler;
import com.s8.bohr.io.neon.fields.NeFieldUpdate;
import com.s8.meta.api.bytes.ByteInflow;
import com.s8.meta.api.bytes.ByteOutflow;


/**
 * 
 *
 * @author Pierre Convert
 * Copyright (C) 2022, Pierre Convert. All rights reserved.
 * 
 */
public class Float32NeFieldHandler extends PrimitiveNeFieldHandler {

	
	
	public final static long SIGNATURE = BOHR_Types.FLOAT32;

	public @Override long getSignature() { return SIGNATURE; }



	public Float32NeFieldHandler(NeObjectTypeFieldsBlock prototype, String name) {
		super(prototype, name);
	}


	@Override
	public void publishEncoding(ByteOutflow outflow) throws IOException {
		outflow.putUInt8(BOHR_Types.FLOAT32);
	}
	
	
	/**
	 * 
	 * @param values
	 * @return
	 */
	public float get(NeFieldUpdate wrapper) {
		return ((Value) wrapper).value;
	}
	
	
	/**
	 * 
	 * @param values
	 * @param value
	 */
	public Value createValue(float value) {
		return new Value(value);
	}
	

	
	/**
	 * 
	 * @author pierreconvert
	 *
	 */
	public class Value extends PrimitiveNeFieldHandler.Update {
		
		@Override
		public NeFieldHandler getFieldHandler() {
			return Float32NeFieldHandler.this;
		}
		
		private float value;
	
		public Value(float value) {
			super();
			this.value = value;
		}
		
		@Override
		public void publish(NeOutbound outbound, int code, ByteOutflow outflow) throws IOException {
			publishHeader(code, outflow);
			outflow.putFloat32(value);
		}

		@Override
		public void parse(NeOutbound inbound, ByteInflow inflow, BuildScope scope) throws IOException {
			value = inflow.getFloat32();
		}
		
	}
}

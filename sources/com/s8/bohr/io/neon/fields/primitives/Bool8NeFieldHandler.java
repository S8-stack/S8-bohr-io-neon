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
public class Bool8NeFieldHandler extends PrimitiveNeFieldHandler {

	
	public final static long SIGNATURE = BOHR_Types.BOOL8;

	public @Override long getSignature() { return SIGNATURE; }



	/**
	 * 
	 * @param name
	 */
	public Bool8NeFieldHandler(NeObjectTypeFieldsBlock prototype, String name) {
		super(prototype, name);
	}
	


	@Override
	public void publishEncoding(ByteOutflow outflow) throws IOException {
		outflow.putUInt8(BOHR_Types.BOOL8);
	}
	

	/**
	 * 
	 * @param values
	 * @return
	 */
	public boolean get(NeFieldUpdate wrapper) {
		return ((Value) wrapper).value;
	}
	
	
	/**
	 * 
	 * @param values
	 * @param value
	 */
	public Value createUpdate(boolean value) {
		return new Value(value);
	}
	

	/***
	 * 
	 * @param inflow
	 * @return
	 * @throws IOException
	 */
	public static Boolean parse(ByteInflow inflow) throws IOException {
		return inflow.getBool8();
	}
	


	/**
	 * 
	 * @author pierreconvert
	 *
	 */
	public class Value extends PrimitiveNeFieldHandler.Update {
		
		@Override
		public NeFieldHandler getFieldHandler() {
			return Bool8NeFieldHandler.this;
		}
		

		private boolean value;

		public Value(boolean value) {
			super();
			this.value = value;
		}

		@Override
		public void publish(NeOutbound outbound, int code, ByteOutflow outflow) throws IOException {
			publishHeader(code, outflow);
			outflow.putBool8(value);
		}
		
		@Override
		public void parse(NeOutbound inbound, ByteInflow inflow, BuildScope scope) throws IOException {
			value = inflow.getBool8();
		}
	}
}

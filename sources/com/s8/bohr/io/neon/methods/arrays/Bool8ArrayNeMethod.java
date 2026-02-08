package com.s8.bohr.io.neon.methods.arrays;

import java.io.IOException;

import com.s8.bohr.atom.protocol.BOHR_Types;
import com.s8.bohr.io.neon.core.NeBranch;
import com.s8.bohr.io.neon.core.NeObjectTypeMethodsBlock;
import com.s8.bohr.io.neon.methods.NeMethod;
import com.s8.meta.api.bytes.ByteInflow;
import com.s8.meta.api.flow.S8AsyncFlow;
import com.s8.meta.api.flow.S8FlowException;
import com.s8.meta.api.front.functions.S8FrontFunction;
import com.s8.meta.api.front.functions.arrays.S8FrontFunction_Bool8Array;

/**
 * 
 *
 * @author Pierre Convert
 * Copyright (C) 2022, Pierre Convert. All rights reserved.
 * 
 */
public class Bool8ArrayNeMethod extends NeMethod {


	public interface Lambda {

		public void operate(boolean[] arg);

	}


	public final static long SIGNATURE = (BOHR_Types.ARRAY << 8) & BOHR_Types.BOOL8;

	public @Override long getSignature() { return SIGNATURE; }


	/**
	 * 
	 * @param prototype
	 * @param name
	 */
	public Bool8ArrayNeMethod(NeObjectTypeMethodsBlock prototype, String name, int ordinal) {
		super(prototype, name, ordinal);
	}


	@Override
	public void run(NeBranch branch, S8AsyncFlow flow, ByteInflow inflow, S8FrontFunction function) throws IOException, S8FlowException {
		boolean[] arg = null;
		int length = (int) inflow.getUInt7x();
		if(length >= 0) {
			arg = new boolean[length];
			for(int i=0; i<length; i++) { arg[i] = inflow.getBool8(); }
		}
		((S8FrontFunction_Bool8Array) function).operate(flow, arg);
	}

}

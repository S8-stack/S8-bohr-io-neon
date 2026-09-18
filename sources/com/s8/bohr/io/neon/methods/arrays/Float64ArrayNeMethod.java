package com.s8.bohr.io.neon.methods.arrays;

import java.io.IOException;

import com.s8.bohr.atom.protocol.BOHR_Types;
import com.s8.bohr.io.neon.core.NeBranch;
import com.s8.bohr.io.neon.core.NeObjectTypeMethodsBlock;
import com.s8.bohr.io.neon.methods.NeMethod;
import com.s8.meta.api.bytes.ByteInflow;
import com.s8.meta.api.flow.S8SyncFlow;
import com.s8.meta.api.flow.S8FlowException;
import com.s8.meta.api.front.functions.FrontFunction;
import com.s8.meta.api.front.functions.arrays.Float64ArrayFrontFunction;

/**
 * 
 *
 * @author Pierre Convert
 * Copyright (C) 2022, Pierre Convert. All rights reserved.
 * 
 */
public class Float64ArrayNeMethod extends NeMethod {


	public interface Lambda {

		public void operate(float[] arg);

	}


	public final static long SIGNATURE = (BOHR_Types.ARRAY << 8) & BOHR_Types.FLOAT64;


	public @Override long getSignature() { return SIGNATURE; }


	/**
	 * 
	 * @param prototype
	 * @param name
	 */
	public Float64ArrayNeMethod(NeObjectTypeMethodsBlock prototype, String name, int ordinal) {
		super(prototype, name, ordinal);
	}


	@Override
	public void run(NeBranch branch, S8SyncFlow flow, ByteInflow inflow, FrontFunction function) throws IOException, S8FlowException {
		double[] arg = null;
		int length = (int) inflow.getUInt7x();
		if(length >= 0) {
			arg = new double[length];
			for(int i=0; i<length; i++) { arg[i] = inflow.getFloat64(); }
		
		}
		((Float64ArrayFrontFunction) function).run(flow, arg);
	}


}

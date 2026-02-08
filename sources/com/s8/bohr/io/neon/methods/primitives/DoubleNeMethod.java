package com.s8.bohr.io.neon.methods.primitives;

import java.io.IOException;

import com.s8.bohr.atom.protocol.BOHR_Types;
import com.s8.bohr.io.neon.core.NeBranch;
import com.s8.bohr.io.neon.core.NeObjectTypeMethodsBlock;
import com.s8.bohr.io.neon.methods.NeMethod;
import com.s8.meta.api.bytes.ByteInflow;
import com.s8.meta.api.flow.S8AsyncFlow;
import com.s8.meta.api.flow.S8FlowException;
import com.s8.meta.api.front.functions.S8FrontFunction;
import com.s8.meta.api.front.functions.primitives.S8FrontFunction_Float64;

/**
 * 
 *
 * @author Pierre Convert
 * Copyright (C) 2022, Pierre Convert. All rights reserved.
 * 
 */
public class DoubleNeMethod extends NeMethod {


	public final static long SIGNATURE = BOHR_Types.FLOAT64;

	public @Override long getSignature() { return SIGNATURE; }


	/**
	 * 
	 * @param prototype
	 * @param name
	 */
	public DoubleNeMethod(NeObjectTypeMethodsBlock prototype, String name, int ordinal) {
		super(prototype, name, ordinal);
	}
	

	@Override
	public void run(NeBranch branch, S8AsyncFlow flow, ByteInflow inflow, S8FrontFunction function) throws IOException, S8FlowException {
		double arg = inflow.getFloat64();
		((S8FrontFunction_Float64) function).run(flow, arg);
	}
}

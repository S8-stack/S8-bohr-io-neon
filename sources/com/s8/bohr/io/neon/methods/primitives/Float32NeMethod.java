package com.s8.bohr.io.neon.methods.primitives;

import java.io.IOException;

import com.s8.api.bytes.ByteInflow;
import com.s8.api.flow.S8AsyncFlow;
import com.s8.api.front.functions.S8FrontException;
import com.s8.api.front.functions.S8FrontFunction;
import com.s8.api.front.functions.primitives.S8FrontFunction_Float32;
import com.s8.bohr.atom.protocol.BOHR_Types;
import com.s8.bohr.io.neon.core.NeBranch;
import com.s8.bohr.io.neon.core.NeObjectTypeMethodsBlock;
import com.s8.bohr.io.neon.methods.NeMethod;

/**
 * 
 *
 * @author Pierre Convert
 * Copyright (C) 2022, Pierre Convert. All rights reserved.
 * 
 */
public class Float32NeMethod extends NeMethod {

	public final static long SIGNATURE = BOHR_Types.FLOAT32;
	public @Override long getSignature() { return SIGNATURE; }


	public Float32NeMethod(NeObjectTypeMethodsBlock prototype, String name, int ordinal) {
		super(prototype, name, ordinal);
	}

	@Override
	public void run(NeBranch branch, S8AsyncFlow flow, ByteInflow inflow, S8FrontFunction function) throws IOException, S8FrontException {
		float arg =  inflow.getFloat32();
		((S8FrontFunction_Float32) function).run(flow, arg);
	}
}


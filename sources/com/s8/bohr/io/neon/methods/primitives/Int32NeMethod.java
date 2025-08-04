package com.s8.bohr.io.neon.methods.primitives;

import java.io.IOException;

import com.s8.api.bytes.ByteInflow;
import com.s8.api.flow.S8AsyncFlow;
import com.s8.api.web.functions.NeFunction;
import com.s8.api.web.functions.primitives.Int32NeFunction;
import com.s8.bohr.atom.protocol.BOHR_Types;
import com.s8.bohr.io.neon.core.NeBranch;
import com.s8.bohr.io.neon.core.NeObjectTypeMethodsBlock;
import com.s8.bohr.io.neon.methods.NeMethod;


/**
 * 
 * @author pierreconvert
 *
 */
public class Int32NeMethod extends NeMethod {

	public final static long SIGNATURE = BOHR_Types.INT32;
	
	public @Override long getSignature() { return SIGNATURE; }

	
	public Int32NeMethod(NeObjectTypeMethodsBlock prototype, String name, int ordinal) {
		super(prototype, name, ordinal);
	}

	
	@Override
	public void run(NeBranch branch, S8AsyncFlow flow, ByteInflow inflow, NeFunction lambda) throws IOException {
		int arg =  inflow.getInt32();
		((Int32NeFunction) lambda).run(flow, arg);
	}
}

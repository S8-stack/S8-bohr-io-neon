package com.s8.bohr.io.neon.methods.primitives;

import java.io.IOException;

import com.s8.bohr.atom.protocol.BOHR_Types;
import com.s8.bohr.io.neon.core.NeBranch;
import com.s8.bohr.io.neon.core.NeObjectTypeMethodsBlock;
import com.s8.bohr.io.neon.methods.NeMethod;
import com.s8.meta.api.bytes.ByteInflow;
import com.s8.meta.api.flow.S8SyncFlow;
import com.s8.meta.api.flow.S8FlowException;
import com.s8.meta.api.front.functions.FrontFunction;
import com.s8.meta.api.front.functions.primitives.Int32FrontFunction;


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
	public void run(NeBranch branch, S8SyncFlow flow, ByteInflow inflow, FrontFunction lambda) throws IOException, S8FlowException {
		int arg =  inflow.getInt32();
		((Int32FrontFunction) lambda).run(flow, arg);
	}
}

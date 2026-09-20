package com.s8.bohr.io.neon.methods.primitives;

import java.io.IOException;

import com.s8.api.bytes.ByteInflow;
import com.s8.api.flow.S8FlowException;
import com.s8.api.flow.S8SyncFlow;
import com.s8.api.front.functions.FrontFunction;
import com.s8.api.front.functions.primitives.UInt32FrontFunction;
import com.s8.bohr.atom.protocol.BOHR_Types;
import com.s8.bohr.io.neon.core.NeBranch;
import com.s8.bohr.io.neon.core.NeObjectTypeMethodsBlock;
import com.s8.bohr.io.neon.methods.NeMethod;


/**
 * 
 * @author pierreconvert
 *
 */
public class UInt32NeMethod extends NeMethod {

	public final static long SIGNATURE = BOHR_Types.UINT32;
	
	public @Override long getSignature() { return SIGNATURE; }

	
	public UInt32NeMethod(NeObjectTypeMethodsBlock prototype, String name, int ordinal) {
		super(prototype, name, ordinal);
	}

	@Override
	public void run(NeBranch branch, S8SyncFlow flow, ByteInflow inflow, FrontFunction function) throws IOException, S8FlowException {
		int arg =  inflow.getUInt32();
		((UInt32FrontFunction) function).run(flow, arg);
	}
}

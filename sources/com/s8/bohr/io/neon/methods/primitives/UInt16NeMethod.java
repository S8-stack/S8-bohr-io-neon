package com.s8.bohr.io.neon.methods.primitives;

import java.io.IOException;

import com.s8.api.bytes.ByteInflow;
import com.s8.api.flow.S8AsyncFlow;
import com.s8.api.front.functions.S8FrontException;
import com.s8.api.front.functions.S8FrontFunction;
import com.s8.api.front.functions.primitives.S8FrontFunction_UInt16;
import com.s8.bohr.atom.protocol.BOHR_Types;
import com.s8.bohr.io.neon.core.NeBranch;
import com.s8.bohr.io.neon.core.NeObjectTypeMethodsBlock;
import com.s8.bohr.io.neon.methods.NeMethod;


/**
 * 
 * @author pierreconvert
 *
 */
public class UInt16NeMethod extends NeMethod {

	public final static long SIGNATURE = BOHR_Types.UINT16;
	
	public @Override long getSignature() { return SIGNATURE; }

	
	public UInt16NeMethod(NeObjectTypeMethodsBlock prototype, String name, int ordinal) {
		super(prototype, name, ordinal);
	}

	@Override
	public void run(NeBranch branch, S8AsyncFlow flow, ByteInflow inflow, S8FrontFunction function) throws IOException, S8FrontException {
		int arg =  inflow.getUInt16();
		((S8FrontFunction_UInt16) function).run(flow, arg);
	}
}

package com.s8.bohr.io.neon.methods.zero;

import java.io.IOException;

import com.s8.bohr.atom.protocol.BOHR_Types;
import com.s8.bohr.io.neon.core.NeBranch;
import com.s8.bohr.io.neon.core.NeObjectTypeMethodsBlock;
import com.s8.bohr.io.neon.methods.NeMethod;
import com.s8.meta.api.bytes.ByteInflow;
import com.s8.meta.api.flow.S8SyncFlow;
import com.s8.meta.api.flow.S8FlowException;
import com.s8.meta.api.front.functions.FrontFunction;
import com.s8.meta.api.front.functions.none.VoidFrontFunction;

/**
 * 
 *
 * @author Pierre Convert
 * Copyright (C) 2022, Pierre Convert. All rights reserved.
 * 
 */
public class VoidNeMethod extends NeMethod {


	public interface Lambda {

		public void operate();

	}


	public final static long SIGNATURE = BOHR_Types.VOID;

	public @Override long getSignature() { return SIGNATURE; }


	/**
	 * 
	 * @param prototype
	 * @param name
	 */
	public VoidNeMethod(NeObjectTypeMethodsBlock prototype, String name, int ordinal) {
		super(prototype, name, ordinal);
	}



	@Override
	public void run(NeBranch branch, S8SyncFlow flow, ByteInflow inflow, FrontFunction function) throws IOException, S8FlowException {
		((VoidFrontFunction) function).run(flow);
	}

}

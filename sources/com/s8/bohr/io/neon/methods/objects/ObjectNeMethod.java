package com.s8.bohr.io.neon.methods.objects;

import java.io.IOException;

import com.s8.bohr.atom.protocol.BOHR_Types;
import com.s8.bohr.io.neon.core.NeBranch;
import com.s8.bohr.io.neon.core.NeObjectTypeMethodsBlock;
import com.s8.bohr.io.neon.methods.NeMethod;
import com.s8.meta.api.bytes.ByteInflow;
import com.s8.meta.api.flow.S8AsyncFlow;
import com.s8.meta.api.flow.S8FlowException;
import com.s8.meta.api.front.S8FrontObject;
import com.s8.meta.api.front.S8FrontVertex;
import com.s8.meta.api.front.functions.S8FrontFunction;
import com.s8.meta.api.front.functions.objects.S8FrontFunction_Object;

/**
 * 
 *
 * @author Pierre Convert
 * Copyright (C) 2022, Pierre Convert. All rights reserved.
 * 
 */
public class ObjectNeMethod<T extends S8FrontObject> extends NeMethod {




	public final static long SIGNATURE = BOHR_Types.S8OBJECT;

	public @Override long getSignature() { return SIGNATURE; }


	/**
	 * 
	 * @param prototype
	 * @param name
	 */
	public ObjectNeMethod(NeObjectTypeMethodsBlock prototype, String name, int ordinal) {
		super(prototype, name, ordinal);
	}



	@SuppressWarnings("unchecked")
	@Override
	public void run(NeBranch branch, S8AsyncFlow flow, ByteInflow inflow, S8FrontFunction function) throws IOException, S8FlowException {
		String index = inflow.getStringUTF8();
		S8FrontVertex arg = index != null ? branch.getVertex(index) : null;
		T object = (T) arg.getAttachedObject();
		((S8FrontFunction_Object<T>) function).run(flow, object);
	}
}

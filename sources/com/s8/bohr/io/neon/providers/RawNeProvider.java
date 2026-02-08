package com.s8.bohr.io.neon.providers;

import java.io.IOException;

import com.s8.bohr.io.neon.core.NeObjectTypeProvidersBlock;
import com.s8.meta.api.flow.S8AsyncFlow;
import com.s8.meta.api.flow.S8FlowException;
import com.s8.meta.api.flow.delivery.S8WebResourceGenerator;

/**
 * 
 *
 * @author Pierre Convert
 * Copyright (C) 2022, Pierre Convert. All rights reserved.
 * 
 */
public class RawNeProvider extends NeProvider {


	/**
	 * 
	 * @param prototype
	 * @param name
	 */
	public RawNeProvider(NeObjectTypeProvidersBlock prototype, String name, int ordinal) {
		super(prototype, name, ordinal);
	}


	@Override
	public void run(S8AsyncFlow delivery, S8WebResourceGenerator generator) throws IOException, S8FlowException {
		delivery.deliver(0, generator);
	}
}

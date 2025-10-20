package com.s8.bohr.io.neon.providers;

import java.io.IOException;

import com.s8.api.flow.S8AsyncFlow;
import com.s8.api.flow.delivery.S8WebResourceGenerator;
import com.s8.api.front.functions.S8FrontException;
import com.s8.bohr.io.neon.core.NeObjectTypeProvidersBlock;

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
	public void run(S8AsyncFlow delivery, S8WebResourceGenerator generator) throws IOException, S8FrontException {
		delivery.getFront().deliver(0, generator);
	}
}

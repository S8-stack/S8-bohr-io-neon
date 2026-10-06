package com.s8.bohr.io.neon;

import com.s8.api.S8;
import com.s8.api.meta.S8Module;

/**
 * 
 */
public class S8BohrNeon {

	public final static S8Module MODULE = S8.MODULE_FACTORY.create("S8/S8-bohr-io-neon", S8BohrNeon.class, params -> {
		params.declareWebSources();
	});
}

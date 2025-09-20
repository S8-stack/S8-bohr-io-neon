package com.s8.bohr.io.neon;

import com.s8.meta.modular.S8Module;

/**
 * 
 */
public class S8BohrNeon {

	public final static S8Module MODULE = new S8Module("S8-bohr-io-neon", params -> {
		params.setWebSources("S8-core-bohr-neon");
	});
}

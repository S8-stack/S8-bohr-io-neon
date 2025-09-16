
import com.s8.meta.modular.S8Module;
import com.s8.meta.modular.S8WebSources;

/**
 * @author pierreconvert
 *
 */


@S8Module(target = "S8-bohr-io-neon")
@S8WebSources(webPath = "S8-core-io-neon")
module com.s8.bohr.io.neon {
	

	/* <neon> */
	
	exports com.s8.bohr.io.neon.core;
	
	exports com.s8.bohr.io.neon.fields;
	exports com.s8.bohr.io.neon.fields.primitives;
	exports com.s8.bohr.io.neon.fields.arrays;
	exports com.s8.bohr.io.neon.fields.objects;
	
	

	exports com.s8.bohr.io.neon.providers;
	
	
	exports com.s8.bohr.io.neon.methods;
	exports com.s8.bohr.io.neon.methods.primitives;
	exports com.s8.bohr.io.neon.methods.arrays;
	exports com.s8.bohr.io.neon.methods.objects;
	exports com.s8.bohr.io.neon.methods.zero;
	
	//opens S8-core-bohr-neon;
	
	

	/* </neon> */


requires transitive com.s8.meta;
	requires transitive com.s8.api;
	requires transitive com.s8.bohr.atom;
	requires transitive com.s8.base.io.bytes;
	
}
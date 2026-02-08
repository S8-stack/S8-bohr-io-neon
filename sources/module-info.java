
import com.s8.bohr.io.neon.S8BohrNeon;
import com.s8.meta.env.modular.S8ModuleDescriptor;

/**
 * @author pierreconvert
 *
 */

@S8ModuleDescriptor(def = S8BohrNeon.class)
module com.s8.bohr.io.neon {

	exports com.s8.bohr.io.neon;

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


	requires transitive com.s8.meta.env;
	requires transitive com.s8.meta.api;
	requires transitive com.s8.bohr.atom;
	requires transitive com.s8.base.io.bytes;

}
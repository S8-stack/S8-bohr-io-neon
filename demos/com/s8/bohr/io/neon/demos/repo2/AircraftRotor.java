package com.s8.bohr.io.neon.demos.repo2;

import com.s8.api.front.S8FrontObject;
import com.s8.bohr.io.neon.core.NeBranch;


/**
 * 
 *
 * @author Pierre Convert
 * Copyright (C) 2022, Pierre Convert. All rights reserved.
 * 
 */
public class AircraftRotor extends S8FrontObject {



	public AircraftRotor(NeBranch branch) {
		super(branch, "Aircraft-rotor");

		vertex.inbound().setFloat32Method("pitch", (flow, p) -> {
			flow.runBlock(0, ()-> {
				vertex.outbound().setFloat64Field("pitch^2", p*p);
				//vertex.outbound().setFloat64Field("pitch*radius", p * vertex.outbound().getFloat64Field("radius"));
			});
			flow.getFront().refresh();
		});

	}



	/**
	 * 
	 * @param value
	 */
	public void setPitch(double value) { vertex.outbound().setFloat64Field("pitch", value); }





}

package com.s8.bohr.io.neon.demos.repo2;

import com.s8.bohr.io.neon.core.NeBranch;
import com.s8.meta.api.front.S8FrontObject;


/**
 * 
 *
 * @author Pierre Convert
 * Copyright (C) 2022, Pierre Convert. All rights reserved.
 * 
 */
public class TestNeObject extends S8FrontObject {


	public TestNeObject(NeBranch branch) {
		super(branch, "Test-object");
	}




	public void setRotor(AircraftRotor value) { vertex.outbound().setObjectField("rotor", value); }



	public void setPitch(double value) { vertex.outbound().setFloat64Field("pitch", value); }


	
	public void setYaw(double value) { vertex.outbound().setFloat64Field("yaw", value); }




	/**
	 * 
	 * @param vertices
	 */
	public void setVertexCoordinates(double[] vertices) {
		vertex.outbound().setFloat64ArrayField("vertex-coordinates#12", vertices);
	}


}

package com.s8.bohr.io.neon.core;

import java.io.IOException;

import com.s8.bohr.atom.protocol.BOHR_Keywords;
import com.s8.meta.api.bytes.ByteOutflow;
import com.s8.meta.api.serial.S8SerialPrototype;



/**
 * 
 * 
 * @author Pierre Convert
 * Copyright (C) 2022, Pierre Convert. All rights reserved.
 *
 */
public class NeSerialTypeHandler {


	/**
	 * The name associated to this object type
	 * == JS name
	 */
	public final String outboundTypeName;

	public final long code;

	private boolean isUnpublished;


	/* fields */
	public final S8SerialPrototype<?> prototype;


	public NeSerialTypeHandler(S8SerialPrototype<?> prototype, long code) {
		super();
		this.outboundTypeName = prototype.getFrontType();
		this.code = code;

		/* fields */
		this.prototype = prototype;
		
		isUnpublished = true;
	}




	public final static String RUNTIME_MODFICATION_ERROR_MESSAGE = "Prototype can only be edited at compile time";



	public String getName() {
		return outboundTypeName;
	}



	/**
	 * 
	 * @param outflow
	 * @throws IOException
	 */
	public void publish_DECLARE_SERIAL_TYPE(ByteOutflow outflow) throws IOException {

		if(isUnpublished) {

			// declare type
			outflow.putUInt8(BOHR_Keywords.DECLARE_SERIAL_TYPE);

			/* publish name */
			outflow.putStringUTF8(outboundTypeName);

			/* publish code */
			outflow.putUInt7x(code);

			isUnpublished = false;
		}
	}


}

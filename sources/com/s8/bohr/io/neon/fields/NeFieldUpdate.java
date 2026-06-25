package com.s8.bohr.io.neon.fields;

import java.io.IOException;

import com.s8.bohr.atom.protocol.BOHR_Keywords;
import com.s8.bohr.io.neon.core.BuildScope;
import com.s8.bohr.io.neon.core.NeOutbound;
import com.s8.meta.api.bytes.ByteInflow;
import com.s8.meta.api.bytes.ByteOutflow;

/**
 * 
 *
 * @author Pierre Convert
 * Copyright (C) 2022, Pierre Convert. All rights reserved.
 * 
 */
public abstract class NeFieldUpdate {


	/**
	 * 
	 * @return
	 */
	public abstract NeFieldHandler getFieldHandler();


	public NeFieldUpdate() {
		super();
	}




	/**
	 * 
	 * @param inflow
	 * @throws IOException
	 */
	public abstract void parse(NeOutbound inbound, ByteInflow inflow, BuildScope scope) throws IOException;




	/**
	 * 
	 * @param type
	 * @param code
	 * @param outflow
	 * @throws IOException
	 */
	public abstract void publish(NeOutbound outbound, int code, ByteOutflow outflow) throws IOException;
	
	
	public void publishHeader(int code, ByteOutflow outflow) throws IOException {
		

		/* publish field advertiser */
		outflow.putUInt8(BOHR_Keywords.SET_VALUE);

		/* publish field code */
		outflow.putUInt8(code);

	}

}

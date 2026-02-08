package com.s8.bohr.io.neon.providers;

import java.io.IOException;

import com.s8.bohr.io.neon.core.NeObjectTypeProvidersBlock;
import com.s8.meta.api.flow.S8AsyncFlow;
import com.s8.meta.api.flow.S8FlowException;
import com.s8.meta.api.flow.delivery.S8WebResourceGenerator;


/**
 * 
 * @author pierreconvert
 *
 */
public abstract class NeProvider {


	/**
	 * 
	 */
	public final NeObjectTypeProvidersBlock prototype;
	

	public final int ordinal;


	public final String name;


	
	/**
	 * 
	 */
	public int code;
	

	/**
	 * 
	 * @param name
	 */
	public NeProvider(NeObjectTypeProvidersBlock prototype, String name, int ordinal) {
		super();
		this.prototype = prototype;
		this.name = name;
		this.ordinal = ordinal;
	}


	/**
	 * 
	 * @param function
	 * @return
	 * @throws IOException
	 * @throws S8FlowException 
	 */
	public abstract void run(S8AsyncFlow delivery, S8WebResourceGenerator function) throws IOException, S8FlowException;
	
}

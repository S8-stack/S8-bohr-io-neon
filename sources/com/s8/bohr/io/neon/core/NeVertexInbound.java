package com.s8.bohr.io.neon.core;

import com.s8.bohr.io.neon.methods.NeMethod;
import com.s8.bohr.io.neon.methods.arrays.Bool8ArrayNeMethod;
import com.s8.bohr.io.neon.methods.arrays.Float32ArrayNeMethod;
import com.s8.bohr.io.neon.methods.arrays.Float64ArrayNeMethod;
import com.s8.bohr.io.neon.methods.arrays.StringUTF8ArrayNeMethod;
import com.s8.bohr.io.neon.methods.arrays.UInt16ArrayNeMethod;
import com.s8.bohr.io.neon.methods.objects.ObjectNeMethod;
import com.s8.bohr.io.neon.methods.primitives.Bool8NeMethod;
import com.s8.bohr.io.neon.methods.primitives.Float32NeMethod;
import com.s8.bohr.io.neon.methods.primitives.Float64NeMethod;
import com.s8.bohr.io.neon.methods.primitives.Int16NeMethod;
import com.s8.bohr.io.neon.methods.primitives.Int32NeMethod;
import com.s8.bohr.io.neon.methods.primitives.Int64NeMethod;
import com.s8.bohr.io.neon.methods.primitives.Int8NeMethod;
import com.s8.bohr.io.neon.methods.primitives.StringUTF8NeMethod;
import com.s8.bohr.io.neon.methods.primitives.UInt16NeMethod;
import com.s8.bohr.io.neon.methods.primitives.UInt32NeMethod;
import com.s8.bohr.io.neon.methods.primitives.UInt64NeMethod;
import com.s8.bohr.io.neon.methods.primitives.UInt8NeMethod;
import com.s8.bohr.io.neon.methods.zero.VoidNeMethod;
import com.s8.meta.api.front.S8FrontObject;
import com.s8.meta.api.front.S8FrontVertexInbound;
import com.s8.meta.api.front.functions.FrontFunction;
import com.s8.meta.api.front.functions.arrays.Bool8ArrayFrontFunction;
import com.s8.meta.api.front.functions.arrays.Float32ArrayFrontFunction;
import com.s8.meta.api.front.functions.arrays.Float64ArrayFrontFunction;
import com.s8.meta.api.front.functions.arrays.StringUTF8ArrayFrontFunction;
import com.s8.meta.api.front.functions.arrays.UInt16ArrayFrontFunction;
import com.s8.meta.api.front.functions.arrays.UInt32ArrayFrontFunction;
import com.s8.meta.api.front.functions.arrays.UInt64ArrayFrontFunction;
import com.s8.meta.api.front.functions.arrays.UInt8ArrayFrontFunction;
import com.s8.meta.api.front.functions.none.VoidFrontFunction;
import com.s8.meta.api.front.functions.objects.ObjectFrontFunction;
import com.s8.meta.api.front.functions.primitives.Bool8FrontFunction;
import com.s8.meta.api.front.functions.primitives.Float32FrontFunction;
import com.s8.meta.api.front.functions.primitives.Float64FrontFunction;
import com.s8.meta.api.front.functions.primitives.Int16FrontFunction;
import com.s8.meta.api.front.functions.primitives.Int32FrontFunction;
import com.s8.meta.api.front.functions.primitives.Int64FrontFunction;
import com.s8.meta.api.front.functions.primitives.Int8FrontFunction;
import com.s8.meta.api.front.functions.primitives.StringUTF8FrontFunction;
import com.s8.meta.api.front.functions.primitives.UInt16FrontFunction;
import com.s8.meta.api.front.functions.primitives.UInt32FrontFunction;
import com.s8.meta.api.front.functions.primitives.UInt64FrontFunction;
import com.s8.meta.api.front.functions.primitives.UInt8FrontFunction;


/**
 * 
 * 
 * @author Pierre Convert
 * Copyright (C) 2022, Pierre Convert. All rights reserved.
 *
 */
public class NeVertexInbound implements S8FrontVertexInbound {



	public final NeVertex vertex;

	public final NeObjectTypeMethodsBlock prototype;
	
	private FrontFunction[] functions;


	/**
	 * 
	 * @param branch
	 * @param typeName
	 * @param object
	 */
	public NeVertexInbound(NeVertex vertex, NeObjectTypeMethodsBlock prototype) {
		super();
		
		this.vertex = vertex;
		this.prototype = prototype;

		functions = new FrontFunction[4];
	}




	/**
	 * 
	 * @param method
	 * @return
	 */
	private int getMethodOrdinal(NeMethod method) {
		int ordinal = method.ordinal;
		while(ordinal >= functions.length) {
			int n = functions.length;
			FrontFunction[] extendedFunctions = new FrontFunction[2 * n];
			for(int i = 0; i < n; i++) { extendedFunctions[i] = functions[i]; }
			functions = extendedFunctions;
		}
		return ordinal;
	}
	
	
	

	public FrontFunction getFunction(int ordinal) {
		return functions[ordinal];
	}
	
	
	
	@Override
	public void setVoidMethod(String name, VoidFrontFunction function) {

		/* retrieve (or define if first time) method runner */
		VoidNeMethod method = prototype.getVoidMethod(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}






	@Override
	public void setBool8Method(String name, Bool8FrontFunction function) {

		/* retrieve (or define if first time) method runner */
		Bool8NeMethod method = prototype.getBool8Method(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}


	@Override
	public void setBool8ArrayMethod(String name, Bool8ArrayFrontFunction function) {
		
		/* retrieve (or define if first time) method runner */
		Bool8ArrayNeMethod methodRunner = prototype.getBool8ArrayMethod(name);
		int ordinal = getMethodOrdinal(methodRunner);
		functions[ordinal] = function;
	}
	
	
	@Override
	public void setUInt8Method(String name, UInt8FrontFunction function) {
		
		/* retrieve (or define if first time) method runner */
		UInt8NeMethod method = prototype.getUInt8Method(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}
	
	
	@Override
	public void setUInt8ArrayMethod(String name, UInt8ArrayFrontFunction function) {
		
		/* retrieve (or define if first time) method runner */
		UInt8NeMethod method = prototype.getUInt8Method(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}

	
	@Override
	public void setUInt16Method(String name, UInt16FrontFunction function) {
		
		/* retrieve (or define if first time) method runner */
		UInt16NeMethod method = prototype.getUInt16Method(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}
	
	@Override
	public void setUInt16ArrayMethod(String name, UInt16ArrayFrontFunction function) {
		
		/* retrieve (or define if first time) method runner */
		UInt16ArrayNeMethod methodRunner = prototype.getUInt16ArrayMethod(name);
		int ordinal = getMethodOrdinal(methodRunner);
		functions[ordinal] = function;
	}

	
	@Override
	public void setUInt32Method(String name, UInt32FrontFunction function) {
		
		/* retrieve (or define if first time) method runner */
		UInt32NeMethod method = prototype.getUInt32Method(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}
	
	@Override
	public void setUInt32ArrayMethod(String name, UInt32ArrayFrontFunction function) {
		
		/* retrieve (or define if first time) method runner */
		UInt16ArrayNeMethod methodRunner = prototype.getUInt16ArrayMethod(name);
		int ordinal = getMethodOrdinal(methodRunner);
		functions[ordinal] = function;
	}

	
	
	
	@Override
	public void setUInt64Method(String name, UInt64FrontFunction function) {
		
		/* retrieve (or define if first time) method runner */
		UInt64NeMethod method = prototype.getUInt64Method(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}
	
	
	@Override
	public void setUInt64ArrayMethod(String name, UInt64ArrayFrontFunction function) {
		
		/* retrieve (or define if first time) method runner */
		UInt16ArrayNeMethod methodRunner = prototype.getUInt16ArrayMethod(name);
		int ordinal = getMethodOrdinal(methodRunner);
		functions[ordinal] = function;
	}

	

	@Override
	public void setInt8Method(String name, Int8FrontFunction function) {
		
		/* retrieve (or define if first time) method runner */
		Int8NeMethod method = prototype.getInt8Method(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}
	
	
	@Override
	public void setInt16Method(String name, Int16FrontFunction function) {
		
		/* retrieve (or define if first time) method runner */
		Int16NeMethod method = prototype.getInt16Method(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}


	@Override
	public void setInt32Method(String name, Int32FrontFunction function) {
		
		/* retrieve (or define if first time) method runner */
		Int32NeMethod method = prototype.getInt32Method(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}
	
	
	@Override
	public void setInt64Method(String name, Int64FrontFunction function) {
		
		/* retrieve (or define if first time) method runner */
		Int64NeMethod method = prototype.getInt64Method(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}



	@Override
	public void setFloat32Method(String name, Float32FrontFunction function) {
		
		/* retrieve (or define if first time) method runner */
		Float32NeMethod method = prototype.getFloat32Method(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}
	
	@Override
	public void setFloat32ArrayMethod(String name, Float32ArrayFrontFunction function) {
		
		/* retrieve (or define if first time) method runner */
		Float32ArrayNeMethod method = prototype.getFloat32ArrayMethod(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}

	
	@Override
	public void setFloat64Method(String name, Float64FrontFunction function) {
		
		/* retrieve (or define if first time) method runner */
		Float64NeMethod method = prototype.getFloat64Method(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}
	
	
	@Override
	public void setFloat64ArrayMethod(String name, Float64ArrayFrontFunction function) {
		
		/* retrieve (or define if first time) method runner */
		Float64ArrayNeMethod method = prototype.getFloat64ArrayMethod(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}

	@Override
	public void setStringUTF8Method(String name, StringUTF8FrontFunction function) {
		
		/* retrieve (or define if first time) method runner */
		StringUTF8NeMethod method = prototype.getStringUTF8NeMethod(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}
	
	
	
	@Override
	public void setStringUTF8ArrayMethod(String name, StringUTF8ArrayFrontFunction function) {
		
		/* retrieve (or define if first time) method runner */
		StringUTF8ArrayNeMethod method = prototype.getStringUTF8ArrayMethod(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}
	



	@Override
	public <T extends S8FrontObject> void setObjectMethod(String name, ObjectFrontFunction<T> function) {
		/* retrieve (or define if first time) method runner */
		 @SuppressWarnings("unchecked")
		ObjectNeMethod<T> method = (ObjectNeMethod<T>) prototype.getObjectMethod(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}

	

}

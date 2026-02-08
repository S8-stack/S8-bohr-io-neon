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
import com.s8.meta.api.front.functions.S8FrontFunction;
import com.s8.meta.api.front.functions.arrays.S8FrontFunction_Bool8Array;
import com.s8.meta.api.front.functions.arrays.S8FrontFunction_Float32Array;
import com.s8.meta.api.front.functions.arrays.S8FrontFunction_Float64Array;
import com.s8.meta.api.front.functions.arrays.S8FrontFunction_StringUTF8Array;
import com.s8.meta.api.front.functions.arrays.S8FrontFunction_UInt16Array;
import com.s8.meta.api.front.functions.arrays.S8FrontFunction_UInt32Array;
import com.s8.meta.api.front.functions.arrays.S8FrontFunction_UInt64Array;
import com.s8.meta.api.front.functions.arrays.S8FrontFunction_UInt8Array;
import com.s8.meta.api.front.functions.none.S8FrontFunction_Void;
import com.s8.meta.api.front.functions.objects.S8FrontFunction_Object;
import com.s8.meta.api.front.functions.primitives.S8FrontFunction_Bool8;
import com.s8.meta.api.front.functions.primitives.S8FrontFunction_Float32;
import com.s8.meta.api.front.functions.primitives.S8FrontFunction_Float64;
import com.s8.meta.api.front.functions.primitives.S8FrontFunction_Int16;
import com.s8.meta.api.front.functions.primitives.S8FrontFunction_Int32;
import com.s8.meta.api.front.functions.primitives.S8FrontFunction_Int64;
import com.s8.meta.api.front.functions.primitives.S8FrontFunction_Int8;
import com.s8.meta.api.front.functions.primitives.S8FrontFunction_StringUTF8;
import com.s8.meta.api.front.functions.primitives.S8FrontFunction_UInt16;
import com.s8.meta.api.front.functions.primitives.S8FrontFunction_UInt32;
import com.s8.meta.api.front.functions.primitives.S8FrontFunction_UInt64;
import com.s8.meta.api.front.functions.primitives.S8FrontFunction_UInt8;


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
	
	private S8FrontFunction[] functions;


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

		functions = new S8FrontFunction[4];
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
			S8FrontFunction[] extendedFunctions = new S8FrontFunction[2 * n];
			for(int i = 0; i < n; i++) { extendedFunctions[i] = functions[i]; }
			functions = extendedFunctions;
		}
		return ordinal;
	}
	
	
	

	public S8FrontFunction getFunction(int ordinal) {
		return functions[ordinal];
	}
	
	
	
	@Override
	public void setVoidMethod(String name, S8FrontFunction_Void function) {

		/* retrieve (or define if first time) method runner */
		VoidNeMethod method = prototype.getVoidMethod(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}






	@Override
	public void setBool8Method(String name, S8FrontFunction_Bool8 function) {

		/* retrieve (or define if first time) method runner */
		Bool8NeMethod method = prototype.getBool8Method(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}


	@Override
	public void setBool8ArrayMethod(String name, S8FrontFunction_Bool8Array function) {
		
		/* retrieve (or define if first time) method runner */
		Bool8ArrayNeMethod methodRunner = prototype.getBool8ArrayMethod(name);
		int ordinal = getMethodOrdinal(methodRunner);
		functions[ordinal] = function;
	}
	
	
	@Override
	public void setUInt8Method(String name, S8FrontFunction_UInt8 function) {
		
		/* retrieve (or define if first time) method runner */
		UInt8NeMethod method = prototype.getUInt8Method(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}
	
	
	@Override
	public void setUInt8ArrayMethod(String name, S8FrontFunction_UInt8Array function) {
		
		/* retrieve (or define if first time) method runner */
		UInt8NeMethod method = prototype.getUInt8Method(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}

	
	@Override
	public void setUInt16Method(String name, S8FrontFunction_UInt16 function) {
		
		/* retrieve (or define if first time) method runner */
		UInt16NeMethod method = prototype.getUInt16Method(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}
	
	@Override
	public void setUInt16ArrayMethod(String name, S8FrontFunction_UInt16Array function) {
		
		/* retrieve (or define if first time) method runner */
		UInt16ArrayNeMethod methodRunner = prototype.getUInt16ArrayMethod(name);
		int ordinal = getMethodOrdinal(methodRunner);
		functions[ordinal] = function;
	}

	
	@Override
	public void setUInt32Method(String name, S8FrontFunction_UInt32 function) {
		
		/* retrieve (or define if first time) method runner */
		UInt32NeMethod method = prototype.getUInt32Method(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}
	
	@Override
	public void setUInt32ArrayMethod(String name, S8FrontFunction_UInt32Array function) {
		
		/* retrieve (or define if first time) method runner */
		UInt16ArrayNeMethod methodRunner = prototype.getUInt16ArrayMethod(name);
		int ordinal = getMethodOrdinal(methodRunner);
		functions[ordinal] = function;
	}

	
	
	
	@Override
	public void setUInt64Method(String name, S8FrontFunction_UInt64 function) {
		
		/* retrieve (or define if first time) method runner */
		UInt64NeMethod method = prototype.getUInt64Method(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}
	
	
	@Override
	public void setUInt64ArrayMethod(String name, S8FrontFunction_UInt64Array function) {
		
		/* retrieve (or define if first time) method runner */
		UInt16ArrayNeMethod methodRunner = prototype.getUInt16ArrayMethod(name);
		int ordinal = getMethodOrdinal(methodRunner);
		functions[ordinal] = function;
	}

	

	@Override
	public void setInt8Method(String name, S8FrontFunction_Int8 function) {
		
		/* retrieve (or define if first time) method runner */
		Int8NeMethod method = prototype.getInt8Method(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}
	
	
	@Override
	public void setInt16Method(String name, S8FrontFunction_Int16 function) {
		
		/* retrieve (or define if first time) method runner */
		Int16NeMethod method = prototype.getInt16Method(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}


	@Override
	public void setInt32Method(String name, S8FrontFunction_Int32 function) {
		
		/* retrieve (or define if first time) method runner */
		Int32NeMethod method = prototype.getInt32Method(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}
	
	
	@Override
	public void setInt64Method(String name, S8FrontFunction_Int64 function) {
		
		/* retrieve (or define if first time) method runner */
		Int64NeMethod method = prototype.getInt64Method(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}



	@Override
	public void setFloat32Method(String name, S8FrontFunction_Float32 function) {
		
		/* retrieve (or define if first time) method runner */
		Float32NeMethod method = prototype.getFloat32Method(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}
	
	@Override
	public void setFloat32ArrayMethod(String name, S8FrontFunction_Float32Array function) {
		
		/* retrieve (or define if first time) method runner */
		Float32ArrayNeMethod method = prototype.getFloat32ArrayMethod(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}

	
	@Override
	public void setFloat64Method(String name, S8FrontFunction_Float64 function) {
		
		/* retrieve (or define if first time) method runner */
		Float64NeMethod method = prototype.getFloat64Method(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}
	
	
	@Override
	public void setFloat64ArrayMethod(String name, S8FrontFunction_Float64Array function) {
		
		/* retrieve (or define if first time) method runner */
		Float64ArrayNeMethod method = prototype.getFloat64ArrayMethod(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}

	@Override
	public void setStringUTF8Method(String name, S8FrontFunction_StringUTF8 function) {
		
		/* retrieve (or define if first time) method runner */
		StringUTF8NeMethod method = prototype.getStringUTF8NeMethod(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}
	
	
	
	@Override
	public void setStringUTF8ArrayMethod(String name, S8FrontFunction_StringUTF8Array function) {
		
		/* retrieve (or define if first time) method runner */
		StringUTF8ArrayNeMethod method = prototype.getStringUTF8ArrayMethod(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}
	



	@Override
	public <T extends S8FrontObject> void setObjectMethod(String name, S8FrontFunction_Object<T> function) {
		/* retrieve (or define if first time) method runner */
		 @SuppressWarnings("unchecked")
		ObjectNeMethod<T> method = (ObjectNeMethod<T>) prototype.getObjectMethod(name);
		int ordinal = getMethodOrdinal(method);
		functions[ordinal] = function;
	}

	

}

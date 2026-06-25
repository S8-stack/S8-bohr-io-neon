package com.s8.bohr.io.neon.core;

import java.util.HashMap;
import java.util.Map;

import com.s8.base.io.bytes.base64.Base64Composer;
import com.s8.meta.api.front.S8FrontObject;
import com.s8.meta.api.front.S8FrontSession;
import com.s8.meta.api.front.S8FrontVertex;
import com.s8.meta.api.serial.S8SerialPrototype;

/**
 * 
 * 
 * 
 * @author Pierre Convert
 * Copyright (C) 2022, Pierre Convert. All rights reserved.
 *
 */
public class NeBranch implements S8FrontSession {
	
	
	public final String id;
	
	
	
	final Map<String, NeSerialTypeHandler> serialTypesByName = new HashMap<>();
	
	final Map<Long, NeSerialTypeHandler> serialTypesByCode = new HashMap<>();
	
	final Map<String, NeObjectTypeHandler> objectTypesByName = new HashMap<>();
	
	final Map<Long, NeObjectTypeHandler> objectTypesByCode = new HashMap<>();
	
	
	/**
	 * 
	 */
	final Map<String, NeVertex> vertices;

	
	/**
	 * 
	 */
	public long highestObjectId = 0x02L;
	
	public long highestTypeCode = 0x02L;

	public long highestSerialTypeCode = 0x02L;
	
	
	
	public final NeInbound inbound;
	
	public final NeOutbound outbound;
	
	
	private final Base64Composer idxGen;



	public long version = 0x0L;
	
	
	public NeBranch(String id) {
		super();
		this.id = id;
		
		vertices = new HashMap<>();
		
		
		/* outbound */
		this.inbound = new NeInbound(this);
		this.outbound = new NeOutbound(this);
		
		idxGen = new Base64Composer(id);
	}



	/**
	 * 
	 * @return
	 */
	public String createNewIndex() {
		return idxGen.generate(++highestObjectId);
	}
	

	
	
	/**
	 * 
	 * @param vertex
	 * @return
	 */
	String appendObject(NeVertex object) {
		
		String index = createNewIndex();
		
		vertices.put(index, object);
		
		outbound.notifyChanged(object);
		
		return index;
	}
	
	

	/**
	 * 
	 * @param index
	 * @return
	 */
	public S8FrontVertex getVertex(String index) {
		return vertices.get(index);
	}
	
	
	/**
	 * 
	 * @param index
	 * @return
	 */
	public S8FrontObject getObject(String index) {
		S8FrontVertex vertex = vertices.get(index);
		return vertex != null ? vertex.getAttachedObject() : null;
	}



	/**
	 * 
	 * @param typename
	 * @return
	 */
	public NeObjectTypeHandler retrieveObjectPrototype(String typename) {
		return objectTypesByName.computeIfAbsent(typename, name -> {
			NeObjectTypeHandler proto = new NeObjectTypeHandler(name, highestTypeCode++);
			
			// store by code (so share code with front)
			objectTypesByCode.put(proto.code, proto);
			return proto;
		});
	}



	@Override
	public S8FrontVertex createVertex(String typeName, S8FrontObject object) {
		return new NeVertex(this, typeName, object);
	}

	public NeSerialTypeHandler getSerialTypeHandlerByCode(long code) {
		return serialTypesByCode.get(code);
	}

	public NeSerialTypeHandler getSerialTypeHandlerByProto(S8SerialPrototype<?> serialPrototype) {
		return serialTypesByName.computeIfAbsent(serialPrototype.getClass().getName(), _ -> {
			NeSerialTypeHandler proto =  new NeSerialTypeHandler(serialPrototype, highestSerialTypeCode++);
			// store by code (so share code with front)
			serialTypesByCode.put(proto.code, proto);
			
			return proto;
		});
	}

}

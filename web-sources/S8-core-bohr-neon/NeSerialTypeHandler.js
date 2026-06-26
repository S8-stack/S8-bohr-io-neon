

import { NeBranch } from "./NeBranch.js";
import { NeObject } from "./NeObject.js";



export class NeSerialTypeHandler {


    static JS_EXTENSION = ".js";

    /**
     * @type {NeBranch}
     */
    branch;


    /**
     * @type {string}
     */
    pathname = "(undefined)";


    /**
     * @type {string}
     */
    classname = "(undefined)";


    /**
     * @type {number}
     */
    code = -1;


    /**
     * @type {boolean}
     */
    isClassLoaded = false;


    /**
     * @type {Class}
     */
    _class = null;
	
	

	/**
	 * @type {function}
	 */
	deserializer = null;

    /**
     * 
     * @param {NeBranch} branch 
     * @param {string} classPathname 
     */
    constructor(branch, classPathname, code) {
        this.branch = branch;
        this.parseClassPathname(classPathname);
        this.code = code;
    }


    /**
     * 
     * @param {string} classPathname 
     */
    parseClassPathname(classPathname) {
        let lastSeparatorIndex = -1, i;
        while ((i = classPathname.indexOf("/", lastSeparatorIndex + 1)) >= 0) {
            lastSeparatorIndex = i;
        }
        if (lastSeparatorIndex == -1) {
            throw "Illformed classpath: " + classPathname;
        }
        let n = classPathname.length;

        // pathname (with last folder separator)
        this.pathname = classPathname.substring(0, lastSeparatorIndex + 1);
        this.classname = classPathname.substring(lastSeparatorIndex + 1, n);
    }


    getTargetClassPathname() {
        return this.pathname + this.classname + NeSerialTypeHandler.JS_EXTENSION;
    }
	
	
    /**
     * 
     * @param { Class } _class 
     */
    setClass(_class) {

        /* set class */
        this._class = _class;
        this.isClassLoaded = true;

        /* search for exigible methods */
		/*
        let renderMethod = _class.prototype["S8_render"];
        if (renderMethod == undefined) { throw this.classname + " is missing an S8_render() method."; }
		*/
		
		const descriptor = Object.getOwnPropertyDescriptor(_class, "deserialize");
		if (descriptor == undefined) { throw this.classname + " is missing a deserialize static method."; }

		this.deserializer = descriptor.value;
		if (typeof this.deserializer !== 'function') { throw this.classname + " : deserialize MUST be a static method."; }
    }




    /**
     * 
     * @param {string} id 
     * @returns {NeObject}
     */
    createNewInstance(id) {

        /** @type {NeObject} */
        let object = new this._class();

        return object;
    }




}

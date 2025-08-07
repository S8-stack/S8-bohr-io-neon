package com.s8.bohr.io.neon.test;

import java.io.IOException;
import java.io.InputStream;

public class NeModule {

	public static void test() throws IOException {
		InputStream is = NeModule.class.getResourceAsStream("/S8-core-bohr-neon/NeBranch.js");
		System.out.print(new String(is.readAllBytes()));
	}
}

package com.dayfour_Exception;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FilenotfoundException_Checked {

	public static void main(String[] args) {

		try {
			Properties p = new Properties();
			FileInputStream fi = new FileInputStream(System.getProperty("user.dir")+
					"\\nosuchobject.properties");
			p.load(fi);
			System.out.println("File opened successfully.");
		}
		catch (IOException e) {
			System.out.println(e.getMessage());
		}
		finally // will execute always - Even when exception is thrown and not caught
		{
			System.out.println("----------------------------------------");
			System.out.println("Program continues after exception handling.");
		}

	}

}

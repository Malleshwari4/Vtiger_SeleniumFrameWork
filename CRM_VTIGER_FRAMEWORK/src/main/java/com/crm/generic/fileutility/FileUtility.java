package com.crm.generic.fileutility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
	
	public String getDataFromPropFile(String key) throws IOException {
		FileInputStream fobj= new FileInputStream("./configAppData/commondata.properties");
		Properties pobj=new Properties();
		pobj.load(fobj);
		String data=pobj.getProperty(key);
		
		return data;
	}

}

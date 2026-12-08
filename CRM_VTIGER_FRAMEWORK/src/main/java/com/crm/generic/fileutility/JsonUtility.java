package com.crm.generic.fileutility;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class JsonUtility {
	public String getDataFromJsonFile(String key) throws IOException, ParseException {
		
		FileReader fileR= new FileReader("./configAppData/commonData.json");
		JSONParser parse= new JSONParser();
		Object obj=parse.parse(fileR);
		JSONObject map= (JSONObject)obj;
		String data=(String) map.get(key);		
		return data;
		
	}

}

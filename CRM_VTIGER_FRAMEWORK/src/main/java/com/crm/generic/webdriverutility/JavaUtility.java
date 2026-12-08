package com.crm.generic.webdriverutility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	
	public int getRandomNum() {
		 Random ran= new Random();
		  int RandomNum =ran.nextInt(5000);
		  return RandomNum;
	}
	
	public String getSystemdateYYYYMMDD() {
		Date dateObj=new Date();
	    SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
	    String date= sdf.format(dateObj);
		return date;			
	}
	
	public String getReqDateYYYYMMDD(int days){
		Date dateObj=new Date();
	    SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
	    Calendar cal = Calendar.getInstance();
	    cal.add(Calendar.DAY_OF_MONTH,days);
	    String  reqDate= sdf.format(cal.getTime());
	    return reqDate;		
	}

}
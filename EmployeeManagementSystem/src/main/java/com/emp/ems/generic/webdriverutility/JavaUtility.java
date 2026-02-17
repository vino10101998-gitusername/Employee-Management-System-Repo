package com.emp.ems.generic.webdriverutility;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;


public class JavaUtility {

	public int getRandomNumber() {
		Random random=new Random();
		int randomNumber = random.nextInt(100);
		return randomNumber;
	}
	
	public String getSystemDateYYYYMMDD() {
		Date dateObj=new Date();
		SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
		String date = sdf.format(dateObj);
		 return date;
	}
	
	public String getRequiredDateYYYYMMDD(int days) {
		SimpleDateFormat sim=new SimpleDateFormat("yyyy-MM-dd");
		Calendar cal = sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, days);
		String reqDate = sim.format(cal.getTime());
		return reqDate;

	}
	
	public void pressEnter() throws AWTException {
		Robot robot=new Robot();
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		
	}
	
	public String convertStringDateIntoStringRemovingSpecialCharacters(String date) {
		String result= date.replace("-", "");
		return result;
	}
}

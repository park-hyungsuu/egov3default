package com.hyungsuu.common.util;

import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

import org.apache.commons.text.RandomStringGenerator;

public class TimeUtil {

	public static long getCurrentTimewithMillis() {
		Date date = new Date();

		Calendar calendar = Calendar.getInstance();
		calendar.setTime(date);
		return calendar.getTimeInMillis();
	}


	public static String getDateFormatyyyyMMddHHmmssSSSS() {
		return new SimpleDateFormat("yyyMMddHHmmssSSSS").format(new Date());
	}
	
	public static String getRandomNum(int count) {
		
		if (count < 0) count = 6;
		
		RandomStringGenerator generator = new RandomStringGenerator.Builder()
		        .withinRange('0', '9')
		        .build();
		
		return generator.generate(count);
	}
	
	public static String getDateAndRandom() {
		
		return getDateFormatyyyyMMddHHmmssSSSS() + getRandomNum(6);
	}
	
	
	  /**
     * 자릿수(digit) 만큼 랜덤한 숫자를 반환 받습니다.
     *
     * @param length 자릿수
     * @return 랜덤한 숫자
     */
    public static int generateRandomNum(int length) {
        SecureRandom secureRandom = new SecureRandom();
        int upperLimit = (int) Math.pow(10, length);
        return secureRandom.nextInt(upperLimit);
    }
    
    
//	public static void main(String[] args) {
//    	String str = getDateAndRandom();
//        System.out.println(str);
//    }
}

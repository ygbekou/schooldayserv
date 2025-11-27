package com.esoft.test;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Test {
	
	 static int calculateSeniority(Date dateAvant, Date dateApres) {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");
		try {
//			dateAvant = sdf.parse(dateAvant.toString());
//			dateApres = sdf.parse(dateApres.toString());
			long diff = dateApres.getTime() - dateAvant.getTime();
			float res = (diff / (1000 * 60 * 60 * 24));
			return (int) res;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return 0;
	}
	 
	 public static Long age(Date date1, Date date2) {
	        return (Math.abs(date1.getTime() - date2.getTime()) / (60 * 60 * 1000 * 24));
	 }
	
	public static void main(String[] args) {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");
		try {
			Date date1= sdf.parse(new Date("2020/05/14").toString());
			Date date2= sdf.parse(new Date("2020/06/20").toString());
			System.out.println("date = "+age(date1, date2));
//			System.out.println(" date= "+calculateSeniority( date1,date2));
		} catch (Exception e) {
			// TODO: handle exception
		}
		
	}

}

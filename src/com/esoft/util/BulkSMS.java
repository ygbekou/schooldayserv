package com.esoft.util;

import java.net.*;
import java.io.*;

/**
 * This is used to send SMS using Bulk SMS
 * 
 * @author pbatanado
 *
 */
public class BulkSMS {

	static public String stringToHex(String s) {
		char[] chars = s.toCharArray();
		String next;
		StringBuffer output = new StringBuffer();
		for (int i = 0; i < chars.length; i++) {
			next = Integer.toHexString((int) chars[i]);
			// Unfortunately, toHexString doesn't pad with zeroes, so we have
			// to.
			for (int j = 0; j < (4 - next.length()); j++) {
				output.append("0");
			}
			output.append(next);
		}
		return output.toString();
	}

	static public String sendSMS(String theUrl, String userName, String password, String message, String phone) {
		String retVal = "";
		try {
			// cannot send more than 160, hence truncating
			message = Utils.truncateString(message,160); 
				// Construct data
				String data = "";
				/**
				 * Note the suggested encoding for certain parameters, notably
				 * the username and password.
				 *
				 * Please remember that 16bit support is a route-specific
				 * feature. Please contact us if you need to confirm the status
				 * of a particular route.
				 *
				 * Also, mobile handsets only implement partial support for non-
				 * Latin characters in various languages and will generally only
				 * support languages of the area of their distribution. Please
				 * do not expect e.g. a handset sold in South America to display
				 * Arabic text.
				 */
				/**
				 * This is for international chars
				data += "username=" + URLEncoder.encode(userName, "ISO-8859-1");
				data += "&password=" + URLEncoder.encode(password, "ISO-8859-1");
				data += "&message=" + stringToHex(message.substring(i*140, message.length()<(i+1)*140?message.length():(i+1)*140));
				data += "&dca=8bit";
				data += "&want_report=1";
				data += "&msisdn=" + phone;
				*/
				 data += "username=" + URLEncoder.encode(userName, "ISO-8859-1");
		            data += "&password=" + URLEncoder.encode(password, "ISO-8859-1");
		            data += "&message=" + URLEncoder.encode(message, "ISO-8859-1");
		            data += "&want_report=1";
		            data += "&msisdn=" + phone;

				// Send data
				// Please see the FAQ regarding HTTPS (port 443) and HTTP (port
				// 80/5567)
				URL url = new URL(theUrl); 

				URLConnection conn = url.openConnection();
				conn.setDoOutput(true);
				OutputStreamWriter wr = new OutputStreamWriter(conn.getOutputStream());
				wr.write(data);
				wr.flush();

				// Get the response
				BufferedReader rd = new BufferedReader(new InputStreamReader(conn.getInputStream()));
				String line;
				StringBuffer sb = new StringBuffer();
				while ((line = rd.readLine()) != null) {
					// Print the response output...
					sb.append(line);
				}

				retVal = sb.toString();
				wr.close();
				rd.close();
			 
		} catch (Exception e) {
			e.printStackTrace();
			retVal = e.getMessage();
		}

		return retVal;
	}
}

package com.esoft.util;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.*;
import java.util.Arrays;
import java.util.List;

import ClickSend.ApiClient;
import ClickSend.ApiException;
import ClickSend.Api.SmsApi;
import ClickSend.Model.SmsMessage;
import ClickSend.Model.SmsMessageCollection;

public class SendSms {

	static public void main(String[] args) {
		try {
			// Construct data
			String data = "";
			/*
			 * Note the suggested encoding for certain parameters, notably the username,
			 * password and especially the message. ISO-8859-1 is essentially the character
			 * set that we use for message bodies, with a few exceptions for e.g. Greek
			 * characters. For a full list, see:
			 * http://developer.bulksms.com/eapi/submission/character-encoding/
			 */
			data += "username=" + URLEncoder.encode("ferdinand1", "ISO-8859-1");
			data += "&password=" + URLEncoder.encode("{#SMS@experts.}", "ISO-8859-1");
			data += "&message=" + URLEncoder.encode("This is a test", "ISO-8859-1");
			data += "&want_report=1";
			data += "&msisdn=16783145397";

			// Send data
			// Please see the FAQ regarding HTTPS (port 443) and HTTP (port
			// 80/5567)
			URL url = new URL("https://bulksms.vsms.net/eapi/submission/send_sms/2/2.0");

			URLConnection conn = url.openConnection();
			conn.setDoOutput(true);
			OutputStreamWriter wr = new OutputStreamWriter(conn.getOutputStream());
			wr.write(data);
			wr.flush();

			// Get the response
			BufferedReader rd = new BufferedReader(new InputStreamReader(conn.getInputStream()));
			String line;
			while ((line = rd.readLine()) != null) {
				// Print the response output...
				System.out.println(line);
			}
			wr.close();
			rd.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	static public String sendSMS(String theUrl, String userName, String password, String message, String phone) {
		String retVal = "";
		try {

			// Construct data
			String data = "";
			/*
			 * Note the suggested encoding for certain parameters, notably the username,
			 * password and especially the message. ISO-8859-1 is essentially the character
			 * set that we use for message bodies, with a few exceptions for e.g. Greek
			 * characters. For a full list, see:
			 * http://developer.bulksms.com/eapi/submission/character-encoding/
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
				System.out.println(line);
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

	public static String sendClickSendSMS(String msg, String phone, String userName, String pass, String senderPhone) {
		String retVal = "FAILURE";
		if (phone != null && pass!=null && userName!=null
				&& pass.trim().length()>0 && userName.trim().length()>0) {
			ApiClient defaultClient = new ApiClient();
			defaultClient.setUsername(userName);
			defaultClient.setPassword(pass);
			SmsApi apiInstance = new SmsApi(defaultClient);

			SmsMessage smsMessage = new SmsMessage();
			smsMessage.body(msg);
			smsMessage.to(phone);
			smsMessage.source("sdk");
			if(senderPhone!=null && senderPhone.trim().length()>0)
				smsMessage.setFrom(senderPhone);

			List<SmsMessage> smsMessageList = Arrays.asList(smsMessage);
			// SmsMessageCollection | SmsMessageCollection model
			SmsMessageCollection smsMessages = new SmsMessageCollection();
			smsMessages.messages(smsMessageList);
			try {
				String result = apiInstance.smsSendPost(smsMessages);
				System.out.println(result);
				if (result != null && result.contains("SUCCESS")) {
					retVal = "SUCCESS";
				} else {
					System.err.println("Error when calling SmsApi#smsSendPost for: " + phone);
				}
			} catch (ApiException e) {
				retVal = "FAILURE";
				System.err.println("Exception when calling SmsApi#smsSendPost for: " + phone);
				e.printStackTrace();
			} catch (Exception e) {
				retVal = "FAILURE";
				System.err.println("Exception when calling SmsApi#smsSendPost for: " + phone);
				e.printStackTrace();
			}
		}
		return retVal;
	}
}

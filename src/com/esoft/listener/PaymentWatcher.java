package com.esoft.listener;

import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
import javax.mail.MessagingException;
import javax.mail.NoSuchProviderException;
import javax.mail.Session;
import javax.mail.Transport;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import com.esoft.model.Currency;
import com.esoft.model.SDMessage;
import com.esoft.model.StudentTuitionVO;
import com.esoft.model.User;
import com.esoft.service.BaseService;
import com.esoft.util.Constants;
import com.esoft.util.SendSms;
import com.esoft.util.SimpleMail;
import com.esoft.util.Utils;

@Component
public class PaymentWatcher {

	@Autowired
	BaseService baseService;

	private Currency baseCurrency;

	Map<String, List<StudentTuitionVO>> payInfoMap = new HashMap<>();

//	@Scheduled(fixedDelay = 21600000)

//	public void getDuePayments() {

//	public void getDuePayments() throws Exception {

//		System.out.println(">>RELANCE: Start PaymentWatcher Job @" + new Date());
//		getPayments(0);	
//		getPayments(1);
//		getPayments(2);
//		getPayments(3);
//		System.out.println(">>RELANCE: End PaymentWatcher Job @" + new Date());
//
//	}

	public void getPayments(int reminderType) {
		baseCurrency = baseService.getBaseCurrency();
		payInfoMap = new HashMap<>();

		List<StudentTuitionVO> paymentInfoList = baseService.getPaymentDue(reminderType);
		String mailHost = Utils.getConfig("ORG_SMTP");
		String mailUser = Utils.getConfig("ORG_EMAIL");
		String mailPassword = Utils.getConfig("ORG_EMAIL_PASSWORD");

		System.out.println(">>RELANCE: Number of payments due for reminderType "+ reminderType +" = "+ paymentInfoList.size());
		Session session = SimpleMail.getSession(mailHost, mailUser, mailPassword);
		System.out.println(">>>>>>>>>>>>>>>>>>>>"+session);
		Transport transport = null;
		try {
			transport = session.getTransport("smtp");
			StringBuffer content = new StringBuffer();
			transport.connect();
			System.out.println(">>lolololo>>>>>>>ici"+transport);
			
			
			Map<String, List<StudentTuitionVO>> mapPayment = paymentInfoList.stream().collect(Collectors.groupingBy(
					StudentTuitionVO::getStudentMatricule, HashMap::new, Collectors.toCollection(ArrayList::new)));
			int i=0;
			int size = mapPayment.size();
			for (List<StudentTuitionVO> value : mapPayment.values()) {
				i++;
				System.out.println(">>RELANCE: Relance Etudiant: " + value.get(0).getStudentFirstName() + " "
						+ value.get(0).getStudentLastName()+" : "+ i +" / "+ size+" Montant =" +value.get(0).getAmount()
						+" paid = "+value.get(0).getPaid() +"  rebate = "+value.get(0).getRebate() );
				if (reminderType < 2) {
					//sendMail(transport, session, value, baseCurrency.getSymbol());
					//baseService.updateStudentTuitionLatestRemindDate(value, reminderType);
				} else {
					String userName = Utils.getConfig("CLICK_SEND_USER");
					if (userName != null && userName.trim().length() > 0) {
						//sendSMS(value, baseCurrency.getSymbol());
						//baseService.updateStudentTuitionLatestRemindDate(value, reminderType);
					}
				}
			}
			 transport.close();

		} catch (NoSuchProviderException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (MessagingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			try {
				if (transport != null)
					transport.close();
			} catch (MessagingException e) {
				// TODO Auto-generated catch block
				// e.printStackTrace();
			}
		}
	}

	private void sendMail(Transport transport, Session session, List<StudentTuitionVO> paymentInfos,
			String baseCurrency) {
		try {

			DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
			DecimalFormat formatter = (DecimalFormat) NumberFormat.getInstance(Locale.US);
			DecimalFormatSymbols symbols = formatter.getDecimalFormatSymbols();
			symbols.setGroupingSeparator(' ');
			formatter.setDecimalFormatSymbols(symbols);

			StringBuffer content = new StringBuffer();
			StringBuffer sdMess = new StringBuffer();
			content.append("<div class=\"row\">                                                 "
					+ "		<div class=\"col-xs-12\">                                                        "
					+ "			<i class=\"fa fa-thumbs-up fa-5x text-green-300\"> Bonjour, vous avez un retard de payement. Veuillez passer regler la somme due le plus tot possible. "
					+ " </i> <br/>"
					+ "			<div class=\"invoice-title\">                                                "
					+ "				<h3>Etudiant: " + paymentInfos.get(0).getStudentFirstName() + " "
					+ paymentInfos.get(0).getStudentLastName() + "</h3><div/>"
					+ "				<h3><font size=\"3\" color=\"red\">Montant total du: @@montantDue@@ " + baseCurrency
					+ "</font></h3>"
					+ "			<br/><hr /><br/>                                                                       ");
			Double montantDue = 0d;
			sdMess.append(
					"<h6><font color=\"#0078ae\">Montant total du: @@montantDue@@ " + baseCurrency + "</font></h6>");
			for (StudentTuitionVO paymentInfo : paymentInfos) {
				content.append("  <h5 class=\"pull-right\">Annee:     " + paymentInfo.getSchoolYear() + "</h5>"
						+ "  <h5 class=\"pull-right\">Type de frais:      " + paymentInfo.getTypeName() + "</h5>"
						+ "	 <h5 class=\"pull-right\">Total du frais:     "
						+ formatter.format(paymentInfo.getAmount().intValue()) + " " + baseCurrency + "</h5>"
						+ "	 <h5 class=\"pull-right\">Montant Paye:       " + paymentInfo.getPaid().intValue() + " "
						+ baseCurrency + "</h5>" + "	 <h5 class=\"pull-right\">Montant Du:         "
						+ formatter.format(paymentInfo.getBalance().intValue()) + " " + baseCurrency + "</h5>"
						+ "	 <h5 class=\"pull-right\"><font color=\"red\">Date Echeance:      "
						+ dateFormat.format(paymentInfo.getDueDate()) + "</font></h5>" + "	 <hr> " + "  <br/>");
				sdMess.append("<font  color=\"#0078ae\">  <h6>Annee:     " + paymentInfo.getSchoolYear() + "</h6>"
						+ "  <h6>Type de frais:      " + paymentInfo.getTypeName() + "</h6>"
						+ "	 <h6>Total du frais:     " + formatter.format(paymentInfo.getAmount().intValue()) + " "
						+ baseCurrency + "</h6>" + "	 <h6>Montant Paye:       "
						+ formatter.format(paymentInfo.getPaid().intValue()) + " " + baseCurrency + "</h6>"
						+ "	 <h6>Montant Du:         " + formatter.format(paymentInfo.getBalance().intValue()) + " "
						+ baseCurrency + "</h6>" + "	 <h6> </font><font  color=\"#0078ae\">Date Echeance:      "
						+ dateFormat.format(paymentInfo.getDueDate()) + "</font></h6>" + "	 <hr> " + "  <br/>");
				montantDue += paymentInfo.getBalance();
			}

			content.append("		</div>                                                                           "
					+ "	</div>                                                                               ");

			String recipients = Utils.getConfig("ORG_EMAIL")
					+ (paymentInfos.get(0).getFatherEmail() != null ? "," + paymentInfos.get(0).getFatherEmail() : "")
					+ (paymentInfos.get(0).getMotherEmail() != null ? "," + paymentInfos.get(0).getMotherEmail() : "")
					+ (paymentInfos.get(0).getTutorEmail() != null ? "," + paymentInfos.get(0).getTutorEmail() : "")
					+ (paymentInfos.get(0).getStudentEmail() != null ? "," + paymentInfos.get(0).getStudentEmail()
							: "");

			String additionalRecipients = Utils.getConfig("ORG_FINANCE_TEAM");
			recipients += (additionalRecipients == null ? "" : "," + additionalRecipients);
			String mail = Constants.EMAIL_TEMPLATE_2;
			mail = mail.replace("AUTHOR", "L'administration");
			mail = mail.replace("EMAIL_BODY",
					content.toString().replace("@@montantDue@@", formatter.format(montantDue.intValue())));
			mail = mail.replace("ORG_WEBSITE", Utils.getConfig("ORG_WEBSITE"));
			mail = mail.replaceAll("ORG_NAME", Utils.getConfig("ORG_NAME"));
			mail = mail.replaceAll("ORG_ADDRESS", Utils.getConfig("ORG_ADDRESS") + "<br>" + Utils.getConfig("ORG_PHONE")
					+ "<br>" + Utils.getConfig("ORG_MOBILE"));

			String sms = sdMess.toString().replace("@@montantDue@@", formatter.format(montantDue.intValue()));
			// Save Message
			User sender = (User) baseService.getById(User.class, 1L);

			// student
			if (paymentInfos.get(0).getStudentUserId() != null) {
				SDMessage sdm = new SDMessage();
				sdm.setBody(sms);
				sdm.setMsgType((short) 1);
				sdm.setStatus((short) 0);
				sdm.setSubject("Retard de payement");
				sdm.setSender(sender);
				User recipient = (User) baseService.getById(User.class, paymentInfos.get(0).getStudentUserId());
				sdm.setRecipient(recipient);
				baseService.save(sdm);
			}

			// father
			if (paymentInfos.get(0).getFatherUserId() != null) {
				SDMessage sdm = new SDMessage();
				sdm.setBody(sms);
				sdm.setMsgType((short) 1);
				sdm.setStatus((short) 0);
				sdm.setSubject("Retard de payement");
				sdm.setSender(sender);
				User recipient = (User) baseService.getById(User.class, paymentInfos.get(0).getFatherUserId());
				sdm.setRecipient(recipient);
				baseService.save(sdm);
			}

			// Mother
			if (paymentInfos.get(0).getMotherUserId() != null) {
				SDMessage sdm = new SDMessage();
				sdm.setBody(sms);
				sdm.setMsgType((short) 1);
				sdm.setStatus((short) 0);
				sdm.setSubject("Retard de payement");
				sdm.setSender(sender);
				User recipient = (User) baseService.getById(User.class, paymentInfos.get(0).getMotherUserId());
				sdm.setRecipient(recipient);
				baseService.save(sdm);
			}

			// Tutor
			if (paymentInfos.get(0).getTutorUserId() != null) {
				SDMessage sdm = new SDMessage();
				sdm.setBody(sms);
				sdm.setMsgType((short) 1);
				sdm.setStatus((short) 0);
				sdm.setSubject("Retard de payement");
				sdm.setSender(sender);
				User recipient = (User) baseService.getById(User.class, paymentInfos.get(0).getTutorUserId());
				sdm.setRecipient(recipient);
				baseService.save(sdm);
			}

			SimpleMail.sendMail(transport, session, Utils.getConfig("ORG_NAME") + " : Retard de payement", mail,
					Utils.getConfig("ORG_EMAIL"), recipients , false);
			System.out.println(">>RELANCE: Relance envoye  a " + recipients);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	

	private void sendSMS(List<StudentTuitionVO> paymentInfos, String baseCurrency) {
		try {

			DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
			DecimalFormat formatter = (DecimalFormat) NumberFormat.getInstance(Locale.US);
			DecimalFormatSymbols symbols = formatter.getDecimalFormatSymbols();
			symbols.setGroupingSeparator(' ');
			formatter.setDecimalFormatSymbols(symbols);
			StringBuffer content = new StringBuffer();
			content.append("Bonjour " + paymentInfos.get(0).getStudentFirstName() + " "
					+ paymentInfos.get(0).getStudentLastName() + ", \n"
					+ "Vous avez un retard de payement de  @@montantDue@@ " + baseCurrency + " à "
					+ Utils.getConfig("ORG_NAME") + "\n Veuillez passer à la caisse." + "\n"
					+ Utils.getConfig("ORG_MOBILE"));
			Double montantDue = 0d;

			for (StudentTuitionVO paymentInfo : paymentInfos) {
				/*
				 * content.append("\nAnnee:     " + paymentInfo.getSchoolYear() +
				 * "\nType de frais: " + paymentInfo.getTypeName() + "\nTotal du frais: " +
				 * formatter.format(paymentInfo.getAmount().intValue()) + " " + baseCurrency +
				 * "\nMontant Paye: " + formatter.format(paymentInfo.getPaid().intValue()) + " "
				 * + baseCurrency + "\nMontant Du: " +
				 * formatter.format(paymentInfo.getBalance().intValue()) + " " + baseCurrency +
				 * "\nDate Echeance: " + dateFormat.format(paymentInfo.getDueDate()) +
				 * "\n---------");
				 */ montantDue += paymentInfo.getBalance();
			}

			// content.append("\nL'administration");
			// content.append("\n" + Utils.getConfig("ORG_NAME"));
			// content.append("\n" + Utils.getConfig("ORG_ADDRESS"));
			// content.append("\n" + Utils.getConfig("ORG_PHONE"));
			// content.append("\n" + Utils.getConfig("ORG_MOBILE"));

			String userName = Utils.getConfig("CLICK_SEND_USER");
			String pass = Utils.getConfig("CLICK_SEND_PASS");
			String senderPhone = Utils.getConfig("CLICK_SEND_FROM_PHONE");
			String sms = content.toString().replace("@@montantDue@@", formatter.format(montantDue.intValue()));

			/*
			 * SendSms.sendClickSendSMS(sms, this.getPhone("+16783145397"), userName, pass,
			 * senderPhone); SendSms.sendClickSendSMS(sms, this.getPhone("92 71 30 37"),
			 * userName, pass, senderPhone); SendSms.sendClickSendSMS(sms,
			 * this.getPhone("99891375"), userName, pass, senderPhone);
			 */

			/*
			SendSms.sendClickSendSMS(sms, this.getPhone(paymentInfos.get(0).getFatherPhone()), userName, pass,
					senderPhone);
			SendSms.sendClickSendSMS(sms, this.getPhone(paymentInfos.get(0).getMotherPhone()), userName, pass,
					senderPhone);
			SendSms.sendClickSendSMS(sms, this.getPhone(paymentInfos.get(0).getStudentPhone()), userName, pass,
					senderPhone);
			SendSms.sendClickSendSMS(sms, this.getPhone(paymentInfos.get(0).getTutorPhone()), userName, pass,
					senderPhone);
				*/

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}


	private String getPhone(String str) {
		if (str != null && str.trim().length() > 0) {
			return str.startsWith("+") ? str.replaceAll(" ", "") : ("+228" + str.replaceAll(" ", ""));
		}
		return null;
	}

}

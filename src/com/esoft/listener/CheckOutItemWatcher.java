package com.esoft.listener;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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
import com.esoft.service.ProductService;
import com.esoft.util.Constants;
import com.esoft.util.SimpleMail;
import com.esoft.util.Utils;
import com.esoft.vo.ProductCopyUserVO;

@Component
public class CheckOutItemWatcher {
	
	@Autowired
	ProductService productService;
	
	Map<String, List<ProductCopyUserVO>> pcuInfoMap = new HashMap<>();
	
	//@Scheduled(fixedDelay = 3600000)
    public void getDueRentals() {
		getProductCopyUserVOs(false);
	}
	
    //@Scheduled(fixedDelay = 3600000)
    public void getRemindRentals() {
		getProductCopyUserVOs(true);
	}
	
    public void getProductCopyUserVOs(boolean isReminder) {
		
		pcuInfoMap = new HashMap<>();
		
		List<ProductCopyUserVO> pcuInfoList = productService.getProductCopyUserVos(isReminder);
		String mailHost = Utils.getConfig("ORG_SMTP");
		String mailUser = Utils.getConfig("ORG_EMAIL");
		String mailPassword = Utils.getConfig("ORG_EMAIL_PASSWORD");
				
		Session session = SimpleMail.getSession(mailHost, mailUser, mailPassword);
		Transport transport = null;
		try {
			transport = session.getTransport("smtp");
			transport.connect();
			
			Map<Long, List<ProductCopyUserVO>> mapPcu = 
			          pcuInfoList.stream()
			                .collect(Collectors.groupingBy(ProductCopyUserVO::getUserId, 
			                		HashMap::new, Collectors.toCollection(ArrayList::new)));
			
			for (List<ProductCopyUserVO> value : mapPcu.values()) {
				sendMail(transport, session, value);
			}
			
			transport.close();
			
			productService.updateProductCopyUserLatestRemindDate(pcuInfoList);
			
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
				e.printStackTrace();
			}
		}
		
		
    }
	
	
	private void sendMail(Transport transport, Session session, List<ProductCopyUserVO> pcuInfos ) {
		try {

			DateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");

			StringBuffer content = new StringBuffer();
			StringBuffer sdMess = new StringBuffer();
			content.append("<div class=\"row\">                                                 "
					+ "		<div class=\"col-xs-12\">                                                        "
					+ "			<i class=\"fa fa-thumbs-up fa-5x text-green-300\"> Bonjour, ceci est un rappel pour des produits que vous avez empruntes. "
					+ "Des penalites pourraient etre appliquees au cas ou vous ne les retournez pas a temps. "
					+ " </i> <br/>"
					+ "			<div class=\"invoice-title\">                                                "
					+ "				<h3>Emprunteur: " + pcuInfos.get(0).getUserFirstName() 
					+ " " + pcuInfos.get(0).getUserLastName() + "</h3><div/>"
					+ "				<h3><font size=\"3\" color=\"red\">" + "</font></h3>"					
					+ "			<br/><hr /><br/>                                                                       ");
			Double montantDue = 0d;	
			for (ProductCopyUserVO pcuInfo : pcuInfos) {		
				sdMess.append("<h5>Nom du produit:     " + pcuInfo.getProductName() + "</h5>"
				+ "<h5>Code du produit:    " + pcuInfo.getCode() + "</h5>"  
				+ "<h5>Date d'emprunt:     " + dateFormat.format(pcuInfo.getIssueDate()) + "</h5>"
				+ "<h5><font color=\"#0078ae\">Date Echeance:      " + dateFormat.format(pcuInfo.getDueDate()) + "</font></h5>"
				+ "	 <hr> "
				+ "  <br/>");
				content.append(
				  "  <h5 class=\"pull-right\">Nom du produit:     " + pcuInfo.getProductName() + "</h5>"
				+ "  <h5 class=\"pull-right\">Code du produit:    " + pcuInfo.getCode() + "</h5>"  
				+ "  <h5 class=\"pull-right\">Date d'emprunt:     " + dateFormat.format(pcuInfo.getIssueDate()) + "</h5>"
				+ "	 <h5 class=\"pull-right\"><font color=\"red\">Date Echeance:      " + dateFormat.format(pcuInfo.getDueDate()) + "</font></h5>"
				+ "	 <hr> "
				+ "  <br/>");
			}
			
			content.append("		</div>                                                                           "
				+ "	</div>                                                                               ");
			
			String additionalRecipients = Utils.getConfig("ORG_INVENTORY_TEAM");
			String recipients = Utils.getConfig("ORG_EMAIL")
				+ (pcuInfos.get(0).getUserEmail() != null ? "," + pcuInfos.get(0).getUserEmail() : "");
			recipients+=(additionalRecipients==null?"":"," +additionalRecipients);
			String mail = Constants.EMAIL_TEMPLATE_2;
			mail = mail.replace("AUTHOR", "L'administration");
			mail = mail.replace("EMAIL_BODY", content.toString());
			mail = mail.replace("ORG_WEBSITE", Utils.getConfig("ORG_WEBSITE"));
			mail = mail.replaceAll("ORG_NAME", Utils.getConfig("ORG_NAME"));
			mail = mail.replaceAll("ORG_ADDRESS", Utils.getConfig("ORG_ADDRESS"));
	
			//Save Message 
			User sender = (User) productService.getById(User.class, 1L);
			
			//student
			if( pcuInfos.get(0).getUserId()!=null){
				SDMessage sdm = new SDMessage(); 
				sdm.setBody(sdMess.toString());
				sdm.setMsgType((short)1);
				sdm.setStatus((short)0);
				sdm.setSubject("Retard de retour d'un emprunt");
				sdm.setSender(sender);
				User recipient = (User) productService.getById(User.class, pcuInfos.get(0).getUserId());
				sdm.setRecipient(recipient);
				productService.save(sdm);
			}

			
			SimpleMail.sendMail(transport, session,
					Utils.getConfig("ORG_NAME") + " : Retard de retour d'un emprunt",
					mail, Utils.getConfig("ORG_EMAIL"), recipients, false);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	

}

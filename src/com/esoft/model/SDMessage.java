package com.esoft.model;

import javax.persistence.*;

import com.esoft.util.Utils;

@Table(name = "SD_MESSAGE")
@Entity
public class SDMessage extends BaseEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "SD_MESSAGE_ID")
	private Long id;

	/**
	 * 1 - Alert 2 - SD Message
	 */
	@Column(name = "MSG_TYPE")
	private Short msgType;

	@Column(name = "SUBJECT")
	private String subject;

	@ManyToOne
	@JoinColumn(name = "RECIPIENT_ID")
	private User recipient;

	@ManyToOne
	@JoinColumn(name = "SENDER_ID")
	private User sender;

	@ManyToOne
	@JoinColumn(name = "MAIL_ID")
	private Mail mail;
	/**
	 * 0 - new 1 - read
	 */
	@Column(name = "STATUS")
	private Short status = 0;

	@Column(name = "BODY")
	private String body;

	@Transient
	private User[] recipients;
	
	@Transient
	private boolean sendMail;
 
	public boolean isSendMail() {
		return sendMail;
	}

	public void setSendMail(boolean sendMail) {
		this.sendMail = sendMail;
	}

	public User[] getRecipients() {
		return recipients;
	}

	public void setRecipients(User[] recipients) {
		this.recipients = recipients;
	}

	@Override
	public Long getId() {
		// TODO Auto-generated method stub
		return id;
	}

	public Mail getMail() {
		return mail;
	}

	public void setMail(Mail mail) {
		this.mail = mail;
	}

	public String getSubject() {
		return mail == null ? subject : mail.getSubject();
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getBody() {
		return mail == null ? body : mail.getBody();
	}

	public void setBody(String body) {
		this.body = body;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Short getStatus() {
		return status;
	}

	public void setStatus(Short status) {
		this.status = status;
	}

	public Short getMsgType() {
		return msgType;
	}

	public void setMsgType(Short msgType) {
		this.msgType = msgType;
	}

	public User getRecipient() {
		return recipient;
	}

	public void setRecipient(User recipient) {
		this.recipient = recipient;
	}

	public User getSender() {
		return sender;
	}

	public void setSender(User sender) {
		this.sender = sender;
	}
	
	@Transient
	public String getShortMessage() {
		return this.getBody() != null && this.getBody().length() > 50 ? Utils.truncateHTML(this.getBody(),50,"...") : this.getBody();
	}


}

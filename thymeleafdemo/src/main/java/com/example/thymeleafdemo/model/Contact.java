package com.example.thymeleafdemo.model;


import org.hibernate.annotations.GenericGenerator;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="contact_msg")
public class Contact extends BaseEntity {
	
	
	@Id
	@GeneratedValue(strategy= GenerationType.AUTO,generator="native")
	@GenericGenerator(name= "native",strategy="native")
	@Column(name = "contact_id")
	private int contactId;
	
	@NotBlank(message="Please Enter Name")
	@Size(min=3,message="Please give Valid Name")
	private String name;
	
	@NotBlank(message="Please Enter Mobile No")
	@Pattern(regexp="^[0-9]{10}$",message="Please give valid Mobile No")
	private String mobileNum;
	
	@NotBlank(message="Please Enter Email Id")
	@Email(message="Please Enter a valid Email Id")
	private String email;
	
	@NotBlank(message="Please Enter Subject")
	private String subject;
	
	@NotBlank(message="Please Enter detailed message on query")
	private String message;
	
	private String status;
	
	
	
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getMobileNum() {
		return mobileNum;
	}
	public void setMobileNum(String mobileNum) {
		this.mobileNum = mobileNum;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	
	
	public int getContactId() {
		return contactId;
	}
	public void setContactId(int contactId) {
		this.contactId = contactId;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	@Override
	public String toString() {
		return "Contact [name=" + name + ", mobileNum=" + mobileNum + ", email=" + email + ", subject=" + subject
				+ ", message=" + message +"contactId=" +contactId+ "]";
	}
	
	
	
		
	
	
	

}

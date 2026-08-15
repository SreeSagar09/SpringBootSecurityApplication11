package com.app.model;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;



@Entity
@Table(name = "user")
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "user_id")
	private Integer userId;
	
	@Column(name = "user_name")
	private String userName;
	
	@Column(name = "raw_password")
	private String rawPassword;
	
	@Column(name = "enc_password")
	private String encPassword;
	
	@Column(name = "first_name")
	private String firstName;
	
	@Column(name = "last_name")
	private String lastName;
	
	@Column(name = "address")
	private String address;
	
	@Column(name = "created_date")
	private Date createDate;
	
	@Column(name = "updated_date")
	private Date updatedDate;

	public User() {
		super();
	}

	public User(Integer userId, String userName, String rawPassword, String encPassword, String firstName,
			String lastName, String address, Date createDate, Date updatedDate) {
		super();
		this.userId = userId;
		this.userName = userName;
		this.rawPassword = rawPassword;
		this.encPassword = encPassword;
		this.firstName = firstName;
		this.lastName = lastName;
		this.address = address;
		this.createDate = createDate;
		this.updatedDate = updatedDate;
	}

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getRawPassword() {
		return rawPassword;
	}

	public void setRawPassword(String rawPassword) {
		this.rawPassword = rawPassword;
	}

	public String getEncPassword() {
		return encPassword;
	}

	public void setEncPassword(String encPassword) {
		this.encPassword = encPassword;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Date getCreateDate() {
		return createDate;
	}

	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}

	public Date getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(Date updatedDate) {
		this.updatedDate = updatedDate;
	}
	
	@Override
	public String toString() {
		return "Users [userId=" + userId + ", userName=" + userName + ", rawPassword=" + rawPassword
				+ ", encPassword=" + encPassword + ", firstName=" + firstName + ", lastName=" + lastName + ", address="
				+ address + ", createDate=" + createDate + ", updatedDate=" + updatedDate + "]";
	}

	@Override
	public boolean equals(Object object) {
		if(object != null && object instanceof User) {
			return this.userId.equals(((User)object).getUserId());
		}
		return false;
	}
	
}
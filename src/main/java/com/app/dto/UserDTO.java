package com.app.dto;

import com.app.model.User;

public class UserDTO {
	private Integer userId;
	private String userName;
	private String rawPassword;
	private String firstName;
	private String lastName;
	private String fullName;
	private String address;
	private String createDate;
	private String updatedDate;
	
	public UserDTO() {
		super();
	}

	public UserDTO(UserDTOBuilder object) {
		this.userId = object.userId;
		this.userName = object.userName;
		this.firstName = object.firstName;
		this.lastName = object.lastName;
		this.fullName = object.fullName;
		this.address = object.address;
		this.createDate = object.createDate;
		this.updatedDate = object.updatedDate;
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

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getCreateDate() {
		return createDate;
	}

	public void setCreateDate(String createDate) {
		this.createDate = createDate;
	}

	public String getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(String updatedDate) {
		this.updatedDate = updatedDate;
	}
	
	public static class UserDTOBuilder {
		private Integer userId;
		private String userName;
		private String firstName;
		private String lastName;
		private String fullName;
		private String address;
		private String createDate;
		private String updatedDate;
		
		public UserDTOBuilder(User object) {
			this.userId = object.getUserId();
			this.userName = object.getUserName();
			this.firstName = object.getFirstName();
			this.lastName  = object.getLastName();
			if(object.getLastName() != null && !object.getLastName().trim().isEmpty()) {
				this.fullName = object.getFirstName()+" "+object.getLastName();
			}else {
				this.fullName = object.getFirstName();
			}
			this.address = object.getAddress();
		}
		
		public UserDTOBuilder setCreateDate(String createDate) {
			this.createDate = createDate;
			return this;
		}
		
		public UserDTOBuilder setUpdatedDate(String updatedDate) {
			this.updatedDate = updatedDate;
			return this;
		}
		
		public UserDTO build() {
			return new UserDTO(this);
		}
	}
}
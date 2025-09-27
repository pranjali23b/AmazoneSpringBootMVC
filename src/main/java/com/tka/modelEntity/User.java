package com.tka.modelEntity;

import org.springframework.stereotype.Component;

@Component  // spring - bean
public class User {

	String userName;
	String pass;

	public User() {
	}

	@Override
	public String toString() {
		return "User [userName=" + userName + ", pass=" + pass + "]";
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPass() {
		return pass;
	}

	public void setPass(String pass) {
		this.pass = pass;
	}
}

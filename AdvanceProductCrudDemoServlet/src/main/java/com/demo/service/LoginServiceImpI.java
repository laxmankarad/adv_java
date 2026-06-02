package com.demo.service;


import com.demo.dao.LoginDao;
import com.demo.dao.LoginDaoImpI;
import com.demo.model.MyUser;

public class LoginServiceImpI implements LoginService{
	private LoginDao ldao;

	public LoginServiceImpI() {
	
		this.ldao = new LoginDaoImpI();
	}

	@Override
	public MyUser validateUser(String uname, String password) {
		return ldao.authenticateUSer(uname,password);
	}
	

}
package com.LearnFrameWork.TestCases;

import org.openqa.selenium.support.PageFactory;

import com.LearnFrameWork.Pages.BaseClass;
import com.LearnFrameWork.Pages.LoginPage;

import utility.ExcelDataReader;

public class LoginOrangeHRM extends BaseClass {
	public void loginApp() {
		ExcelDataReader excel = new ExcelDataReader();
		excel.getStringData("LoginHRM", 0, 0);
		LoginPage loginHRM = PageFactory.initElements(driver, LoginPage.class);
		loginHRM.LoginHRM(excel.getStringData("LoginHRM", 0, 0), excel.getStringData("LoginHRM", 0, 1));
	}
}

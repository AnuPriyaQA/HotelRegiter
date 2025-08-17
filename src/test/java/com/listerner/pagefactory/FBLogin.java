package com.listerner.pagefactory;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.listerner.basepackage.ListenerBaseClass;


public class FBLogin extends ListenerBaseClass{

	public FBLogin() {
		PageFactory.initElements(driver, this);
	}
	//FaceBook
	@FindBy(id="email")
	public WebElement username;
 	@FindBy(id="pass")
	public WebElement password;
 	@FindBy(xpath="//button[@type='submit']")
	public WebElement click;
}




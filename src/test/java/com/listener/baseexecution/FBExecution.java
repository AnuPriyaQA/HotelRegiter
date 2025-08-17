package com.listener.baseexecution;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.listener.baseexecution.FBExecution;
import com.listerner.basepackage.ListenerBaseClass;

	public class FBExecution {
		@BeforeClass(alwaysRun=true)
		public void before() {
			System.out.println("DB Connection Open");
		}
		@AfterClass(alwaysRun=true)
		public void after() {
			System.out.println("DB Connection Close");
		}
		@BeforeGroups("Links")
		public void casesgroup() {
			System.out.println("Cases group");
		}
	@Test(groups={"Cases"},enabled=true)
	public void fblogin() throws InterruptedException {
		ListenerBaseClass.getUrl("https://www.facebook.com/");
//		FBLogin logref = new FBLogin();
//		logref.username.sendKeys("AnuPriya");
//		Thread.sleep(3000);
//		logref.password.sendKeys("Aug0925");
//		Thread.sleep(3000);
//		logref.click.click();
	}
	@Test(groups={"Cases"},enabled=true)
	public void demoqa() {
		ListenerBaseClass.getUrl("https://demoqa.com/");
		Assert.assertTrue(false);
	}


	@BeforeMethod(alwaysRun = true)
	public void launch() {
		ListenerBaseClass.browserLaunch();
	}
	@AfterMethod(alwaysRun = true)
	public void closebrowser() {
		ListenerBaseClass.browserClose();
	
	}
			

}

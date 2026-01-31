package com.test;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNg {
	
	@BeforeSuite
	public void setup() {
		System.out.println("Setup is done");
	}
	@BeforeTest
	public void login() {
		System.out.println("login sucessful");
	}
	@BeforeClass
	public void launchbrowser() {
		System.out.println("Browser is launched");
	}
	@BeforeMethod
	public void enterURL() {
		System.out.println("URL: google");
	}
	@Test
	public void TitleTest() {
		System.out.println("Tittle is google");
	}
	@Test
	public void AnotherTest() {
		System.out.println("Another Test");
	}
	@AfterMethod
	public void logout() {
		System.out.println("Logout");
	}
	@AfterClass
	public void closeBrowser() {
		System.out.println("closed");
	}
	@AfterTest
	public void deleteAllCookies() {
		System.out.println("delete coockies");
	}
	@AfterSuite
	public void generatereport() {
		System.out.println("Report is done");
	}
}

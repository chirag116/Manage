package testCases;

import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import automationEngine.ApplicationSetup;
import businesslogic.LoginBL;
import businesslogic.LoginNegativeBL;
import utilities.CommonUtilities;
import utilities.ExtentReportBuilder;

public class LoginNegativeTC extends ApplicationSetup {
	LoginBL loginbl = new LoginBL();
	LoginNegativeBL loginnegativebl = new LoginNegativeBL();
	CommonUtilities commonutilities = new CommonUtilities();

	
	@SuppressWarnings("deprecation")
	@Test(groups = { "Smoke", "Regression" }, priority = 1)
	@Parameters({ "browser" })
	public void withoutEmail(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("withoutEmail TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			
			loginbl.enterPassword(driver);
			loginbl.clickonsigninButton(driver);
			loginnegativebl.withoutEmail(driver);
			
			
			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"withoutEmail Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
					commonutilities.generateRandomNumericString());
			ExtentReportBuilder.CompleteTest();
		} catch (Exception e) {
			Thread thread = new Thread();
			thread.interrupt();
			log.info(e.getMessage());
			ExtentReportBuilder.ReportTestStep("Error in " + Thread.currentThread().getStackTrace()[2].getMethodName(),
					"ERROR", commonutilities.generateRandomNumericString());
			ExtentReportBuilder.CompleteTest();
			Assert.fail();
		}
	}
	
	
	@SuppressWarnings("deprecation")
	@Test(groups = { "Smoke", "Regression" }, priority = 2)
	@Parameters({ "browser" })
	public void withoutPassword(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("WithoutPassword TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			
			loginbl.enterEmail(driver);
			loginbl.clickonsigninButton(driver);
			loginnegativebl.withoutPassword(driver);
			
			
			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"Without password " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
					commonutilities.generateRandomNumericString());
			ExtentReportBuilder.CompleteTest();
		} catch (Exception e) {
			Thread thread = new Thread();
			thread.interrupt();
			log.info(e.getMessage());
			ExtentReportBuilder.ReportTestStep("Error in " + Thread.currentThread().getStackTrace()[2].getMethodName(),
					"ERROR", commonutilities.generateRandomNumericString());
			ExtentReportBuilder.CompleteTest();
			Assert.fail();
		}
	}
	
	@SuppressWarnings("deprecation")
	@Test(groups = { "Smoke", "Regression" }, priority = 3)
	@Parameters({ "browser" })
	public void withoutEmailAndPassword(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("WithoutEmailAndPassword TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			loginbl.clickonsigninButton(driver);
			loginnegativebl.withoutEmailandPassword(driver);
			
			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"WithoutEmailAndPassword " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
					commonutilities.generateRandomNumericString());
			ExtentReportBuilder.CompleteTest();
		} catch (Exception e) {
			Thread thread = new Thread();
			thread.interrupt();
			log.info(e.getMessage());
			ExtentReportBuilder.ReportTestStep("Error in " + Thread.currentThread().getStackTrace()[2].getMethodName(),
					"ERROR", commonutilities.generateRandomNumericString());
			ExtentReportBuilder.CompleteTest();
			Assert.fail();
		}
	}
	
	
	@SuppressWarnings("deprecation")
	@Test(groups = { "Smoke", "Regression" }, priority = 4)
	@Parameters({ "browser" })
	public void invalidCredentail(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("InvalidCredetial TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			
			loginnegativebl.invalidcredential(driver);
			
			
			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"InvalidCredetial " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
					commonutilities.generateRandomNumericString());
			ExtentReportBuilder.CompleteTest();
		} catch (Exception e) {
			Thread thread = new Thread();
			thread.interrupt();
			log.info(e.getMessage());
			ExtentReportBuilder.ReportTestStep("Error in " + Thread.currentThread().getStackTrace()[2].getMethodName(),
					"ERROR", commonutilities.generateRandomNumericString());
			ExtentReportBuilder.CompleteTest();
			Assert.fail();
		}
	}
}

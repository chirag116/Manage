package testCases;

import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import automationEngine.ApplicationSetup;
import businesslogic.MyIncidentBL;
import objectRepository.MyIncidentOR;
import utilities.CommonUtilities;
import utilities.ExtentReportBuilder;

public class MyIndicentTC extends ApplicationSetup {
	MyIncidentBL myindicentbl = new MyIncidentBL();
	CommonUtilities commonutilities = new CommonUtilities();

	
	@SuppressWarnings("deprecation")
	@Test(groups = { "Smoke", "Regression" }, priority = 4)
	@Parameters({ "browser" })
	public void loginsucessfull(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("Login TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			myindicentbl.loginsucessfully(driver);

			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"Login Function Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	@Test(groups = { "Smoke", "Regression" }, priority = 5)
	@Parameters({ "browser" })
	public void clickonmyincidenttab(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("My Incident tab" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			myindicentbl.createIncidenttab(driver);

			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"My Incident tab" + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	@Test(groups = { "Smoke", "Regression" }, priority = 6)
	@Parameters({ "browser" })
	public void enterIncidentTitleTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("Login TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			myindicentbl.enterIncidentTitle(driver);

			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"Enter Incident Title" + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	@Test(groups = { "Smoke", "Regression" }, priority = 7)
	@Parameters({ "browser" })
	public void selectCategoryTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("Login TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			myindicentbl.selectCategory(driver);

			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"Select Category" + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	@Test(groups = { "Smoke", "Regression" }, priority = 8)
	@Parameters({ "browser" })
	public void selectCategoryasfireextinguisherTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("select Category as fire extinguisher TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			myindicentbl.selectCategoryasfireextinguisher(driver);

			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"Select Category as fire extinguisher " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	@Test(groups = { "Smoke", "Regression" }, priority = 9)
	@Parameters({ "browser" })
	public void priorityTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("Login TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			myindicentbl.priority(driver);

			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"Priority data" + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	@Test(groups = { "Smoke", "Regression" }, priority = 10)
	@Parameters({ "browser" })
	public void incidentDateTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("IncidentDate TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			myindicentbl.setIncidentDate(driver);

			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"incident Date" + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	@Test(groups = { "Smoke", "Regression" }, priority = 11)
	@Parameters({ "browser" })
	public void timeTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("Select Year TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			myindicentbl.setIncidentTime(driver);
			
			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"Select Year" + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	@Test(groups = { "Smoke", "Regression" }, priority = 12)
	@Parameters({ "browser" })
	public void incidentAddressTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("Incident Address TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			myindicentbl.incidentAddress(driver);
			
			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"Incident AddressTC" + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	@Test(groups = { "Smoke", "Regression" }, priority = 13)
	@Parameters({ "browser" })
	public void incidentAreaTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("Incident Area TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			myindicentbl.incidentArea(driver);
			
			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"Incident Area TC" + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	@Test(groups = { "Smoke", "Regression" }, priority = 14)
	@Parameters({ "browser" })
	public void incidentDescriptionTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("Incident Description TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			myindicentbl.incidentDescription(driver);
			
			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"Incident Description TC" + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	@Test(groups = { "Smoke", "Regression" }, priority = 15)
	@Parameters({ "browser" })
	public void uploadFileTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("Upload File TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			myindicentbl.uploadFile(driver);
			myindicentbl.clickoncreateIncidentbutton(driver);
			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"Upload File TC" + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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

package testCases;

import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import automationEngine.ApplicationSetup;
import businesslogic.ManageTeamsBL;
import utilities.CommonUtilities;
import utilities.ExtentReportBuilder;

public class ManageTeamsTC extends ApplicationSetup{

	
	ManageTeamsBL manageteamsbl = new ManageTeamsBL();
	CommonUtilities commonutilities = new CommonUtilities();
	
	@SuppressWarnings("deprecation")
	@Test(groups = { "Smoke", "Regression" }, priority = 1)
	@Parameters({ "browser" })
	public void userClickOnManageTeamsTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("User click on manage teams TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			manageteamsbl.clickonmanageteams(driver);

			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"User click on manage teams Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	public void userClickOnAddNewTeamTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("User click on add new team TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			manageteamsbl.clickonaddnewteam(driver);

			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"User click on add new teams Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	public void userClickOnCancelButtonTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("User click on Cancel button TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			manageteamsbl.clickonCancelButton(driver);

			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"User click on Cancel button Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	public void userClickOnNoButtonTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("User click on No button TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			manageteamsbl.clickonNoButton(driver);

			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"User click on No button Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	public void userClickOnYesButtonTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("User click on Yes button TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			manageteamsbl.clickonYesButton(driver);

			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"User click on Yes button Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	public void userenterTeamName(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("User enter team name TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			manageteamsbl.enterTeamName(driver);

			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"User enter team name Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	public void userSearchTeamName(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("User search team name TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			manageteamsbl.searchTeamName(driver);

			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"User search team name Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	public void teamResult(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("Team result TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			manageteamsbl.teamResult(driver);

			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"Team result Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	public void clickonEditTeam(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("Click on edit team TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			manageteamsbl.editTeamName(driver);
			
			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"Click on edit team TC Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	public void clickonNobuttonUnderCancel(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("Click on No under cancel TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			manageteamsbl.clickOnNoUnderCancel(driver);
			
			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"Click on No under cancel TC Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	public void clickOnYesUnderCancelTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("Click on Yes button under cancel TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			manageteamsbl.clickOnYesUnderCancel(driver);
			
			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"Click on Yes button under cancel TC Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	public void clickOnUpdateTeamTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("Click on Yes button under cancel TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			manageteamsbl.clickOnUpdateTeam(driver);
			
			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"Click on Yes button under cancel TC Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	public void toastMessageVerificationTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("Toast Message Verification TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			manageteamsbl.toastMessageVerification(driver);
			
			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"Click on Yes button under cancel TC Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	public void clickOnDeleteTeamButtonTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("Delete team button TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			manageteamsbl.clickOnDeleteTeamButton(driver);
			
			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"Click on Delete team button TC Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	public void clickOnYesIamSureButtonTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("Yes I am Sure TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			manageteamsbl.clickOnYesIamSureButton(driver);
			
			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"Click on Yes I am sure button TC Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	@Test(groups = { "Smoke", "Regression" }, priority = 16)
	@Parameters({ "browser" })
	public void teamDeletedTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("Team deleted TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			manageteamsbl.teamDeleted(driver);
			
			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"Team deleted TC Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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

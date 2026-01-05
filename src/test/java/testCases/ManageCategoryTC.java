package testCases;

import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import automationEngine.ApplicationSetup;
import businesslogic.ManageCategoryBL;
import utilities.CommonUtilities;
import utilities.ExtentReportBuilder;

public class ManageCategoryTC extends ApplicationSetup{

	
	ManageCategoryBL managecategorybl = new ManageCategoryBL();
	CommonUtilities commonutilities = new CommonUtilities();
	
	@SuppressWarnings("deprecation")
	@Test(groups = { "Smoke", "Regression" }, priority = 5)
	@Parameters({ "browser" })
	public void userloginsuccessfullyTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("User login into application successfully TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			managecategorybl.loginsucessfully(driver);

			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"User login successfully Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	public void clickonSystemconfigurationTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("Systemconfiguration TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			managecategorybl.clickonsystemconfiguration(driver);

			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"User click on systemconfiguration tab Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	public void clickonManageCategoryTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("ManageCategory TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			managecategorybl.clickonManageCategory(driver);

			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"User click on managecategory tab Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	public void clickonAddNewCategoryTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("Addnewcategory TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			managecategorybl.clickAddNewCategory(driver);
			managecategorybl.clickonCancel(driver);
			
			
			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"User click on add new category tab Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	public void enterCategoryNameTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("enterCategoryName TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			managecategorybl.enterCategoryName(driver);

			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"enterCategoryName Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	
	/*@SuppressWarnings("deprecation")
	@Test(groups = { "Smoke", "Regression" }, priority = 10)
	@Parameters({ "browser" })
	public void enterPriorityTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("enterPriority TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			managecategorybl.enterPriority(driver);

			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"enterPriority Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	}*/

	@SuppressWarnings("deprecation")
	@Test(groups = { "Smoke", "Regression" }, priority = 10)
	@Parameters({ "browser" })
	public void clickOnCreateCategoryButtonTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("clickOnCreateCategoryButton TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			managecategorybl.clickOnCreateCategoryButton(driver);

			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"clickOnCreateCategoryButton Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	public void categogyCreatedSuccessfullyTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("Category Created successfully TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			managecategorybl.categoryCreatedSuccessfully(driver);

			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"Category created successfully Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	public void searchCategoryTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("Search created category TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			managecategorybl.searchCategory(driver);

			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"Search created category TC Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	public void categoryResultTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("Category result TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			managecategorybl.categoryresult(driver);

			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"Category result TC Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	public void clickOnEditCategoryButtonTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("Click on edit category button TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			managecategorybl.clickOnEditCategoryButton(driver);

			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"Click on edit category button TC Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	public void clickOnUpdateCategoryButtonTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("Click on update category button TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			managecategorybl.clickOnUpdateCategoryButton(driver);

			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"Click on update category button TC Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	public void clickOnDeleteCategoryButtonTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("Click on delete category button TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			managecategorybl.clickOnDeleteCategoryButton(driver);

			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"Click on delete category button TC Passed " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	@Test(groups = { "Smoke", "Regression" }, priority = 17)
	@Parameters({ "browser" })
	public void clickYesIamSureButtonTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("Click on Yes I am sure button TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			managecategorybl.clickOnYesIamSureButton(driver);
			managecategorybl.categoryDeleted(driver);
			
			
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
	
	
	
}

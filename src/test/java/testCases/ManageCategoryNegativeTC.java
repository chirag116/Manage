package testCases;

import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import automationEngine.ApplicationSetup;
import businesslogic.ManageCategoryBL;
import businesslogic.ManageCategoryNegativeBL;
import utilities.CommonUtilities;
import utilities.ExtentReportBuilder;

public class ManageCategoryNegativeTC extends ApplicationSetup{

	ManageCategoryBL managecategorybl = new ManageCategoryBL();
	ManageCategoryNegativeBL managecategorynegativebl = new ManageCategoryNegativeBL();
	CommonUtilities commonutilities = new CommonUtilities();
	
	
	/*@SuppressWarnings("deprecation")
	@Test(groups = { "Smoke", "Regression" }, priority = 5)
	@Parameters({ "browser" })
	public void categoryAndPriorityRequired(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("Category and priority required TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			
			managecategorybl.clickonsystemconfiguration(driver);
			managecategorybl.clickonManageCategory(driver);
			managecategorybl.clickAddNewCategory(driver);
			//managecategorybl.clickOnCreateCategoryButton(driver);
			managecategorynegativebl.validationForNameAndCategory(driver);
			
			
			
			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"Category and priority required TC" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"Category and priority required TC " + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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
	@Test(groups = { "Smoke", "Regression" }, priority = 6)
	@Parameters({ "browser" })
	public void CategoryFieldAcceptsOnlyAlphabetsTC(String browser) throws Exception {
		ExtentReportBuilder.ReportInitialization("CategoryFieldAcceptsOnlyAlphabets TC" + " - " + browser);
		try {
			commonutilities.browserTCcounter(browser);

			
			managecategorybl.clickonsystemconfiguration(driver);
			managecategorybl.clickonManageCategory(driver);
			managecategorybl.clickAddNewCategory(driver);
			
			managecategorynegativebl.verifyCategoryFieldAcceptsOnlyAlphabets(driver);
			//managecategorybl.clickOnCreateCategoryButton(driver);
			
			
			ExtentReportBuilder.ReportTestStep("Console Messages:  ", "Pass",
					"CategoryFieldAcceptsOnlyAlphabets TC" + commonutilities.printTheConsoleMessage());
			ExtentReportBuilder.ReportTestStep(
					"CategoryFieldAcceptsOnlyAlphabets TC" + Thread.currentThread().getStackTrace()[2].getMethodName(), "PASS",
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

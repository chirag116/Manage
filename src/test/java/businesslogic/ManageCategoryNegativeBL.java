package businesslogic;

import java.io.IOException;
import java.text.ParseException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import objectRepository.ManageCategoryNegativeOR;
import objectRepository.ManageCategoryOR;
import utilities.CommonMethods;
import utilities.ExtentReportBuilder;
import utilities.RWExcel;

public class ManageCategoryNegativeBL extends ExtentReportBuilder{

	String mthName;
	CommonMethods commonmethods = new CommonMethods();
	Duration due = Duration.ofSeconds(30);
	RWExcel exceldata = new RWExcel();
	ManageCategoryNegativeOR managecategorynegativeor = new ManageCategoryNegativeOR();
	ManageCategoryOR managecategory = new ManageCategoryOR();
	
	
	//Verify the validation for name and category fields
	
	/*public void validationForNameAndCategory(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();
			
			
			commonmethods.setText(driver, managecategory.categoryname,exceldata.readCell("ManageCategory","Category empty"));
			
			String expectedresultcategoryrequired = commonmethods.getText(driver,managecategorynegativeor.categorynamerequired );

			String actualresultcategoryrequired = exceldata.readCell("ManageCategory", "CategoryNameIsRequired");

			
			String expectedresultpriorityrequired = commonmethods.getText(driver,managecategorynegativeor.priorityrequired );

			String actualresultpriorityrequired = exceldata.readCell("ManageCategory", "PriorityIsRequired");
			
			driver.navigate().refresh();
			
			if (expectedresultcategoryrequired.equals(actualresultcategoryrequired)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS",
						"Expected and Actual results match: " + actualresultcategoryrequired, mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL",
						"Expected [" + expectedresultcategoryrequired + "] but found [" + actualresultcategoryrequired + "]", mthName);
			}
			
			if (expectedresultpriorityrequired.equals(actualresultpriorityrequired)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS",
						"Expected and Actual results match: " + actualresultpriorityrequired, mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL",
						"Expected [" + expectedresultcategoryrequired + "] but found [" + actualresultpriorityrequired + "]", mthName);
			}
			
		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "Used is NOT entered the username" + e, mthName);
			e.printStackTrace();
			Assert.fail();
		}

	}*/
	
	
	//Verify the category field only accept the alphabetical value 
	
	public void verifyCategoryFieldAcceptsOnlyAlphabets(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();
			
			
			commonmethods.setText(driver, managecategory.categoryname ,exceldata.readCell("ManageCategory","CategoryNumeric"));
			
			String expectedresultcategoryalphabet = commonmethods.getText(driver,managecategorynegativeor.alphabetsallowed );

			String actualresultcategorycategoryalphabet = exceldata.readCell("ManageCategory", "CategoryNumeric");

			
						
			if (expectedresultcategoryalphabet.equals(actualresultcategorycategoryalphabet)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS",
						"Expected and Actual results match: " + actualresultcategorycategoryalphabet, mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL",
						"Expected [" + expectedresultcategoryalphabet + "] but found [" + actualresultcategorycategoryalphabet + "]", mthName);
			}
			
			
		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "Used is NOT entered the username" + e, mthName);
			e.printStackTrace();
			Assert.fail();
		}

	}
	
}

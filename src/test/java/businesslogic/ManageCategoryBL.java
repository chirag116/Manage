package businesslogic;

import java.io.IOException;
import java.text.ParseException;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import objectRepository.ManageCategoryOR;
import utilities.CommonMethods;
import utilities.ExtentReportBuilder;
import utilities.RWExcel;

public class ManageCategoryBL extends ExtentReportBuilder {

	String mthName;
	CommonMethods commonmethods = new CommonMethods();
	ManageCategoryOR managecategory = new ManageCategoryOR();
	Duration due = Duration.ofSeconds(30);
	RWExcel exceldata = new RWExcel();

	// Verify the user successfully login in application

	public void loginsucessfully(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();

			commonmethods.checkElementVisibility(driver, managecategory.loginsuccessfull);
			String expectedresult = commonmethods.getText(driver, managecategory.loginsuccessfull);

			String actualresult = exceldata.readCell("loginpage", "message");

			if (expectedresult.equals(actualresult)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS",
						"Expected and Actual results match: " + actualresult, mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL",
						"Expected [" + expectedresult + "] but found [" + actualresult + "]", mthName);
			}

		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "Result not matched" + e, mthName);
			e.printStackTrace();
			Assert.fail();
		}

	}

	// verify user click on system configuration tab

	public void clickonsystemconfiguration(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();

			commonmethods.click(driver, managecategory.systemconfigration);

			if (commonmethods.isElementPresent(driver, managecategory.systemconfigration)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User clicked on system configuration tab",
						mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on system configuration tab",
						mthName);
			}
		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on system configuration tab" + e,
					mthName);
			e.printStackTrace();
			Assert.fail();
		}

	}

	public void clickonManageCategory(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();

			commonmethods.click(driver, managecategory.managecategory);

			if (commonmethods.isElementPresent(driver, managecategory.managecategory)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User clicked on manage category tab", mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on manage category tab",
						mthName);
			}
		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on manage category tab" + e,
					mthName);
			e.printStackTrace();
			Assert.fail();
		}

	}

	public void clickAddNewCategory(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();
			commonmethods.WDWait(driver, managecategory.addnewcategory);

			commonmethods.JSButtonClick(driver, managecategory.addnewcategory);

			if (commonmethods.isElementPresent(driver, managecategory.addnewcategory)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User clicked on addnewcategory tab", mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on addnewcategory tab",
						mthName);
			}
		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on addnewcategory tab" + e,
					mthName);
			e.printStackTrace();
			Assert.fail();
		}

	}

	public void clickonCancel(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();

			commonmethods.click(driver, managecategory.cancel);
			Thread.sleep(3000);
			commonmethods.click(driver, managecategory.no);
			Thread.sleep(3000);
			commonmethods.click(driver, managecategory.cancel);
			Thread.sleep(3000);
			commonmethods.click(driver, managecategory.yes);
			Thread.sleep(3000);
			commonmethods.WDWait(driver, managecategory.addnewcategory);
			Thread.sleep(3000);
			commonmethods.JSButtonClick(driver, managecategory.addnewcategory);

			

			if (commonmethods.isElementPresent(driver, managecategory.cancel)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User clicked on cancel button", mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on cancel button", mthName);
			}
		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on cancel button" + e, mthName);
			e.printStackTrace();
			Assert.fail();
		}

	}

	public void enterCategoryName(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();

			commonmethods.setText(driver, managecategory.categoryname,
					exceldata.readCell("ManageCategory", "CategoryName"));

			String expectedresult = commonmethods.getText(driver, managecategory.categoryname);

			String actualresult = exceldata.readCell("ManageCategory", "CategoryName");

			if (expectedresult.equals(actualresult)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS",
						"Expected and Actual results match: " + actualresult, mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL",
						"Expected [" + expectedresult + "] but found [" + actualresult + "]", mthName);
			}

		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User not entered the CategoryName" + e, mthName);
			e.printStackTrace();
			Assert.fail();
		}
	}

	/*
	 * public void enterPriority(WebDriver driver) throws IOException,
	 * ParseException { try { mthName = new Object() {
	 * }.getClass().getEnclosingMethod().getName();
	 * 
	 * commonmethods.setText(driver, managecategory.priority,
	 * exceldata.readCell("ManageCategory", "Priority"));
	 * 
	 * String expectedresult = commonmethods.getText(driver,
	 * managecategory.priority);
	 * 
	 * String actualresult = exceldata.readCell("ManageCategory", "Priority");
	 * 
	 * if (expectedresult.equals(actualresult)) {
	 * ExtentReportBuilder.ReportTestStep("PASSED", "PASS",
	 * "Expected and Actual results match: " + actualresult, mthName); } else {
	 * ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "Expected [" +
	 * expectedresult + "] but found [" + actualresult + "]", mthName); }
	 * 
	 * } catch (Exception e) { ExtentReportBuilder.ReportTestStep("FAILED", "FAIL",
	 * "User not entered the priority" + e, mthName); e.printStackTrace();
	 * Assert.fail(); } }
	 */
	// User click on create category button

	public void clickOnCreateCategoryButton(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();

			commonmethods.click(driver, managecategory.createcategory);

			if (commonmethods.isElementPresent(driver, managecategory.createcategory)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User clicked on create category button", mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on create category button",
						mthName);
			}
		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User not click on create category button" + e,
					mthName);
			e.printStackTrace();
			Assert.fail();
		}
	}

	public void categoryCreatedSuccessfully(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();

			commonmethods.click(driver, managecategory.categorycreated);
			
			
			if (commonmethods.isElementPresent(driver, managecategory.categorycreated)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User Category created successfully", mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not created category", mthName);
			}
		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User not User is not created category" + e, mthName);
			e.printStackTrace();
			Assert.fail();
		}
	}

	public void searchCategory(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();

			commonmethods.setText(driver, managecategory.searchcategory,
					exceldata.readCell("ManageCategory", "CategoryName"));

			if (commonmethods.isElementPresent(driver, managecategory.searchcategory)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User search created category", mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not search created category", mthName);
			}
		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not search created category" + e, mthName);
			e.printStackTrace();
			Assert.fail();
		}
	}

	public void categoryresult(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();

			commonmethods.checkElementVisibility(driver, managecategory.categoryresult);

			String expectedresult = commonmethods.getText(driver, managecategory.categoryresult);

			String actualresult = exceldata.readCell("ManageCategory", "CategoryName");

			if (expectedresult.equals(actualresult)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS",
						"Expected and Actual results match: " + actualresult, mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL",
						"Expected [" + expectedresult + "] but found [" + actualresult + "]", mthName);
			}

		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not matched result for created category" + e,
					mthName);
			e.printStackTrace();
			Assert.fail();
		}
	}

	public void clickOnEditCategoryButton(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();

			commonmethods.click(driver, managecategory.editcategorybutton);

			if (commonmethods.isElementPresent(driver, managecategory.editcategorybutton)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User clicked on edit category button", mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on edit category button",
						mthName);
			}
		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on edit category button" + e,
					mthName);
			e.printStackTrace();
			Assert.fail();
		}
	}

	public void clickOnUpdateCategoryButton(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();

			commonmethods.setText(driver, managecategory.categoryname,
					exceldata.readCell("ManageCategory", "UpdateCategory"));
			commonmethods.waitUntillVisibilityOfElement(driver, managecategory.categoryname, due);
			commonmethods.click(driver, managecategory.updatecategory);
			commonmethods.JSButtonClick(driver, managecategory.searcheclose);
			
			
			
			if (commonmethods.isElementPresent(driver, managecategory.updatecategory)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User clicked on update category button", mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on update category button",
						mthName);
			}
		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on update category button" + e,
					mthName);
			e.printStackTrace();
			Assert.fail();
		}
	}

	public void clickOnDeleteCategoryButton(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();
		
			// commonmethods.waitUntillElementVisible(driver,
			// managecategory.deletecategorybutton, due);
			commonmethods.click(driver, managecategory.deletecategorybutton);
			// commonmethods.waitUntillElementVisible(driver, managecategory.buttonnocancel,
			// due);
			commonmethods.click(driver, managecategory.buttonnocancel);

			if (commonmethods.isElementPresent(driver, managecategory.deletecategorybutton)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User clicked on delete category button", mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on delete category button",
						mthName);
			}
		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on delete category button" + e,
					mthName);
			e.printStackTrace();
			Assert.fail();
		}
	}

	public void clickOnYesIamSureButton(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();

			commonmethods.waitUntillElementVisible(driver, managecategory.deletecategorybutton, due);
			commonmethods.JSButtonClick(driver, managecategory.deletecategorybutton);
			// commonmethods.waitUntillElementVisible(driver,
			// managecategory.buttonyesIamsure, due);
			commonmethods.JSButtonClick(driver, managecategory.buttonyesIamsure);

			if (commonmethods.isElementPresent(driver, managecategory.deletecategorybutton)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User clicked on delete category button", mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on delete category button",
						mthName);
			}
		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on delete category button" + e,
					mthName);
			e.printStackTrace();
			Assert.fail();
		}
	}

	public void categoryDeleted(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();

			// commonmethods.waitUntillElementVisible(driver,
			// managecategory.categorydeleted, due);
			commonmethods.JSButtonClick(driver, managecategory.categorydeleted);
			//commonmethods.JSButtonClick(driver, managecategory.searcheclose);

			if (commonmethods.isElementPresent(driver, managecategory.categorydeleted)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "Category deleted successfully", mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "Category not deleted successfully", mthName);
			}
		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "Category not deleted successfully" + e, mthName);
			e.printStackTrace();
			Assert.fail();
		}
	}

	/*
	 * public void enterPriority(WebDriver driver) throws IOException,
	 * ParseException { try { mthName = new Object()
	 * {}.getClass().getEnclosingMethod().getName();
	 * 
	 * // Get the actual WebElement first WebElement priorityField =
	 * driver.findElement(managecategory.priority);
	 * 
	 * // Enter the value from Excel String excelValue =
	 * exceldata.readCell("ManageCategory","Priority");
	 * commonmethods.setText(driver, managecategory.priority, excelValue);
	 * 
	 * // Click on create category button commonmethods.click(driver,
	 * managecategory.createcategory);
	 * 
	 * // Use JS executor to get validation message JavascriptExecutor js =
	 * (JavascriptExecutor) driver; String message = (String)
	 * js.executeScript("return arguments[0].validationMessage;", priorityField);
	 * System.out.println("Validation popup says: " + message);
	 * 
	 * // Get text/value from field String expectedresult =
	 * priorityField.getAttribute("value"); // use value, not getText()
	 * 
	 * String actualresult = excelValue;
	 * 
	 * if (expectedresult.equals(actualresult)) {
	 * ExtentReportBuilder.ReportTestStep("PASSED", "PASS",
	 * "Expected and Actual results match: " + actualresult, mthName); } else {
	 * ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "Expected [" +
	 * expectedresult + "] but found [" + actualresult + "]", mthName); }
	 * 
	 * } catch (Exception e) { ExtentReportBuilder.ReportTestStep("FAILED", "FAIL",
	 * "User not entered the priority" + e, mthName); e.printStackTrace();
	 * Assert.fail(); } }
	 */

}

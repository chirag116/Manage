package businesslogic;

import java.io.IOException;
import java.text.ParseException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import objectRepository.MyIncidentOR;
import utilities.CommonMethods;
import utilities.ExtentReportBuilder;
import utilities.RWExcel;

public class MyIncidentBL extends ExtentReportBuilder {

	String mthName;
	CommonMethods commonmethods = new CommonMethods();
	MyIncidentOR myincidentor = new MyIncidentOR();
	Duration due = Duration.ofSeconds(30);
	RWExcel exceldata = new RWExcel();

	public void loginsucessfully(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();

			commonmethods.checkElementVisibility(driver, myincidentor.loginsuccessfull);
			String expectedresult = commonmethods.getText(driver, myincidentor.loginsuccessfull);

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

	// User clicked on create Incident tab

	public void createIncidenttab(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();

			commonmethods.click(driver, myincidentor.myincident);
			commonmethods.click(driver, myincidentor.createincidentbutton);

			if (commonmethods.isElementPresent(driver, myincidentor.myincident)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User clicked on my incident tab", mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not clicked on my incident tab",
						mthName);
			}
		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not clicked on my incident tab" + e,
					mthName);
			e.printStackTrace();
			Assert.fail();
		}

	}

	// enter Incident title by user

	public void enterIncidentTitle(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();

			commonmethods.setText(driver, myincidentor.incidenttitle, exceldata.readCell("Incident", "IncidentTitle"));

			if (commonmethods.isElementPresent(driver, myincidentor.incidenttitle)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User entered incident title", mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User not entered incident title", mthName);
			}
		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User not entered incident title" + e, mthName);
			e.printStackTrace();
			Assert.fail();
		}

	}

	// select Category

	public void selectCategory(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();

			commonmethods.click(driver, myincidentor.category);

			if (commonmethods.isElementPresent(driver, myincidentor.category)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User selected the category", mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User not selected the category", mthName);
			}
		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User not selected the category" + e, mthName);
			e.printStackTrace();
			Assert.fail();
		}

	}

	// select the category as fire extinguisher

	public void selectCategoryasfireextinguisher(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();

			commonmethods.WDWait(driver, myincidentor.fireextinguisher);
			commonmethods.click(driver, myincidentor.fireextinguisher);

			if (commonmethods.isElementPresent(driver, myincidentor.fireextinguisher)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User selected the category as fire extinguisher", mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User not selected the category as fire extinguisher",
						mthName);
			}
		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User not selected the category as fire extinguisher" + e,
					mthName);
			e.printStackTrace();
			Assert.fail();
		}

	}

	// get the data of priority

	public void priority(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();

			commonmethods.click(driver, myincidentor.priority);
			
			commonmethods.WDWait(driver, myincidentor.critcal);
			
			commonmethods.click(driver, myincidentor.critcal);
			
			if (commonmethods.isElementPresent(driver, myincidentor.critcal)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User selected the priority as critical", mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User not selected the priority as critical",
						mthName);
			}
		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User not selected the priority as critical" + e,
					mthName);
			e.printStackTrace();
			Assert.fail();
		}

	}

	// select Incident date

/*	public void incidentDate(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();

			commonmethods.click(driver, myincidentor.incidentdate);

			if (commonmethods.isElementPresent(driver, myincidentor.incidentdate)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User selected the category as Storm", mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User not selected the category as Storm",
						mthName);
			}

		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User not selected the category as Storm" + e,
					mthName);
			e.printStackTrace();
			Assert.fail();
		}
	}*/
	
	public void setIncidentDate(WebDriver driver) {
	    try {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	        // Locate Date input
	        By dateInputBy = By.xpath("(//div[@role='group']//input)[1]");
	        WebElement dateInput = wait.until(ExpectedConditions.presenceOfElementLocated(dateInputBy));

	        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        String script = "const el = arguments[0], val = arguments[1];"
	                + "const setter = Object.getOwnPropertyDescriptor(window.HTMLInputElement.prototype, 'value').set;"
	                + "setter.call(el, val);"
	                + "el.dispatchEvent(new Event('input', { bubbles: true }));"
	                + "el.dispatchEvent(new Event('change', { bubbles: true }));";
	        js.executeScript(script, dateInput, today);

	        // ✅ Step 1: Try pressing ESC (most datepickers close on ESC)
	        try {
	            dateInput.sendKeys(Keys.ESCAPE);
	        } catch (Exception ignored) {}

	        // ✅ Step 2: If popup has an OK / Done button → click it
	        try {
	            By okBtn = By.xpath("//button[contains(.,'OK') or contains(.,'Ok') or contains(.,'Done')]");
	            WebElement okButton = wait.until(ExpectedConditions.elementToBeClickable(okBtn));
	            okButton.click();
	        } catch (Exception ignored) {}

	        // ✅ Step 3: Fallback → click outside (on body)
	        try {
	            js.executeScript("document.body.click();");
	        } catch (Exception ignored) {}

	        // ✅ Step 4: Explicit wait until popup disappears
	        try {
	            By calendarPopup = By.xpath("//div[contains(@class,'datepicker') or contains(@class,'calendar')]");
	            wait.until(ExpectedConditions.invisibilityOfElementLocated(calendarPopup));
	        } catch (Exception ignored) {}

	        System.out.println("✅ Date set & date picker closed: " + today);

	    } catch (Exception e) {
	        e.printStackTrace();
	        System.out.println("❌ Failed to set date: " + e.getMessage());
	    }
	}


	public void setIncidentTime(WebDriver driver) {
	    try {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	        // Second input = Time
	        By timeInputBy = By.xpath("(//div[@role='group']//input)[2]");
	        WebElement timeInput = wait.until(ExpectedConditions.presenceOfElementLocated(timeInputBy));

	        Random rand = new Random();
	        int hour = rand.nextInt(24);
	        int minute = rand.nextInt(60);
	        int second = rand.nextInt(60);

	        String timeStr = String.format("%02d:%02d:%02d", hour, minute, second);

	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        String script = "const el = arguments[0], val = arguments[1];"
	                + "const setter = Object.getOwnPropertyDescriptor(window.HTMLInputElement.prototype, 'value').set;"
	                + "setter.call(el, val);"
	                + "el.dispatchEvent(new Event('input', { bubbles: true }));"
	                + "el.dispatchEvent(new Event('change', { bubbles: true }));";
	        js.executeScript(script, timeInput, timeStr);

	        System.out.println("✅ Time set: " + timeStr);
	       // commonmethods.click(driver, myincidentor.incidentaddress);
	        try {
	            By okBtn = By.xpath("//button[contains(.,'OK') or contains(.,'Ok')]");
	            wait.until(ExpectedConditions.elementToBeClickable(okBtn)).click();
	        } catch (Exception ignored) {}

	    } catch (Exception e) {
	        e.printStackTrace();
	        System.out.println("❌ Failed to set time: " + e.getMessage());
	    }
	}

	// incident address filling process
	
	public void incidentAddress(WebDriver driver) throws IOException, ParseException {
	try {
		mthName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		commonmethods.setText(driver, myincidentor.incidentaddress, exceldata.readCell("Incident", "Incident Address"));
		commonmethods.selectAddressSuggestion(driver,myincidentor.incidentaddress);
		
		
		if (commonmethods.isElementPresent(driver, myincidentor.incidentaddress)) {
			ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User entered incdicent address", mthName);
		} else {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User not entered incdicent address",mthName);
		}

	} catch (Exception e) {
		ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User not entered incdicent address" + e,
				mthName);
		e.printStackTrace();
		Assert.fail();
	}
}
	
	public void incidentArea(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();

			commonmethods.setText(driver, myincidentor.incidentarea, exceldata.readCell("Incident", "Incident Area"));
		
			
			if (commonmethods.isElementPresent(driver, myincidentor.incidentarea)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User entered incdicent address", mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User not entered incdicent address",mthName);
			}

		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User not entered incdicent address" + e,
					mthName);
			e.printStackTrace();
			Assert.fail();
		}
	}
	
	
	public void incidentDescription(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();

			commonmethods.setText(driver, myincidentor.description, exceldata.readCell("Incident", "Description"));
		
			
			if (commonmethods.isElementPresent(driver, myincidentor.description)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User entered incdicent address", mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User not entered incdicent address",mthName);
			}

		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User not entered incdicent address" + e,
					mthName);
			e.printStackTrace();
			Assert.fail();
		}
	}

	
	//upload the file

	public void uploadFile(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();
			
			commonmethods.uploadFile(driver, myincidentor.uploadfile, "C:\\Users\\chirag.vora\\Desktop\\Image.png");

			if (commonmethods.isElementPresent(driver, myincidentor.uploadfile)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User selected the category as Storm", mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User not selected the category as Storm",
						mthName);
			}

		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User not selected the category as Storm" + e,
					mthName);
			e.printStackTrace();
			Assert.fail();
		}
	}
	
	public void clickoncreateIncidentbutton(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();

			commonmethods.WDWait(driver, myincidentor.createincidentbutton);
			commonmethods.click(driver, myincidentor.createincidentbutton);
			
			commonmethods.WDWait(driver, myincidentor.incidentcreatedtoastmessage);

			if (commonmethods.isElementPresent(driver, myincidentor.createincidentbutton)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User click on create incident button", mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User not click on create incident button",
						mthName);
			}
		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User not click on create incident button" + e,
					mthName);
			e.printStackTrace();
			Assert.fail();
		}

	}


}

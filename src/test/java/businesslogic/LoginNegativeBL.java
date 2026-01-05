package businesslogic;

import java.io.IOException;
import java.text.ParseException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import objectRepository.LoginNegativeOR;
import objectRepository.LoginPageOR;
import utilities.CommonMethods;
import utilities.ExtentReportBuilder;
import utilities.RWExcel;

public class LoginNegativeBL extends ExtentReportBuilder {

	String mthName;
	CommonMethods commonmethods = new CommonMethods();
	LoginPageOR loginpageor = new LoginPageOR();
	LoginNegativeOR loginnegativeor = new LoginNegativeOR();
	Duration due = Duration.ofSeconds(30);
	RWExcel exceldata = new RWExcel();


	// Verify the error message for missing email

	public void withoutEmail(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();

			commonmethods.setText(driver, loginpageor.email, exceldata.readCell("loginpage", "usernameempty"));

			String expectedresult = commonmethods.getText(driver, loginnegativeor.emailreqiuired);

			String actualresult = exceldata.readCell("loginpage", "emailrequired");
			driver.navigate().refresh();
			if (expectedresult.equals(actualresult)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS",
						"Expected and Actual results match: " + actualresult, mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL",
						"Expected [" + expectedresult + "] but found [" + actualresult + "]", mthName);
			}

		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User not entered the email" + e, mthName);
			e.printStackTrace();
			Assert.fail();
		}

	}

	// Verify the error message for missing email password

	public void withoutPassword(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();

			commonmethods.setText(driver, loginpageor.password, exceldata.readCell("loginpage", "passwordempty"));

			String expectedresult = commonmethods.getText(driver, loginnegativeor.passwordrequired);

			String actualresult = exceldata.readCell("loginpage", "passwordrequired");
			driver.navigate().refresh();
			if (expectedresult.equals(actualresult)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS",
						"Expected and Actual results match: " + actualresult, mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL",
						"Expected [" + expectedresult + "] but found [" + actualresult + "]", mthName);
			}

		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User not entered the email" + e, mthName);
			e.printStackTrace();
			Assert.fail();
		}

	}

	// Veify the login feature without email and password

	public void withoutEmailandPassword(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();

			commonmethods.setText(driver, loginpageor.email, exceldata.readCell("loginpage", "usernameempty"));

			commonmethods.setText(driver, loginpageor.password, exceldata.readCell("loginpage", "passwordempty"));
			
			String expectedresultemail = commonmethods.getText(driver, loginnegativeor.emailreqiuired);

			String actualresultemail = exceldata.readCell("loginpage", "emailrequired");

			

			String expectedresultpassword = commonmethods.getText(driver, loginnegativeor.passwordrequired);

			String actualresultpassword = exceldata.readCell("loginpage", "passwordrequired");
			driver.navigate().refresh();
			if (expectedresultemail.equals(actualresultemail)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS",
						"Expected and Actual results match: " + actualresultemail, mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL",
						"Expected [" + expectedresultemail + "] but found [" + actualresultemail + "]", mthName);
			}
			
			if (expectedresultpassword.equals(actualresultpassword)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS",
						"Expected and Actual results match: " + actualresultpassword, mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL",
						"Expected [" + expectedresultpassword + "] but found [" + actualresultpassword + "]", mthName);
			}

		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User not entered email and password" + e, mthName);
			e.printStackTrace();
			Assert.fail();
		}

	}

	
	//Verify the  login Feature with invalid  credentials
	
	public void invalidcredential(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();

			commonmethods.setText(driver, loginpageor.email, exceldata.readCell("loginpage", "Invalidemail"));

			commonmethods.setText(driver, loginpageor.password, exceldata.readCell("loginpage", "Invalidpassword"));
			
			commonmethods.click(driver, loginnegativeor.loginbutton);
			
			String expectedresult = commonmethods.getText(driver, loginnegativeor.usernotfound);

			String actualresult = exceldata.readCell("loginpage", "usernotfound");
			
			if (expectedresult.equals(actualresult)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS",
						"Expected and Actual results match: " + actualresult, mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL",
						"Expected [" + expectedresult + "] but found [" + actualresult + "]", mthName);
			}

		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User not entered invalid credentials" + e, mthName);
			e.printStackTrace();
			Assert.fail();
		}

	}
	
	
	
}

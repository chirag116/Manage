package businesslogic;

import java.io.IOException;
import java.text.ParseException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import objectRepository.ManageTeamsOR;
import utilities.CommonMethods;
import utilities.ExtentReportBuilder;
import utilities.RWExcel;

public class ManageTeamsBL extends ExtentReportBuilder {
	
	String mthName;
	CommonMethods commonmethods = new CommonMethods();
	ManageTeamsOR manageteams = new ManageTeamsOR();
	Duration due = Duration.ofSeconds(30);
	RWExcel exceldata = new RWExcel();
	
	// click on manage teams tab
	
	public void clickonmanageteams(WebDriver driver) throws IOException, ParseException {
		try {
			mthName = new Object() {
			}.getClass().getEnclosingMethod().getName();

			commonmethods.JSButtonClick(driver, manageteams.manageteams);

			if (commonmethods.isElementPresent(driver, manageteams.manageteams)) {
				ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User clicked on manage teams tab",
						mthName);
			} else {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on manage teams tab",
						mthName);
			}
		} catch (Exception e) {
			ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on manage teams tab" + e,
					mthName);
			e.printStackTrace();
			Assert.fail();
		}

	}
		
		public void clickonaddnewteam(WebDriver driver) throws IOException, ParseException {
			try {
				mthName = new Object() {
				}.getClass().getEnclosingMethod().getName();

				commonmethods.click(driver, manageteams.addnewteam);

				if (commonmethods.isElementPresent(driver, manageteams.addnewteam)) {
					ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User clicked on add new team tab",
							mthName);
				} else {
					ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on add new teams tab",
							mthName);
				}
			} catch (Exception e) {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on add new teams tab" + e,
						mthName);
				e.printStackTrace();
				Assert.fail();
			}
	}
		

		public void clickonCancelButton(WebDriver driver) throws IOException, ParseException {
			try {
				mthName = new Object() {
				}.getClass().getEnclosingMethod().getName();

				commonmethods.click(driver, manageteams.cancel);

				if (commonmethods.isElementPresent(driver, manageteams.cancel)) {
					ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User clicked on cancel button",
							mthName);
				} else {
					ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on cancel button",
							mthName);
				}
			} catch (Exception e) {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on cancel button" + e,
						mthName);
				e.printStackTrace();
				Assert.fail();
			}
	}
		
		
		public void clickonNoButton(WebDriver driver) throws IOException, ParseException {
			try {
				mthName = new Object() {
				}.getClass().getEnclosingMethod().getName();

				commonmethods.click(driver, manageteams.nobutton);
				commonmethods.click(driver, manageteams.cancel);
				
				if (commonmethods.isElementPresent(driver, manageteams.nobutton)) {
					ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User clicked on No button",
							mthName);
				} else {
					ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on No button",
							mthName);
				}
			} catch (Exception e) {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on No button" + e,
						mthName);
				e.printStackTrace();
				Assert.fail();
			}
	}
		
		public void clickonYesButton(WebDriver driver) throws IOException, ParseException {
			try {
				mthName = new Object() {
				}.getClass().getEnclosingMethod().getName();
				
				commonmethods.waitUntillElementClickable(driver, manageteams.yesbutton,due);
				commonmethods.click(driver, manageteams.yesbutton);
				commonmethods.click(driver, manageteams.addnewteam);
				
				if (commonmethods.isElementPresent(driver, manageteams.yesbutton)) {
					ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User clicked on Yes button",
							mthName);
				} else {
					ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on Yes button",
							mthName);
				}
			} catch (Exception e) {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on Yes button" + e,
						mthName);
				e.printStackTrace();
				Assert.fail();
			}
	}
		
		
		public void enterTeamName(WebDriver driver) throws IOException, ParseException {
			try {
				mthName = new Object() {
				}.getClass().getEnclosingMethod().getName();

				commonmethods.setText(driver, manageteams.teamname,exceldata.readCell("ManageTeams", "TeamName"));
				commonmethods.click(driver, manageteams.createteam);
				
				if (commonmethods.isElementPresent(driver, manageteams.teamname)) {
					ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User enter team name",
							mthName);
				} else {
					ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not enter team name",
							mthName);
				}
			} catch (Exception e) {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not enter team name" + e,
						mthName);
				e.printStackTrace();
				Assert.fail();
			}
	}
		
	
		public void searchTeamName(WebDriver driver) throws IOException, ParseException {
			try {
				mthName = new Object() {
				}.getClass().getEnclosingMethod().getName();

				commonmethods.setText(driver, manageteams.searchresult,exceldata.readCell("ManageTeams", "TeamName"));
				
				
				if (commonmethods.isElementPresent(driver, manageteams.searchresult)) {
					ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User search team name",
							mthName);
				} else {
					ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not search team name",
							mthName);
				}
			} catch (Exception e) {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not search team name" + e,
						mthName);
				e.printStackTrace();
				Assert.fail();
			}
	}
		
		
		public void teamResult(WebDriver driver) throws IOException, ParseException {
			try {
				mthName = new Object() {
				}.getClass().getEnclosingMethod().getName();

				commonmethods.checkElementVisibility(driver, manageteams.teamresult);

				String expectedresult = commonmethods.getText(driver, manageteams.teamresult);

				String actualresult = exceldata.readCell("ManageTeams", "TeamName");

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
		
		
		public void editTeamName(WebDriver driver) throws IOException, ParseException {
			try {
				mthName = new Object() {
				}.getClass().getEnclosingMethod().getName();

				commonmethods.click(driver, manageteams.edit);
				
				if (commonmethods.isElementPresent(driver, manageteams.edit)) {
					ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User click on edit team name",
							mthName);
				} else {
					ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on edit team name",
							mthName);
				}
			} catch (Exception e) {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on edit team name" + e,
						mthName);
				e.printStackTrace();
				Assert.fail();
			}
	}

		
		public void clickOnNoUnderCancel(WebDriver driver) throws IOException, ParseException {
			try {
				mthName = new Object() {
				}.getClass().getEnclosingMethod().getName();

				commonmethods.click(driver, manageteams.nocancel);
				
				if (commonmethods.isElementPresent(driver, manageteams.nocancel)) {
					ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User click on no cancel button",
							mthName);
				} else {
					ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on no under cancel",
							mthName);
				}
			} catch (Exception e) {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not no under cancel" + e,
						mthName);
				e.printStackTrace();
				Assert.fail();
			}
	}

		
		public void clickOnYesUnderCancel(WebDriver driver) throws IOException, ParseException {
			try {
				mthName = new Object() {
				}.getClass().getEnclosingMethod().getName();

				commonmethods.click(driver, manageteams.edit);
				Thread.sleep(3000);
				commonmethods.click(driver, manageteams.yescancel);
				
				if (commonmethods.isElementPresent(driver, manageteams.yescancel)) {
					ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User click on no cancel button",
							mthName);
				} else {
					ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on no under cancel",
							mthName);
				}
			} catch (Exception e) {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not no under cancel" + e,
						mthName);
				e.printStackTrace();
				Assert.fail();
			}
	}

		
		public void clickOnUpdateTeam(WebDriver driver) throws IOException, ParseException {
			try {
				mthName = new Object() {
				}.getClass().getEnclosingMethod().getName();

				commonmethods.click(driver, manageteams.edit);
				commonmethods.setText(driver, manageteams.teamname,exceldata.readCell("ManageTeams", "editTeamName"));
				
				commonmethods.click(driver, manageteams.updateteambutton);
				
				if (commonmethods.isElementPresent(driver, manageteams.updateteambutton)) {
					ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User click on update team button",
							mthName);
				} else {
					ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on update team button",
							mthName);
				}
			} catch (Exception e) {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on update team button" + e,
						mthName);
				e.printStackTrace();
				Assert.fail();
			}
	}
	
		
		public void toastMessageVerification(WebDriver driver) throws IOException, ParseException {
			try {
				mthName = new Object() {
				}.getClass().getEnclosingMethod().getName();

				commonmethods.checkElementVisibility(driver, manageteams.toastmessage);

				String expectedresult = commonmethods.getText(driver, manageteams.toastmessage);

				String actualresult = exceldata.readCell("ManageTeams", "ToastMessage");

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

		
		public void clickOnDeleteTeamButton(WebDriver driver) throws IOException, ParseException {
			try {
				mthName = new Object() {
				}.getClass().getEnclosingMethod().getName();
			
				
				commonmethods.click(driver, manageteams.deleteteam);
				commonmethods.click(driver, manageteams.buttonnocancel);

				if (commonmethods.isElementPresent(driver, manageteams.deleteteam)) {
					ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User clicked on delete team button", mthName);
				} else {
					ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on delete team button",
							mthName);
				}
			} catch (Exception e) {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on delete team button" + e,
						mthName);
				e.printStackTrace();
				Assert.fail();
			}
		}	
		
		
		public void clickOnYesIamSureButton(WebDriver driver) throws IOException, ParseException {
			try {
				mthName = new Object() {
				}.getClass().getEnclosingMethod().getName();

				commonmethods.waitUntillElementVisible(driver, manageteams.deleteteam, due);
				commonmethods.JSButtonClick(driver, manageteams.deleteteam);
				Thread.sleep(3000);
				commonmethods.JSButtonClick(driver, manageteams.buttonyesIamsure);

				if (commonmethods.isElementPresent(driver, manageteams.deleteteam)) {
					ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "User clicked on delete team button", mthName);
				} else {
					ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on delete team button",
							mthName);
				}
			} catch (Exception e) {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "User is not click on delete team button" + e,
						mthName);
				e.printStackTrace();
				Assert.fail();
			}
		}

		
		public void teamDeleted(WebDriver driver) throws IOException, ParseException {
			try {
				mthName = new Object() {
				}.getClass().getEnclosingMethod().getName();

				
				commonmethods.JSButtonClick(driver, manageteams.teamdeleted);
				Thread.sleep(3000);
				commonmethods.JSButtonClick(driver, manageteams.searcheclose);

				if (commonmethods.isElementPresent(driver, manageteams.teamdeleted)) {
					ExtentReportBuilder.ReportTestStep("PASSED", "PASS", "Team deleted successfully", mthName);
				} else {
					ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "Team not deleted successfully", mthName);
				}
			} catch (Exception e) {
				ExtentReportBuilder.ReportTestStep("FAILED", "FAIL", "Team not deleted successfully" + e, mthName);
				e.printStackTrace();
				Assert.fail();
			}
		}

}

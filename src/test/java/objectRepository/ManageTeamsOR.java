package objectRepository;

import org.openqa.selenium.By;

public class ManageTeamsOR {

	
	public By manageteams =By.xpath("//span[normalize-space(text())='Manage Teams']");
	public By addnewteam = By.xpath("//i[@class='om-add']");
	public By cancel = By.xpath("//button[normalize-space(text())='Cancel']");
	public By nobutton = By.xpath("//button[normalize-space(text())='No']");
	public By yesbutton=By.xpath("//button[normalize-space(text())='Yes']"); 
	public By teamname = By.xpath("//input[@name='name']");
	public By createteam = By.xpath("//button[normalize-space(text())='Create Team']");
	public By searchresult = By.xpath("//input[@placeholder='Search']");
	public By teamresult = By.xpath("//table//tbody/tr[1]/td[contains(@class,'col-name')]//span");
	public By edit = By.xpath("//i[@class='om-edit-1']");
	public By updatecancelbutton =By.xpath("//button[normalize-space(text())='Cancel']");
	public By nocancel =By.xpath("//button[normalize-space(text())='No']");
	public By yescancel = By.xpath("//button[normalize-space(text())='Yes']");
	public By updateteambutton = By.xpath("//button[@type='submit' and normalize-space()='Update Team']");
	public By toastmessage = By.xpath("//div[normalize-space(text())='Team updated successfully']");
	public By deleteteam = By.xpath("//table//tbody/tr[1]//button[.//i[contains(@class,'om-trash')]]");
	public By buttonnocancel = By.xpath("//button[normalize-space(text())='No, cancel']");
	public By buttonyesIamsure = By.xpath("//button[normalize-space(text())=\"Yes, I'm Sure\"]");
	public By teamdeleted = By.xpath("//*[normalize-space(text())='Team deleted successfully']");
	public By searcheclose = By.xpath("//div[contains(@class,'MuiOutlinedInput-root')]//i[contains(@class,'om-close')]");
	
	
}

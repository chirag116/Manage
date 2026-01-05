package objectRepository;

import org.openqa.selenium.By;

public class ManageCategoryOR {

	public By loginsuccessfull = By.xpath("//div[text()='Login successful']");
	public By systemconfigration = By.xpath("//span[normalize-space()='System Config']");
	public By managecategory = By.xpath("//span[normalize-space(text())='Manage Category']");
	public By addnewcategory = By.xpath("//i[@class='om-add']");
	public By categoryname = By.xpath("//input[@name='name']");
	// public By priority = By.xpath("//input[@placeholder='Enter priority']");
	public By cancel = By.xpath("//button[normalize-space(text())='Cancel']");
	public By cancelconfirmation = By.xpath("//h2[normalize-space(text())='Cancel Confirmation']");
	public By no = By.xpath("//button[normalize-space(text())='No']");
	public By yes = By.xpath("//button[normalize-space(text())='Yes']");

	public By createcategory = By.xpath("//button[normalize-space(text())='Create Category']");
	public By categorycreated = By.xpath("//div[normalize-space(text())='Category created successfully']");
	public By searchcategory = By.xpath("//input[@placeholder='Search category']");
	public By categoryresult = By.xpath("//table//tbody/tr[1]/td[contains(@class,'col-name')]//span");
	public By editcategorybutton = By.xpath("//table//tbody/tr[1]//button[.//i[contains(@class,'om-edit')]]");
	public By updatecategory = By.xpath("//button[normalize-space(text())='Update Category']");
	public By deletecategorybutton = By.xpath("//table//tbody/tr[1]//button[.//i[contains(@class,'om-trash')]]");
	public By buttonnocancel = By.xpath("//button[normalize-space(text())='No, cancel']");
	public By buttonyesIamsure = By.xpath("//button[contains(text(),'Yes')]");
	public By categorydeleted = By.xpath("//*[normalize-space(text())='Category deleted successfully']");
	public By searcheclose = By.xpath("//div[contains(@class,'MuiOutlinedInput-root')]//i[contains(@class,'om-close')]");

}

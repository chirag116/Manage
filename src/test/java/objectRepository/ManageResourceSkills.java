package objectRepository;

import org.openqa.selenium.By;

public class ManageResourceSkills {

	
	public By manageresourceskills =By.xpath("//span[normalize-space(text())='Manage Resource Skills']");
	public By addnewskill = By.xpath("//button[normalize-space(text())='Add New Skill']");
	public By cancel = By.xpath("//button[normalize-space(text())='Cancel']");
	public By nobutton = By.xpath("//button[normalize-space(text())='No']");
	public By yesbutton=By.xpath("//button[normalize-space(text())='Yes']"); 
	public By skillname = By.xpath("//input[@name='name']");
	public By createskill = By.xpath("//button[normalize-space(text())='Create Skill']");
	public By skillcreated = By.xpath("//div[normalize-space(text())='Skill created successfully']");
	
	
	
}

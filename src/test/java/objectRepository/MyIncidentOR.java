package objectRepository;

import org.openqa.selenium.By;

public class MyIncidentOR {
	
	
	public By loginsuccessfull =By.xpath("//div[normalize-space(text())='Login successful']");
	public By myincident = By.xpath("//span[normalize-space(text())='My Incident']");
	public By createincidentbutton = By.xpath("//button[normalize-space(text())='Create Incident']");
	public By incidenttitle = By.xpath("//input[@name='title']");
	public By category = By.xpath("//p[text()='Select Category']");
	public By fireextinguisher = By.xpath("//span[normalize-space(text())='Fire extinguisher']");
	public By water = By.xpath("//span[normalize-space(text())='Water']");
	public By fine = By.xpath("//div[text()='Fine']");
	public By priority = By.xpath("//p[normalize-space(text())='Select Priority']");
	public By critcal = By.xpath("//span[normalize-space(text())='critical']");
	public By incidentdate = By.xpath("//i[@class='om-calendar']");
	public By yeardropdown = By.xpath("//button[@aria-label='calendar view is open, switch to year view']");
	public By incidenttime = By.xpath("//i[@class='om-clock']");
	public By okay = By.xpath("//button[normalize-space(text())='OK']");
	public By incidentaddress = By.xpath("//input[@placeholder='Search for incident location...']");
	public By incidentarea = By.xpath("//input[@name='incidentArea']");
	public By description = By.xpath("//input[@name='description']");
	public By uploadfile = By.xpath("//*[text()='Upload File']");
	public By incidentcreatedtoastmessage = By.xpath("//div[normalize-space(text())='Incident created successfully']");
	
	
}

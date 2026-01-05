package objectRepository;

import org.openqa.selenium.By;

public class LoginNegativeOR {

	
	public By emailreqiuired= By.xpath("//p[normalize-space(text())='Email is required']");
	public By passwordrequired = By.xpath("//p[normalize-space(text())='Password is required']");
	public By usernotfound = By.xpath("//div[normalize-space(text())='User not found']");	
	public By loginbutton=By.xpath("//button[normalize-space(text())='Sign In']");
}

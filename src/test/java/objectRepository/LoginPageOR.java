package objectRepository;

import org.openqa.selenium.By;

public class LoginPageOR {

	
	public By email =  By.xpath("//input[@name='email']");
	public By password= By.xpath("//input[@name='password']");
	public By rememberme = By.xpath("//input[@data-indeterminate='false']/ancestor::span[contains(@class,'MuiCheckbox-root')]");
	public By signin = By.xpath("//button[@type='submit']");
	
}
 
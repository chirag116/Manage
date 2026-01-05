package objectRepository;

import org.openqa.selenium.By;

public class ManageCategoryNegativeOR {

	
	public By categorynamerequired = By.xpath("//p[normalize-space(text())='Category Name is required']");
	public By priorityrequired = By.xpath("//p[normalize-space(text())='Priority is required and must be greater than 0']");
	public By alphabetsallowed = By.xpath("//p[normalize-space(text())='Only alphabets allowed']");
	
	
	
	
	
}

package pages;
import org.openqa.selenium.*;
public class Elementpage {
	
	WebDriver driver;
	
	By inputBox=By.id("input_text");
	 
	public Elementpage(WebDriver driver)
	{
		this.driver=driver;
		
	}
	public WebElement getInputBox()
	{
		return driver.findElement(inputBox);
	}


	

}

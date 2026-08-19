package api_project.jenkins_project;
import java.time.Duration;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import pages.ElementPage2;
public class Page_Example {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.engineerdiaries.com/selenium");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	//	driver.findElement(By.id("input_text")).clear();
	//	driver.findElement(By.id("input_text")).sendKeys("hello");
		
		ElementPage2 page=new ElementPage2(driver);
		page.getInputBox().clear();
		page.getInputBox().sendKeys("hello");

	}

}

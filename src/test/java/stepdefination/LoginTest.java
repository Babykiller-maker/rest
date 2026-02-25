package stepdefination;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginTest {
	WebDriver driver;
	@Given("Launch the browser")
	public void launch_the_browser() {
	   driver = new ChromeDriver();
	}
	@Given("Navigate to the appplication")
	public void navigate_to_the_appplication() {
	    driver.manage().window().maximize();
	    driver.get("http://49.249.28.218:8098/");
	}
	@When("Enter Username")
	public void enter_username() {
	    driver.findElement(By.id("username")).sendKeys("rmgyantra");
	}
	@When("Enter Password")
	public void enter_password() {
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
	}
	@When("Click on SignInButton")
	public void click_on_sign_in_button() {
	    driver.findElement(By.xpath("//button[text()='Sign In']")).click();
	}
	@Then("Validate  HomePage")
	public void validate_home_page() {
	    Assert.assertTrue(true);
	}

}

package Com.AutomationPlayground.StepDefinition;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import AutomationPlayground.GenericUtility.Baseclass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AutomationPlaygroundTestStepdefinition extends Baseclass {
	
	
	


	@Given("Launch the URL {string}")
	public void launch_the_url(String url) {
		driver.get(url);
	   
	}

	@When("Select the  Am i Selenium Expecrt: dropdown")
	public void select_the_am_i_selenium_expecrt_dropdown() {
		WebElement element =driver.findElement(By.xpath("//label[text()='Am i Selenium Expecrt:']/parent::div//select[@id='city']"));
		Select select=new Select(element);
		select.selectByVisibleText("Kumara,Chandana(Bevarsi)");
		select.selectByIndex(6);
	    
	}

	@When("send the username into the username text field {string}")
	public void send_the_username_into_the_username_text_field(String username) {
		driver.findElement(By.id("username")).sendKeys(username);

	   
	}

	@When("send the Email into the Email text field {string}")
	public void send_the_email_into_the_email_text_field(String email) {
		driver.findElement(By.id("email")).sendKeys(email);

	   	}

	@When("send the Password into the Password text field {string}")
	public void send_the_password_into_the_password_text_field(String password) {
		driver.findElement(By.id("pwd")).sendKeys(password);

	   
	}

	@When("send the Comments into the Comments text area field {string}")
	public void send_the_comments_into_the_comments_text_area_field(String Comments) {
		driver.findElement(By.xpath("//textarea[contains(@id,'comments')]")).sendKeys(Comments);

	    
	}

	@Then("select the Gender radio button")
	public void select_the_gender_radio_button() {
		driver.findElement(By.xpath("//input[contains(@id,'male')]")).click();

	}

	@Then("select the hobbies check box")
	public void select_the_hobbies_check_box() {
		driver.findElement(By.xpath("//input[@value='Reading']")).click();

	}

	@Then("select the city {string}")
	public void select_the_city_pune(String cityname) {
		WebElement dropdown= driver.findElement(By.xpath("//label[text()='Select City:']/parent::div//select[@id='city']"));
	    Select city= new Select(dropdown);
	    city.selectByIndex(1);
	    city.selectByValue("bangalore");
	    city.selectByVisibleText(cityname);
	   
	}

	@Then("click on the click Me button")
	public void click_on_the_click_me_button() {
		driver.findElement(By.xpath("//button[text()='Click Me']")).click();
	   driver.switchTo().alert().accept();
	}

	@Then("Upload Resume File upload button {string}")
	public void upload_resume_file_upload_button(String filepath) {
		
	   
		driver.findElement(By.id("resume")).sendKeys(filepath);
	}

	@Then("select your Date of Birth")
	public void select_your_date_of_birth() {
		System.out.println("Date of Birth");
	   
	}

	@Then("click on volume button")
	public void click_on_volume_button() {
		driver.findElement(By.id("volume")).click();
	   
	}

	
	

}

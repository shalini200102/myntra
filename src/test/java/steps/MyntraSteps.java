package steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import utils.DriverManager;

public class MyntraSteps {

    WebDriver driver;

    @Given("user launches browser")
    public void user_launches_browser() {
        driver = DriverManager.getDriver();  // No error now
    }

    @Given("user opens Myntra website")
    public void open_myntra() {
        driver.get("https://www.myntra.com/");
    }

    @When("user clicks on Men section")
    public void click_men_section() {
        driver.findElement(By.xpath("//a[text()='Men']")).click();
    }

    @When("user searches for {string}")
    public void search_tshirt(String product) throws InterruptedException {
        driver.findElement(By.xpath("//input[@class='desktop-searchBar']")).sendKeys(product);
        driver.findElement(By.xpath("//input[@class='desktop-searchBar']")).sendKeys(Keys.ENTER);
        Thread.sleep(3000);
    }

    @Then("one T-Shirt Should  be displayed")
    public void validate_list() throws InterruptedException {
         driver.findElement(By.xpath("//*[@id=\"17158556\"]/a/div[1]/div/div/div/picture/img")).click();
        Thread.sleep(5000);
        DriverManager.quitDriver();
    }
}

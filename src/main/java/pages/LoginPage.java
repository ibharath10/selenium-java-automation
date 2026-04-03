package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    By username = By.name("q"); // using Google search as example
    By searchBtn = By.name("btnK");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void search(String text) {
        driver.findElement(username).sendKeys(text);
        driver.findElement(searchBtn).submit();
    }
}

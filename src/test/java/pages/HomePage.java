package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    By register = By.linkText("Register");
    By login = By.linkText("Log in");

    public void clickRegister() {
        driver.findElement(register).click();
    }

    public void clickLogin() {
        driver.findElement(login).click();
    }
}

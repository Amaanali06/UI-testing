package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;

    By uname = By.id("username");
    By pwd = By.id("password");
    By loginBtn = By.id("signIn");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String username, String password) {
        driver.findElement(uname).sendKeys(username);
        driver.findElement(pwd).sendKeys(password);
        driver.findElement(loginBtn).click();
    }
}

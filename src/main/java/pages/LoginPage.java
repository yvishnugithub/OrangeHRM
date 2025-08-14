package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitsUtil;

public class LoginPage {
    WebDriver driver;
    WaitsUtil waits;

    By usernameField = By.name("username");
    By passwordField = By.name("password");
    By loginButton = By.xpath("//button[@type='submit']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        waits = new WaitsUtil(driver);
    }

    public void login(String username, String password) {
        waits.waitForVisibility(usernameField).sendKeys(username);
        waits.waitForVisibility(passwordField).sendKeys(password);
        waits.waitForClickable(loginButton).click();
        System.out.println("✅ Login attempted with username: " + username);
    }
}

package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import utils.WaitsUtil;

public class DashboardPage {
    WebDriver driver;
    WaitsUtil waits;

    By pimMenu = By.xpath("//span[text()='PIM']");
    By profileDropdown = By.xpath("//p[@class='oxd-userdropdown-name']");
    By logoutButton = By.xpath("//a[text()='Logout']");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        waits = new WaitsUtil(driver);
    }

    public void navigateToPIM() {
        Actions actions = new Actions(driver);
        actions.moveToElement(waits.waitForVisibility(pimMenu)).click().perform();
        System.out.println("✅ Navigated to PIM module.");
    }

    public void logout() {
        waits.waitForClickable(profileDropdown).click();
        waits.waitForClickable(logoutButton).click();
        System.out.println("✅ Logged out successfully.");
    }
}

package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitsUtil;

public class PIMPage {
    WebDriver driver;
    WaitsUtil waits;

    By addEmployeeButton = By.xpath("//a[text()='Add Employee']");
    By firstNameField = By.name("firstName");
    By lastNameField = By.name("lastName");
    By saveButton = By.xpath("//button[@type='submit']");
    By employeeListMenu = By.xpath("//a[text()='Employee List']");

    public PIMPage(WebDriver driver) {
        this.driver = driver;
        waits = new WaitsUtil(driver);
    }

    public void addEmployee(String firstName, String lastName) {
        waits.waitForClickable(addEmployeeButton).click();
        waits.waitForVisibility(firstNameField).sendKeys(firstName);
        waits.waitForVisibility(lastNameField).sendKeys(lastName);
        waits.waitForClickable(saveButton).click();
        System.out.println("✅ Employee added: " + firstName + " " + lastName);
    }

    public void goToEmployeeList() {
        waits.waitForClickable(employeeListMenu).click();
        System.out.println("✅ Navigated to Employee List.");
    }
}

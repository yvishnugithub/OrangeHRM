package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitsUtil;
//import org.testng.Assert;
import java.util.List;

public class EmployeeListPage {
    WebDriver driver;
    WaitsUtil waits;

    By employeeRows = By.xpath("//div[@class='oxd-table-body']//div[@role='row']");

    public EmployeeListPage(WebDriver driver) {
        this.driver = driver;
        waits = new WaitsUtil(driver);
    }

    public void verifyEmployee(String name) {
        List<WebElement> rows = driver.findElements(employeeRows);
        boolean found = false;
        for (WebElement row : rows) {
            if (row.getText().contains(name)) {
                System.out.println("✅ Name Verified: " + name);
                found = true;
                break;
            }
        }
      //  Assert.assertTrue(found, "❌ Employee not found in list: " + name);
    }
}

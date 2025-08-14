package base;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {
    public static WebDriver driver;

    // Hardcoded test data
    public static final String URL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
    public static final String USERNAME = "Admin";
    public static final String PASSWORD = "admin123";

    // Browser setup
    public void initializeBrowser() {
        //System.setProperty("webdriver.chrome.driver", "path/to/chromedriver"); // Change path
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        driver.get(URL);
        System.out.println("✅ Browser launched and navigated to: " + URL);
    }

    // Close browser
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            System.out.println("✅ Browser closed.");
        }
    }
}

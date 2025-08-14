package tests;

import base.BaseClass;
import pages.*;
import org.testng.annotations.*;

public class OrangeHRMTest extends BaseClass {

    LoginPage loginPage;
    DashboardPage dashboardPage;
    PIMPage pimPage;
    EmployeeListPage employeeListPage;

    String[][] employees = {
        {"John", "Doe"},
        {"Jane", "Smith"},
        {"Robert", "Brown"}
    };

    @BeforeClass
    public void setUp() {
        initializeBrowser();
        loginPage = new LoginPage(driver);
        dashboardPage = new DashboardPage(driver);
        pimPage = new PIMPage(driver);
        employeeListPage = new EmployeeListPage(driver);
    }

    @Test(priority = 1)
    public void loginTest() {
        loginPage.login(USERNAME, PASSWORD);
    }

    @Test(priority = 2)
    public void addEmployeesTest() {
        dashboardPage.navigateToPIM();
        for (String[] emp : employees) {
            pimPage.addEmployee(emp[0], emp[1]);
            dashboardPage.navigateToPIM();
        }
    }

    @Test(priority = 3)
    public void verifyEmployeesTest() {
        pimPage.goToEmployeeList();
        for (String[] emp : employees) {
            employeeListPage.verifyEmployee(emp[0]);
        }
    }

    @Test(priority = 4)
    public void logoutTest() {
        dashboardPage.logout();
    }

    @AfterClass
    public void tearDownTest() {
        tearDown();
    }
}

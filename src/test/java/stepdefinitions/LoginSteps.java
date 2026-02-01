package stepdefinitions;

import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.LoginPage;
import utils.DriverFactory;
import utils.ExcelReader;

public class LoginSteps {

    private LoginPage loginPage;
    private Object[][] excelData;

    @Given("user is on login page")
    public void user_is_on_login_page() {
        loginPage = new LoginPage(DriverFactory.getDriver());
        loginPage.openUrl();

        // Load all Excel rows
        excelData = ExcelReader.getData("LoginData");
    }

    @When("user logs in using excel data")
    public void user_logs_in_using_excel_data() {

        for (int row = 0; row < excelData.length; row++) {

            String username = excelData[row][0].toString();
            String password = excelData[row][1].toString();

            System.out.println("Attempting login with row " + (row + 1) + ": " + username);

            loginPage.login(username, password);

            boolean success = loginPage.isLoginSuccess();
            boolean error = loginPage.isLoginError();

            if (success && error) {
                Assert.fail("❌ Invalid UI state (both success & error shown) for row " + (row + 1));
            }

            if (success) {
                System.out.println("✅ LOGIN SUCCESS for row " + (row + 1));

                // 🔑 OPTION 1: RESET STATE VIA LOGOUT
                loginPage.logout();

            } else if (error) {
                System.out.println("❌ LOGIN FAILED for row " + (row + 1));

                // Stay on login page → ready for next row
            } else {
                Assert.fail("⚠️ No success or error detected for row " + (row + 1));
            }
        }
    }

    @Then("login result should be validated")
    public void login_result_should_be_validated() {
        // Validation handled inside loop
    }
}

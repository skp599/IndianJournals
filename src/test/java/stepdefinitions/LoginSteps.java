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

        // Load Excel
        excelData = ExcelReader.getData("LoginData");
    }

    @When("user logs in using excel data")
    public void user_logs_in_using_excel_data() {

        for (int row = 0; row < excelData.length; row++) {

            String username = excelData[row][0].toString();
            String password = excelData[row][1].toString();
            String expectedResult = excelData[row][2].toString().trim().toUpperCase();

            System.out.println("\n=================================");
            System.out.println("Running row " + (row + 1));
            System.out.println("Username: " + username);
            System.out.println("Expected: " + expectedResult);

            // If expected blank → data issue
            if (expectedResult.isEmpty()) {
                Assert.fail("Expected result missing in Excel at row " + (row + 1));
            }

            // Perform login
            loginPage.login(username, password);

            // Get actual result from UI
            String actualResult = loginPage.getLoginResult();

            System.out.println("Actual: " + actualResult);

            // ⭐ Write actual result into Excel (column 4)
            ExcelReader.writeResult("LoginData", row + 1, actualResult);

            // ⭐ MAIN ASSERTION ⭐
            Assert.assertEquals(
                    actualResult,
                    expectedResult,
                    "Mismatch at row " + (row + 1)
            );

            // logout only if success
            if (actualResult.equals("SUCCESS")) {
                loginPage.logout();
            }

            System.out.println("✅ Row " + (row + 1) + " PASSED");
            System.out.println("=================================\n");
        }
    }

    @Then("login result should be validated")
    public void login_result_should_be_validated() {
        System.out.println("All Excel rows validated successfully.");
    }
}

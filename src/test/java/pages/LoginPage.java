package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // ===== Locators =====
    private By username = By.id("email");
    private By password = By.id("passwordField");
    private By loginBtn = By.xpath("//button[contains(text(),'Login')]");

    private By profileDropdownBtn = By.id("dropdown-basic");
    private By logoutLink = By.xpath(
            "//div[contains(@class,'dropdown-menu') and contains(@class,'show')]//a[normalize-space()='Logout']"
    );

    private By loginError = By.xpath("//div[contains(@class,'alert-danger') and not(contains(@class,'d-none'))]");


    // ===== Constructor =====
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(40));
    }


    // ===== Open URL =====
    public void openUrl() {
        driver.get("https://indianjournals.com/login");
    }


    // ===== Perform Login =====
    public void login(String user, String pass) {

        wait.until(ExpectedConditions.visibilityOfElementLocated(username)).clear();
        driver.findElement(username).sendKeys(user);

        driver.findElement(password).clear();
        driver.findElement(password).sendKeys(pass);

        driver.findElement(loginBtn).click();
    }


    // ===== Capture Actual Login Result =====
    public String getLoginResult() {

        try {
            // wait small time to check success
            wait.until(ExpectedConditions.elementToBeClickable(profileDropdownBtn));
            System.out.println("UI Result: SUCCESS");
            return "SUCCESS";
        }
        catch (TimeoutException successException) {

            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(loginError));
                System.out.println("UI Result: FAIL");
                return "FAIL";
            }
            catch (TimeoutException errorException) {

                System.out.println("UI Result: UNKNOWN");
                return "UNKNOWN";
            }
        }
    }


    // ===== Logout (only when success) =====
    public void logout() {

        try {
            wait.until(ExpectedConditions.elementToBeClickable(profileDropdownBtn)).click();
            wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();

            System.out.println("✅ Logged out");

            // Wait back to login page
            wait.until(ExpectedConditions.visibilityOfElementLocated(loginBtn));

        } catch (TimeoutException e) {
            System.out.println("⚠️ Logout not available");
        }
    }
}

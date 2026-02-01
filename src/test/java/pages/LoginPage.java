package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;
import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By username = By.id("email");
    private By password = By.id("passwordField");
    private By loginBtn = By.xpath("//button[contains(text(),'Login')]");
    private By profileDropdownBtn = By.id("dropdown-basic");
    private By logoutLink = By.xpath(
            "//div[contains(@class,'dropdown-menu') and contains(@class,'show')]//a[normalize-space()='Logout']"
    );
    private By loginError = By.xpath("//div[contains(text(),'Invalid login credentials')]");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(7));
    }

    public void openUrl() {
        driver.get("https://indianjournals.com/login");
    }

    public void login(String user, String pass) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(username)).clear();
        driver.findElement(username).sendKeys(user);

        driver.findElement(password).clear();
        driver.findElement(password).sendKeys(pass);

        driver.findElement(loginBtn).click();
    }

    public boolean isLoginSuccess() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(profileDropdownBtn));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isLoginError() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(loginError));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void logout() {
        try {
            // open dropdown
            wait.until(ExpectedConditions.elementToBeClickable(profileDropdownBtn)).click();

            // click logout
            wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();

            System.out.println("Logged out successfully");

            wait.until(ExpectedConditions.visibilityOfElementLocated(loginBtn));
        } catch (TimeoutException e) {
            System.out.println("Logout not found or failed");
        }
    }
}

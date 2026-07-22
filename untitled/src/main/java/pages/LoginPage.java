package pages;

import base.BasePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private static final Logger log = LogManager.getLogger(LoginPage.class);

    private static final By USERNAME      = By.id("username");
    private static final By PASSWORD      = By.id("password");
    private static final By LOGIN_BTN     = By.id("loginBtn");
    private static final By ERROR_MESSAGE = By.cssSelector(".error-message, .alert-danger");
    private static final By LOGIN_LOGO    = By.cssSelector(".login-logo, .brand-logo");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String username, String password) {
        log.info("Logging in as: {}", username);
        enterText(USERNAME, username);
        enterText(PASSWORD, password);
        click(LOGIN_BTN);
        log.info("Login form submitted");
    }

    public void loginAsAdmin() {
        String username = utilities.ConfigReader.getInstance().getAdminUsername();
        String password = utilities.ConfigReader.getInstance().getAdminPassword();
        login(username, password);
    }

    public boolean isLoginPageDisplayed() {
        return isElementVisible(LOGIN_LOGO);
    }

    public String getErrorMessage() {
        return getText(ERROR_MESSAGE);
    }

    public boolean isErrorDisplayed() {
        return isElementVisible(ERROR_MESSAGE);
    }
}

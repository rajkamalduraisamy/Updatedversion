package pages;

import base.BasePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private static final Logger log = LogManager.getLogger(HomePage.class);

    private static final By DASHBOARD_HEADER = By.cssSelector(".dashboard-header, h1.welcome-title");
    private static final By ADMIN_MENU       = By.cssSelector("nav a[href*='admin'], .menu-admin");
    private static final By PAYROLL_MENU     = By.cssSelector("a[href*='payroll'], .menu-payroll");
    private static final By REPORTS_MENU     = By.cssSelector("a[href*='reports'], .menu-reports");
    private static final By EMPLOYEE_MENU    = By.cssSelector("a[href*='employee'], .menu-employee");
    private static final By LOGOUT_BTN       = By.cssSelector(".logout-btn, a[href*='logout']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isHomePageLoaded() {
        try {
            waitForVisible(DASHBOARD_HEADER);
            log.info("Home page loaded. Title: {}", getPageTitle());
            return true;
        } catch (Exception e) {
            log.error("Home page did not load: {}", e.getMessage());
            return false;
        }
    }

    public void navigateToPayrollReports() {
        log.info("Navigating to Admin > Payroll > Reports");
        click(ADMIN_MENU);
        click(PAYROLL_MENU);
        click(REPORTS_MENU);
    }

    public void navigateToEmployeeSearch() {
        log.info("Navigating to Employee Search");
        click(EMPLOYEE_MENU);
    }

    public void logout() {
        log.info("Logging out");
        click(LOGOUT_BTN);
    }

    public String getWelcomeText() {
        return getText(DASHBOARD_HEADER);
    }
}

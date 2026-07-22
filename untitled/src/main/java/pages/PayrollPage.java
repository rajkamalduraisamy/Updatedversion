package pages;

import base.BasePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PayrollPage extends BasePage {

    private static final Logger log = LogManager.getLogger(PayrollPage.class);

    private static final By PAYROLL_HEADER       = By.cssSelector("h2.payroll-title, .payroll-header");
    private static final By PAYROLL_REPORTS_LINK = By.cssSelector("a[href*='payroll-reports'], .payroll-reports-link");

    public PayrollPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPayrollPageLoaded() {
        try {
            waitForVisible(PAYROLL_HEADER);
            return true;
        } catch (Exception e) {
            log.error("Payroll page not loaded: {}", e.getMessage());
            return false;
        }
    }

    public void goToPayrollReports() {
        log.info("Clicking Payroll Reports link");
        click(PAYROLL_REPORTS_LINK);
    }
}

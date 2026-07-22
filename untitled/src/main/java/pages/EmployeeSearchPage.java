package pages;

import base.BasePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EmployeeSearchPage extends BasePage {

    private static final Logger log = LogManager.getLogger(EmployeeSearchPage.class);

    private static final By PAGE_HEADER          = By.cssSelector("h2.employee-search-title, .employee-search-header");
    private static final By EMPLOYEE_NUMBER_INPUT = By.id("employeeNumberInput");
    private static final By SEARCH_BTN           = By.id("searchBtn");
    private static final By FIRST_RESULT_ROW     = By.cssSelector(".employee-result-row, .search-result-item");
    private static final By VIEW_FORM_BTN        = By.cssSelector("button.view-form-btn, a.view-form-link");
    private static final By NO_RESULTS_MESSAGE   = By.cssSelector(".no-results-message");

    public EmployeeSearchPage(WebDriver driver) {
        super(driver);
    }

    public boolean isPageLoaded() {
        try {
            waitForVisible(PAGE_HEADER);
            return true;
        } catch (Exception e) {
            log.error("Employee Search page not loaded: {}", e.getMessage());
            return false;
        }
    }

    public void searchEmployee(String employeeNumber) {
        log.info("Searching for employee: {}", employeeNumber);
        enterText(EMPLOYEE_NUMBER_INPUT, employeeNumber);
        click(SEARCH_BTN);
        waitForVisible(FIRST_RESULT_ROW);
    }

    public void clickViewForm() {
        log.info("Clicking View Form");
        click(VIEW_FORM_BTN);
    }

    public boolean isNoResultsDisplayed() {
        return isElementVisible(NO_RESULTS_MESSAGE);
    }
}

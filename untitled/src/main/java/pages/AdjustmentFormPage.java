package pages;

import base.BasePage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AdjustmentFormPage extends BasePage {

    private static final Logger log = LogManager.getLogger(AdjustmentFormPage.class);

    private static final By FORM_ONE_LINK           = By.cssSelector("a.form-one-link, button#formOneBtn");
    private static final By GO_BTN                  = By.id("goBtn");
    private static final By ADJUSTMENT_TYPE_DROPDOWN = By.id("adjustmentTypeDropdown");
    private static final By MAIN_BENEFIT_INPUT      = By.id("mainBenefitInput");
    private static final By CHILD_BENEFIT_INPUT     = By.id("childBenefitInput");
    private static final By SAVE_BTN                = By.id("saveChangesBtn");
    private static final By SUCCESS_MESSAGE         = By.cssSelector(".success-toast, .save-success-message");
    private static final By BACK_TO_PAYROLL_LINK    = By.cssSelector("a.back-to-payroll, button#backToReportsBtn");
    private static final By FORM_HEADER             = By.cssSelector("h2.form-title, .adjustment-form-header");

    public AdjustmentFormPage(WebDriver driver) {
        super(driver);
    }

    public boolean isFormLoaded() {
        try {
            waitForVisible(FORM_HEADER);
            return true;
        } catch (Exception e) {
            log.error("Adjustment Form not loaded: {}", e.getMessage());
            return false;
        }
    }

    public void openFormOne() {
        log.info("Opening Form One");
        click(FORM_ONE_LINK);
    }

    public void clickGo() {
        log.info("Clicking Go button");
        click(GO_BTN);
    }

    public void selectAdjustmentType(String type) {
        log.info("Selecting adjustment type: {}", type);
        selectDropdownByVisibleText(ADJUSTMENT_TYPE_DROPDOWN, type);
    }

    public void enterMainBenefit(String amount) {
        log.info("Entering Main Benefit amount: {}", amount);
        clearAndType(MAIN_BENEFIT_INPUT, amount);
    }

    public void enterChildBenefit(String amount) {
        log.info("Entering Child Benefit amount: {}", amount);
        clearAndType(CHILD_BENEFIT_INPUT, amount);
    }

    public void saveChanges() {
        log.info("Saving changes");
        click(SAVE_BTN);
        waitForVisible(SUCCESS_MESSAGE);
        log.info("Changes saved. Message: {}", getText(SUCCESS_MESSAGE));
    }

    public void navigateBackToPayrollReports() {
        log.info("Navigating back to Payroll Reports");
        click(BACK_TO_PAYROLL_LINK);
    }

    public void performBenefitAdjustment(String adjustmentType, String mainBenefit, String childBenefit) {
        openFormOne();
        clickGo();
        selectAdjustmentType(adjustmentType);
        enterMainBenefit(mainBenefit);
        enterChildBenefit(childBenefit);
        saveChanges();
    }
}

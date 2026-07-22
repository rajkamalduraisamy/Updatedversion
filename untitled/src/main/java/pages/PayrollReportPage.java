package pages;

import base.BasePage;
import constants.AppConstants;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utilities.DownloadUtil;

public class PayrollReportPage extends BasePage {

    private static final Logger log = LogManager.getLogger(PayrollReportPage.class);

    private static final By REPORT_PAGE_HEADER    = By.cssSelector("h2.report-title, .payroll-report-header");
    private static final By REPORT_NAME_DROPDOWN  = By.id("reportNameDropdown");
    private static final By REPORT_MONTH_DROPDOWN = By.id("reportMonthDropdown");
    private static final By INCLUDE_ADJUSTMENTS   = By.id("includeAdjustmentsCheckbox");
    private static final By EXECUTE_BTN           = By.id("executeReportBtn");
    private static final By LOADING_SPINNER       = By.cssSelector(".report-loading-spinner, .loading-indicator");
    private static final By DOWNLOAD_BTN          = By.id("downloadReportBtn");
    private static final By REPORT_RESULTS        = By.cssSelector(".report-results-table, .report-data-container");

    public PayrollReportPage(WebDriver driver) {
        super(driver);
    }

    public boolean isReportPageLoaded() {
        try {
            waitForVisible(REPORT_PAGE_HEADER);
            return true;
        } catch (Exception e) {
            log.error("Payroll Report page not loaded: {}", e.getMessage());
            return false;
        }
    }

    public void selectReportName(String reportName) {
        log.info("Selecting report name: {}", reportName);
        selectDropdownByVisibleText(REPORT_NAME_DROPDOWN, reportName);
    }

    public void selectReportMonth(String month) {
        log.info("Selecting report month: {}", month);
        selectDropdownByVisibleText(REPORT_MONTH_DROPDOWN, month);
    }

    public void selectIncludeAdjustmentsCheckbox() {
        log.info("Selecting 'Include Adjustments' checkbox");
        selectCheckbox(INCLUDE_ADJUSTMENTS);
    }

    public void clickExecute() {
        log.info("Clicking Execute button");
        click(EXECUTE_BTN);
    }

    public void waitForReportToLoad() {
        log.info("Waiting for report to load...");
        try {
            waitForInvisibility(LOADING_SPINNER);
        } catch (Exception e) {
            log.debug("Spinner not found or already gone");
        }
        waitForVisible(REPORT_RESULTS);
        log.info("Report loaded successfully");
    }

    public void clickDownloadIfVisible() {
        if (isElementPresent(DOWNLOAD_BTN)) {
            click(DOWNLOAD_BTN);
            log.info("Download button clicked");
        } else {
            throw new RuntimeException(AppConstants.MSG_DOWNLOAD_BTN_NOT_FOUND);
        }
    }

    public String waitForExcelDownload() {
        return DownloadUtil.waitForDownload(".xlsx");
    }

    public String executeAndDownloadReport(String reportName, String month) {
        selectReportName(reportName);
        selectReportMonth(month);
        selectIncludeAdjustmentsCheckbox();
        clickExecute();
        waitForReportToLoad();
        clickDownloadIfVisible();
        return waitForExcelDownload();
    }
}

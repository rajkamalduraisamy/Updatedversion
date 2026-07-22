package base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.ConfigReader;
import utilities.ScreenshotUtil;

import java.time.Duration;
import java.util.List;

public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;
    protected final Actions actions;
    protected final JavascriptExecutor js;
    private static final Logger log = LogManager.getLogger(BasePage.class);

    protected BasePage(WebDriver driver) {
        this.driver  = driver;
        int timeout  = ConfigReader.getInstance().getTimeout();
        this.wait    = new WebDriverWait(driver, Duration.ofSeconds(timeout), Duration.ofMillis(500));
        this.actions = new Actions(driver);
        this.js      = (JavascriptExecutor) driver;
    }

    // ── Click ─────────────────────────────────────────────────────────────────

    public void click(By locator) {
        try {
            waitForClickable(locator).click();
            log.debug("Clicked element: {}", locator);
        } catch (ElementClickInterceptedException e) {
            log.warn("Normal click intercepted, trying JS click on: {}", locator);
            jsClick(locator);
        }
    }

    public void jsClick(By locator) {
        js.executeScript("arguments[0].click();", driver.findElement(locator));
        log.debug("JS clicked element: {}", locator);
    }

    // ── Text Input ────────────────────────────────────────────────────────────

    public void enterText(By locator, String text) {
        WebElement element = waitForVisible(locator);
        element.clear();
        element.sendKeys(text);
        log.debug("Entered text '{}' into: {}", text, locator);
    }

    public void clearAndType(By locator, String text) {
        WebElement element = waitForVisible(locator);
        element.sendKeys(Keys.CONTROL + "a");
        element.sendKeys(Keys.DELETE);
        element.sendKeys(text);
        log.debug("Cleared and typed '{}' into: {}", text, locator);
    }

    // ── Dropdown ──────────────────────────────────────────────────────────────

    public void selectDropdownByVisibleText(By locator, String text) {
        new Select(waitForVisible(locator)).selectByVisibleText(text);
        log.debug("Selected dropdown option by text: {}", text);
    }

    public void selectDropdownByValue(By locator, String value) {
        new Select(waitForVisible(locator)).selectByValue(value);
        log.debug("Selected dropdown option by value: {}", value);
    }

    public void selectDropdownByIndex(By locator, int index) {
        new Select(waitForVisible(locator)).selectByIndex(index);
        log.debug("Selected dropdown option by index: {}", index);
    }

    // ── Checkbox ──────────────────────────────────────────────────────────────

    public void selectCheckbox(By locator) {
        WebElement checkbox = waitForVisible(locator);
        if (!checkbox.isSelected()) {
            click(locator);
            log.debug("Checkbox selected: {}", locator);
        }
    }

    public void deselectCheckbox(By locator) {
        WebElement checkbox = waitForVisible(locator);
        if (checkbox.isSelected()) {
            click(locator);
            log.debug("Checkbox deselected: {}", locator);
        }
    }

    // ── Waits ─────────────────────────────────────────────────────────────────

    public WebElement waitForVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public boolean waitForInvisibility(By locator) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public boolean waitForTextPresent(By locator, String text) {
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

    public boolean isElementPresent(By locator) {
        try {
            driver.findElement(locator);
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isElementVisible(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (NoSuchElementException | StaleElementReferenceException e) {
            return false;
        }
    }

    // ── Scroll ────────────────────────────────────────────────────────────────

    public void scrollToElement(By locator) {
        js.executeScript("arguments[0].scrollIntoView({behavior:'smooth', block:'center'});",
                driver.findElement(locator));
        log.debug("Scrolled to element: {}", locator);
    }

    public void scrollToTop() {
        js.executeScript("window.scrollTo(0, 0);");
    }

    public void scrollToBottom() {
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    // ── Upload ────────────────────────────────────────────────────────────────

    public void upload(By locator, String absoluteFilePath) {
        driver.findElement(locator).sendKeys(absoluteFilePath);
        log.info("File uploaded: {}", absoluteFilePath);
    }

    // ── Alerts ────────────────────────────────────────────────────────────────

    public void acceptAlert() {
        wait.until(ExpectedConditions.alertIsPresent()).accept();
        log.debug("Alert accepted");
    }

    public void dismissAlert() {
        wait.until(ExpectedConditions.alertIsPresent()).dismiss();
        log.debug("Alert dismissed");
    }

    public String getAlertText() {
        return wait.until(ExpectedConditions.alertIsPresent()).getText();
    }

    // ── Frames ────────────────────────────────────────────────────────────────

    public void switchToFrame(By locator) {
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(locator));
        log.debug("Switched to frame: {}", locator);
    }

    public void switchToFrame(String nameOrId) {
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(nameOrId));
    }

    public void switchToDefaultContent() {
        driver.switchTo().defaultContent();
    }

    // ── Windows ───────────────────────────────────────────────────────────────

    public void switchToNewWindow() {
        String current = driver.getWindowHandle();
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(current)) {
                driver.switchTo().window(handle);
                log.debug("Switched to new window: {}", handle);
                return;
            }
        }
    }

    public void closeCurrentWindowAndSwitch(String parentHandle) {
        driver.close();
        driver.switchTo().window(parentHandle);
    }

    // ── Getters ───────────────────────────────────────────────────────────────

    public String getText(By locator) {
        return waitForVisible(locator).getText().trim();
    }

    public String getAttributeValue(By locator, String attribute) {
        return waitForVisible(locator).getAttribute(attribute);
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public List<WebElement> getElements(By locator) {
        return driver.findElements(locator);
    }

    // ── Screenshot ────────────────────────────────────────────────────────────

    public String captureScreenshot(String name) {
        return ScreenshotUtil.capture(driver, name);
    }

    // ── Hover ─────────────────────────────────────────────────────────────────

    public void hoverOver(By locator) {
        actions.moveToElement(driver.findElement(locator)).perform();
        log.debug("Hovered over element: {}", locator);
    }

    // ── Highlight (debug helper) ──────────────────────────────────────────────

    public void highlight(By locator) {
        js.executeScript("arguments[0].style.border='3px solid red'", driver.findElement(locator));
    }
}

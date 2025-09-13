package Lesson_10;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PageObject1 {

    private WebDriver driver;
    private final String baseUrl = "https://www.mts.by/";
    private final By linkLocator = By.linkText("Подробнее о сервисе");


    /* тут локаторы */
    private final By acceptCookiesButtonLocator = By.id("cookie-agree");
    private final By dropdownContainerLocator = By.xpath("//button[@class='select__header']");  // //button[@class="select__header"]
    private final By homeInternetLocator = By.xpath("//ul[@class='select__list']//p[@class='select__option' and text()='Домашний интернет']"); // //p[@class='select__option' and text()='Домашний интернет']
    private final By installmentPlanLocator = By.xpath("//ul[@class='select__list']//p[@class='select__option' and text()='Рассрочка']");// /ul[@class='select__list']//p[@class='select__option' and text()='Услуги связи']
    private final By debtLocator = By.xpath("//ul[@class='select__list']//p[@class='select__option' and text()='Задолженность']"); // //span[@class='select__now' and text()='Задолженность']
    private final By communicationServicesLocator = By.xpath("//ul[@class='select__list']//p[@class='select__option' and text()='Услуги связи']"); // //ul[@class='select__list']//p[@class='select__option' and text()='Услуги связи']

    private final By amountLabelLocator = By.xpath("//span[text()='50.00 BYN']"); // ////span[text()='50.00 BYN']
    private final By amountButtonLocator = By.xpath("//button[@type='submit' and contains(text() = 'Оплатить  50.00 BYN')]");// //button[@type='submit' and contains(text(), 'Оплатить  50.00 BYN')]
    private final By checkNumberLocator = By.xpath("//hren ego znaet");
    private final By cardPlaceholderLocator = By.id("cc-number"); // //input[@id="cc-number"]
    private final By validityPeriodPlaceholderLocator = By.xpath("//input[@formcontrolname='expirationDate']"); // //input[@formcontrolname="expirationDate"]
    private final By cardCvvPlaceholderLocator = By.xpath("//input[@formcontrolname='cvc']"); // //input[@formcontrolname='cvc']
    private final By firstLastNamePlaceholderLocator = By.cssSelector("//input[@autocomplete='cc-name']"); // //input[@autocomplete="cc-name"]


    /* тут методы */
    public PageObject1(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get(baseUrl);
    }

    public void acceptCookies() {
        try {
            WebElement acceptCookiesButton = driver.findElement(acceptCookiesButtonLocator);
            if (acceptCookiesButton.isDisplayed()) {
                acceptCookiesButton.click();
            }
        } catch (NoSuchElementException e) {
            System.out.println("Окно с куки не найдено, продолжаем тест.");
        }
    }

    // Открыть выпадающий список
    public void openDropdown() {
        WebElement dropdownContainer = driver.findElement(dropdownContainerLocator);
        dropdownContainer.click();
    }

    public void selectOptionCommunicationServices(String optionText) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(4));
        WebElement communicationServices = wait.until(ExpectedConditions.presenceOfElementLocated(communicationServicesLocator));
        Actions actions = new Actions(driver);
        actions.moveToElement(communicationServices).perform();
        wait.until(ExpectedConditions.elementToBeClickable(communicationServicesLocator));
        communicationServices.click();
        System.out.println("Услуги связи: Успешно");

    }

    public void selectHomeInternetServices(String optionText) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(4));
        WebElement homeInternetElement = wait.until(ExpectedConditions.presenceOfElementLocated(homeInternetLocator));
        Actions actions = new Actions(driver);
        actions.moveToElement(homeInternetElement).perform();
        wait.until(ExpectedConditions.elementToBeClickable(homeInternetLocator));
        homeInternetElement.click();
        System.out.println("Домашний интернет: Успешно");

    }

    public void selectInstallmentPlanServices(String optionText) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(4));
        WebElement installmentPlan = wait.until(ExpectedConditions.presenceOfElementLocated(installmentPlanLocator));
        Actions actions = new Actions(driver);
        actions.moveToElement(installmentPlan).perform();
        wait.until(ExpectedConditions.elementToBeClickable(installmentPlanLocator));
        installmentPlan.click();
        System.out.println("Рассрочка: Успешно");
    }

    public void selectDebtServices(String optionText) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(4));
        WebElement debt = wait.until(ExpectedConditions.presenceOfElementLocated(debtLocator));
        Actions actions = new Actions(driver);
        actions.moveToElement(debt).perform();
        wait.until(ExpectedConditions.elementToBeClickable(debtLocator));
        debt.click();
        System.out.println("Задолженность: Успешно");
    }

    public String getAmountLabelText() {
        WebElement amountLabel = driver.findElement(amountLabelLocator);
        return amountLabel.getText();
    }

    public String getAmountButtonText() {
        WebElement amountButton = driver.findElement(amountButtonLocator);
        return amountButton.getText();
    }

    public boolean isAmountButtonCorrect(String expectedAmount) {
        return getAmountButtonText().equals(expectedAmount);
    }

    public boolean isAmountLabelCorrect(String expectedAmount) {
        return getAmountLabelText().equals(expectedAmount);
    }

    public String getPhoneNumberFieldText() {
        WebElement checkNumber = driver.findElement(checkNumberLocator);
        return checkNumber.getText();
    }

    public boolean isPhoneNumberFieldCorrect(String expectedText) {
        return getPhoneNumberFieldText().equals(expectedText);
    }

    public String getCardNumberFieldPlaceholder() {
        WebElement cardNumberField = driver.findElement(cardPlaceholderLocator);
        return cardNumberField.getAttribute("cc-number");
    }

    public String getValidationPeriodFieldPlaceholder() {
        WebElement validationPeriodField = driver.findElement(validityPeriodPlaceholderLocator);
        return validationPeriodField.getAttribute("expirationDate");
    }

    public String getCardCvvPlaceholderLocator() {
        WebElement CardCvvFieldPlaceholder = driver.findElement(cardCvvPlaceholderLocator);
        return CardCvvFieldPlaceholder.getAttribute("cvc");
    }

    public String getFirstLastNamePlaceholderLocator() {
        WebElement FirstLastNameFieldPlaceholder = driver.findElement(firstLastNamePlaceholderLocator);
        return FirstLastNameFieldPlaceholder.getAttribute("cc-name");
    }
}
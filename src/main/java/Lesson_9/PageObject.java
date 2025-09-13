package Lesson_9;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class PageObject {

    private WebDriver driver;
    private final String baseUrl = "https://www.mts.by/";
    private final By linkLocator = By.linkText("Подробнее о сервисе");

    By paymentLogoLocator1 = By.xpath("//img[@alt='Visa']"); // //img[@alt='Visa']
    By paymentLogoLocator2 = By.xpath("//img[@alt='Verified By Visa']"); // //img[@alt='Verified By Visa']
    By paymentLogoLocator3 = By.xpath("//*[@id='pay-section']//img[@alt='MasterCard']"); // //*[@id="pay-section"]//img[@alt='MasterCard']
    By paymentLogoLocator4 = By.xpath("//img[@alt='MasterCard Secure Code']"); // //img[@alt="MasterCard Secure Code"]
    By paymentLogoLocator5 = By.xpath("//*[@id='pay-section']//img[@alt='Белкарт']"); // //*[@id='pay-section']//img[@alt='Белкарт']

    By informationBlockLocator = By.id("pay-section"); /*//div[@id="pay-section"]*/

    private final By phoneNumberLocator = By.id("connection-phone"); // //input[@id="connection-phone"]
    private final By amountLocator = By.id("connection-sum"); // //input[@id="connection-sum"]
    private final By emailLocator = By.id("connection-email"); // //input[@id="connection-email"]
    private final By continueButtonLocator = By.xpath("//*[@id='pay-connection']//button[text()='Продолжить']"); // //*[@id="pay-connection"]//button[text()='Продолжить']
    private final By servicesRadioLocator = By.xpath("//span[@class='select__now' and text()='Услуги связи']"); // //span[@class="select__now" and text()="Услуги связи"]
    private final By acceptCookiesButtonLocator = By.id("cookie-agree");

    public PageObject(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get(baseUrl);
    }

    public void clickMoreInfoLink() {
        WebElement link = driver.findElement(linkLocator);
        assertTrue(link.isDisplayed(), "Ссылка должна отображаться");
        link.click();
    }

    private void assertTrue(boolean displayed, String ссылкаДолжнаОтображаться) {
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public boolean isVisibleVisa() {
        List<WebElement> paymentLogos1 = driver.findElements(paymentLogoLocator1);
        assertTrue(paymentLogos1.size() > 0, "Должен быть логотип Visa");
        boolean visaLogoFound = false;
        for (WebElement logo : paymentLogos1) {
            // логотип Visa имеет атрибут alt="Visa" или src содержит "visa"
            if (logo.getAttribute("alt") != null && logo.getAttribute("alt").equalsIgnoreCase("Visa") ||
                    logo.getAttribute("src") != null && logo.getAttribute("src").toLowerCase().contains("visa")) {
                visaLogoFound = true;
                break;
            }
        }
        assertTrue(visaLogoFound, "Логотип Visa должен присутствовать");
        return visaLogoFound;
    }
    public boolean isVisibleVerifiedByVisa() {
        List<WebElement> paymentLogos2 = driver.findElements(paymentLogoLocator2);
        assertTrue(paymentLogos2.size() > 0, "Должен быть логотип Verified By Visa");
        boolean visaVerifiedLogoFound = false;
        for (WebElement logo : paymentLogos2) {
            if (logo.getAttribute("alt") != null && logo.getAttribute("alt").equalsIgnoreCase("Verified By Visa") ||
                    logo.getAttribute("src") != null && logo.getAttribute("src").toLowerCase().contains("Verified By Visa")) {
                visaVerifiedLogoFound = true;
                break;
            }
        }
        assertTrue(visaVerifiedLogoFound, "Логотип Verified By Visa должен присутствовать");
        return visaVerifiedLogoFound;
    }

public boolean isVisibleMasterCard() {
    List<WebElement> paymentLogos3 = driver.findElements(paymentLogoLocator3);
    assertTrue(paymentLogos3.size() > 0, "Должен быть логотип MasterCard");
    boolean masterCardLogoFound = false;
    for (WebElement logo : paymentLogos3) {
        if (logo.getAttribute("alt") != null && logo.getAttribute("alt").equalsIgnoreCase("MasterCard") ||
                logo.getAttribute("src") != null && logo.getAttribute("src").toLowerCase().contains("MasterCard")) {
            masterCardLogoFound = true;
            break;
        }
    }
    assertTrue(masterCardLogoFound,"Логотип masterCardLogoFound должен присутствовать");
    return masterCardLogoFound;
}
    public boolean isVisibleMasterCardSecureCode() {
        List<WebElement> paymentLogos4 = driver.findElements(paymentLogoLocator4);
        assertTrue(paymentLogos4.size() > 0, "Должен быть логотип MasterCard Secure Code");
        boolean masterCardSecureCodeLogoFound = false;
        for (WebElement logo : paymentLogos4) {
            if (logo.getAttribute("alt") != null && logo.getAttribute("alt").equalsIgnoreCase("MasterCard Secure Code") ||
                    logo.getAttribute("src") != null && logo.getAttribute("src").toLowerCase().contains("MasterCard Secure Code")) {
                masterCardSecureCodeLogoFound = true;
                break;
            }
        }
        assertTrue(masterCardSecureCodeLogoFound, "Логотип masterCardLogoFound должен присутствовать");
        return masterCardSecureCodeLogoFound;
    }

    public boolean isVisibleBelcard() {
        List<WebElement> paymentLogos5 = driver.findElements(paymentLogoLocator5);
        assertTrue(paymentLogos5.size() > 0, "Должен быть логотип Белкарт");
        boolean belcardLogoFound = false;
        for (WebElement logo : paymentLogos5) {
            if (logo.getAttribute("alt") != null && logo.getAttribute("alt").equalsIgnoreCase("Белкарт") ||
                    logo.getAttribute("src") != null && logo.getAttribute("src").toLowerCase().contains("Белкарт")) {
                belcardLogoFound = true;
                break;
            }
        }
        assertTrue(belcardLogoFound, "Логотип Белкарт должен присутствовать");
        return belcardLogoFound;
    }

    public boolean isInformationBlockDisplayed() {
        try {
            WebElement informationBlock = driver.findElement(informationBlockLocator);
            return informationBlock.isDisplayed();
        } catch (org.openqa.selenium.NoSuchElementException e) {
            return false;
        }
    }

    public void acceptCookies() {
        try {
            WebElement acceptCookiesButton = driver.findElement(acceptCookiesButtonLocator);
            if (acceptCookiesButton.isDisplayed()) {
                acceptCookiesButton.click();
            }
        } catch (org.openqa.selenium.NoSuchElementException e) {
            System.out.println("Окно с куки не найдено, продолжаем тест."); // Логирование лучше
        }
    }

    public void selectServices() {

    }

    private void fail(String s) {
    }

    public void enterPhoneNumber(String phoneNumber) {
        WebElement phoneNumberField = driver.findElement(phoneNumberLocator);
        assertTrue(phoneNumberField.isDisplayed(), "Поле 'Номер телефона' должно отображаться");
        phoneNumberField.sendKeys(phoneNumber);
    }

    public void enterAmount(String amount) {
        WebElement amountField = driver.findElement(amountLocator);
        assertTrue(amountField.isDisplayed(), "Поле 'Сумма' должно отображаться");
        amountField.sendKeys(amount);
    }

    public void enterEmail(String email) {
        WebElement emailField = driver.findElement(emailLocator);
        assertTrue(emailField.isDisplayed(), "Поле 'Эл. почта' должна отображаться");
        emailField.sendKeys(email);
    }

    public void clickContinueButton() {
        WebElement continueButton = driver.findElement(continueButtonLocator);
        assertTrue(continueButton.isDisplayed(), "Кнопка 'Продолжить' должна отображаться");
        continueButton.click();
    }
}
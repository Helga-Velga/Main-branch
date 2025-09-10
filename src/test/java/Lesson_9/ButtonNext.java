package Lesson_9;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

public class ButtonNext {

    private WebDriver driver;
    private String baseUrl = "https://www.mts.by/";

    private final By phoneNumberLocator = By.id("connection-phone"); // //input[@id="connection-phone"]
    private final By amountLocator = By.id("connection-sum"); // //input[@id="connection-sum"]
    private final By emailLocator = By.id("connection-email"); // //input[@id="connection-email"]
    private final By continueButtonLocator = By.xpath("//*[@id='pay-connection']//button[text()='Продолжить']"); // //*[@id="pay-connection"]//button[text()='Продолжить']
    private final By servicesRadioLocator = By.xpath("//span[@class='select__now' and text()='Услуги связи']"); // //span[@class="select__now" and text()="Услуги связи"]
    private final By acceptCookiesButtonLocator = By.id("cookie-agree");

    private final String numberPhone = "297777777";
    private final String amount = "50";
    private final String email = "test@example.com";


    @BeforeEach
    public void setup() {
        System.setProperty("webdriver.chrome.driver", "src/main/resources/chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void testPaymentFormSubmission() {
        driver.get(baseUrl);

        try {
            WebElement acceptCookiesButton = driver.findElement(acceptCookiesButtonLocator);
            if(acceptCookiesButton.isDisplayed())
            {
                acceptCookiesButton.click();
            }

        } catch (NoSuchElementException e) {
            System.out.println("Окно с куки не найдено, продолжаем тест.");
        }

       try {
           WebElement servicesOption = driver.findElement(servicesRadioLocator);
           assertTrue(servicesOption.isDisplayed(), "'Услуги связи' должна отображаться");

           servicesOption.click();

       } catch (NoSuchElementException e) {
          fail("'Услуги связи' не найдено в выпадающем списке: " + e.getMessage());
       }

        WebElement phoneNumberField = driver.findElement(phoneNumberLocator);
        assertTrue(phoneNumberField.isDisplayed(), "Поле 'Номер телефона' должно отображаться");
        phoneNumberField.sendKeys(numberPhone);

        WebElement amountField = driver.findElement(amountLocator);
        assertTrue(amountField.isDisplayed(), "Поле 'Сумма' должно отображаться");
        amountField.sendKeys(amount);

        WebElement emailField = driver.findElement(emailLocator);
        assertTrue(emailField.isDisplayed(), "Поле 'Эл. почта' должно отображаться");
        emailField.sendKeys(email);
        WebElement continueButton = driver.findElement(continueButtonLocator);
        assertTrue(continueButton.isDisplayed(), "Кнопка 'Продолжить' должна отображаться");
        continueButton.click();
    }
    @AfterEach
     public void teardown() {
        if (driver != null) {
           driver.quit();
        }
    }
}
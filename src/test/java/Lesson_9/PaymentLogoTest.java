package Lesson_9;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PaymentLogoTest {
    private WebDriver driver;
    private String baseUrl = "https://www.mts.by/";

    @BeforeEach
    public void setup() {
        System.setProperty("webdriver.chrome.driver", "src/main/resources/chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void logosVisible() {
        driver.get(baseUrl);

        By paymentLogosContainerLocator = By.xpath("//ul[@class='partner-list']"); // //ul[@class="partner-list"]
        WebElement paymentLogosContainer = driver.findElement(paymentLogosContainerLocator);

        By paymentLogoLocator1 = By.xpath("//img[@alt='Visa']"); // //img[@alt='Visa']
        By paymentLogoLocator2 = By.xpath("//img[@alt='Verified By Visa']"); // //img[@alt='Verified By Visa']
        By paymentLogoLocator3 = By.xpath("//*[@id='pay-section']//img[@alt='MasterCard']"); // //*[@id="pay-section"]//img[@alt='MasterCard']
        By paymentLogoLocator4 = By.xpath("//img[@alt='MasterCard Secure Code']"); // //img[@alt="MasterCard Secure Code"]
        By paymentLogoLocator5 = By.xpath("//*[@id='pay-section']//img[@alt='Белкарт']"); // //*[@id='pay-section']//img[@alt='Белкарт']
     /*   By paymentLogoLocator6 = By.xpath("//*[@id='pay-section']//img[@alt='БелкартQA']"); // //для проверки выводы ошибки в консоль */

        List<WebElement> paymentLogos1 = driver.findElements(paymentLogoLocator1);
        List<WebElement> paymentLogos2 = driver.findElements(paymentLogoLocator2);
        List<WebElement> paymentLogos3 = driver.findElements(paymentLogoLocator3);
        List<WebElement> paymentLogos4 = driver.findElements(paymentLogoLocator4);
        List<WebElement> paymentLogos5 = driver.findElements(paymentLogoLocator5);
       /* List<WebElement> paymentLogos6 = driver.findElements(paymentLogoLocator6);*/

        assertTrue(paymentLogos1.size() > 0, "Должен быть логотип Visa");
        assertTrue(paymentLogos2.size() > 0, "Должен быть логотип Verified By Visa");
        assertTrue(paymentLogos3.size() > 0, "Должен быть логотип MasterCard");
        assertTrue(paymentLogos4.size() > 0, "Должен быть логотип MasterCard Secure Code");
        assertTrue(paymentLogos5.size() > 0, "Должен быть логотип Белкарт");
      /*  assertTrue(paymentLogos6.size() > 0, "Должен быть логотип QA");*/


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

        boolean verifiedByVisa = false;
        for (WebElement logo : paymentLogos2) {
            if (logo.getAttribute("alt") != null && logo.getAttribute("alt").equalsIgnoreCase("Verified By Visa") ||
                    logo.getAttribute("src") != null && logo.getAttribute("src").toLowerCase().contains("Verified By Visa")) {
                visaLogoFound = true;
                break;
            }
        }
        assertTrue(visaLogoFound, "Логотип Verified By Visa должен присутствовать");

        boolean MasterCard = false;
        for (WebElement logo : paymentLogos3) {
            if (logo.getAttribute("alt") != null && logo.getAttribute("alt").equalsIgnoreCase("MasterCard") ||
                    logo.getAttribute("src") != null && logo.getAttribute("src").toLowerCase().contains("MasterCard")) {
                visaLogoFound = true;
                break;
            }
        }
        assertTrue(visaLogoFound, "Логотип MasterCard должен присутствовать");

        boolean masterCardSecureCode = false;
        for (WebElement logo : paymentLogos4) {
            if (logo.getAttribute("alt") != null && logo.getAttribute("alt").equalsIgnoreCase("MasterCard Secure Code") ||
                    logo.getAttribute("src") != null && logo.getAttribute("src").toLowerCase().contains("MasterCard Secure Code")) {
                visaLogoFound = true;
                break;
            }
        }
        assertTrue(visaLogoFound, "Логотип MasterCard Secure Code должен присутствовать");

        boolean belCart = false;
        for (WebElement logo : paymentLogos5) {
            if (logo.getAttribute("alt") != null && logo.getAttribute("alt").equalsIgnoreCase("Белкарт") ||
                    logo.getAttribute("src") != null && logo.getAttribute("src").toLowerCase().contains("Белкарт")) {
                visaLogoFound = true;
                break;
            }
        }
        assertTrue(visaLogoFound, "Логотип Белкарт должен присутствовать");

       /* boolean belCartTwo = false;
        for (WebElement logo : paymentLogos6) {
            if (logo.getAttribute("alt") != null && logo.getAttribute("alt").equalsIgnoreCase("QA") ||
                    logo.getAttribute("src") != null && logo.getAttribute("src").toLowerCase().contains("QA")) {
                visaLogoFound = true;
                break;
            }
        }
        assertTrue(visaLogoFound, "Логотип Белкарт должен присутствовать");*/

    }

    @AfterEach
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
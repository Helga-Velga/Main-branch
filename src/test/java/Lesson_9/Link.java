package Lesson_9;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class Link {

    private ChromeDriver driver;
    private String baseUrl = "https://www.mts.by/"; //URL сайта
    private String expectedUrl = "https://www.mts.by/help/poryadok-oplaty-i-bezopasnost-internet-platezhey/"; //ожидаемый URL после клика
    @BeforeEach
    public void setup() {
        System.setProperty("webdriver.chrome.driver", "src/main/resources/chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void testLinkClick() {
        driver.get(baseUrl);
        By linkLocator = By.linkText("Подробнее о сервисе");

        WebElement link = driver.findElement(linkLocator);
        assertTrue(link.isDisplayed(), "Ссылка должна отображаться");
        link.click();

        String actualUrl = driver.getCurrentUrl();

        assertEquals(expectedUrl, actualUrl, "URL должен соответствовать ожидаемому");
    }

    @AfterEach
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
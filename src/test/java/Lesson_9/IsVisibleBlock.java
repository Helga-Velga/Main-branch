package Lesson_9;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

public class IsVisibleBlock {

    private WebDriver driver;
    private String baseUrl = "https://www.mts.by/";
    @BeforeEach
    public void setup() {
        System.setProperty("webdriver.chrome.driver", "src/main/resources/chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void testInformationBlockPresence() {
        driver.get(baseUrl);

        By informationBlockLocator = By.id("pay-section"); /*//div[@id="pay-section"]*/

        try {
            WebElement informationBlock = driver.findElement(informationBlockLocator);

            assertTrue(informationBlock.isDisplayed(), "Блок информации должен отображаться на странице");

         /*   String expectedText = "Онлайн пополнение без комиссии";
            String actualText = informationBlock.getText();
            assertEquals(expectedText, actualText, "Текст в блоке информации не соответствует ожидаемому");*/ //для пробы


        } catch (org.openqa.selenium.NoSuchElementException e) {
            fail("Блок информации не найден на странице: " + e.getMessage());
        }
    }

    @AfterEach
    public void teardown() {
        if (driver != null) {
            driver.quit(); // Закрывает браузер после завершения теста
        }
    }
}
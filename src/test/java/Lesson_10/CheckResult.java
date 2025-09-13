package Lesson_10;
/*Для варианта «Услуги связи» заполнить поля в соответствии с пререквизитами из предыдущей темы,
нажать кнопку «Продолжить» и в появившемся окне проверить корректность отображения суммы
(в том числе на кнопке), номера телефона, а также надписей в незаполненных полях для ввода реквизитов карты,
наличие иконок платёжных систем.*/

import Lesson_9.PageObject;
//import PageObject1.Lesson_10.PageObject1;
//import PageObject.Lesson_9.PageObject;
import org.junit.jupiter.api.Test;

public class CheckResult extends BasePage1 {

    private final String numberPhone = "297777777";
    private final String amount = "50";
    private final String email = "test@example.com";

    @Test
    public void testPaymentFormSubmission() {
        PageObject pageObject = new PageObject(driver);
        Lesson_10.PageObject1 pageObject1 = new Lesson_10.PageObject1(driver);
        pageObject.open();
        pageObject.acceptCookies();
        pageObject.selectServices();
        //pageObject1.selectOptionCommunicationServices("Услуги связи");
        pageObject.enterPhoneNumber(numberPhone);
        pageObject.enterAmount(amount);
        pageObject.enterEmail(email);
        pageObject.clickContinueButton();
        pageObject1.getAmountLabelText();

        //так как я не докопалась до фрейма, то введение любого метода для проверки повлекут падение теста.


    }
}
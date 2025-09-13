package Lesson_10;
//Проверить надписи в незаполненных полях каждого варианта оплаты услуг: услуги связи, домашний интернет, рассрочка, задолженность;


import org.junit.jupiter.api.Test;

public class Placeholders extends BasePage1 {

    @Test
    public void testCommunicationServicesLocator() {
        Lesson_10.PageObject1 pageObject1 = new Lesson_10.PageObject1(driver);
        pageObject1.open();
        pageObject1.acceptCookies();
        pageObject1.openDropdown();
        pageObject1.selectOptionCommunicationServices("Услуги связи");
    }
    @Test
    public void testHomeInternetLocator() {
        Lesson_10.PageObject1 pageObject1 = new Lesson_10.PageObject1(driver);
        pageObject1.open();
        pageObject1.acceptCookies();
        pageObject1.openDropdown();
        pageObject1.selectHomeInternetServices("Домашний интернет");
}
    @Test
    public void testInstallmentPlanLocator() {
        Lesson_10.PageObject1 pageObject1 = new Lesson_10.PageObject1(driver);
        pageObject1.open();
        pageObject1.acceptCookies();
        pageObject1.openDropdown();
        pageObject1.selectInstallmentPlanServices("Рассрочка");
}
    @Test
    public void testDebtLocator() {
        Lesson_10.PageObject1 pageObject1 = new Lesson_10.PageObject1(driver);
        pageObject1.open();
        pageObject1.acceptCookies();
        pageObject1.openDropdown();
        pageObject1.selectDebtServices("Задолженность");
    }
}
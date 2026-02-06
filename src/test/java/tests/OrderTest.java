package tests;

import io.github.bonigarcia.wdm.managers.FirefoxDriverManager;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;
import java.util.List;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.openqa.selenium.firefox.FirefoxDriver;
import pages.*;

public class OrderTest {

    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }

    @Test
    public void testOrderStatusCheck(){
        driver.get("https://qa-scooter.praktikum-services.ru/");
        HeaderPage objHeaderPage = new HeaderPage(driver);
        objHeaderPage.clickOrderStatusButton();
        objHeaderPage.waitOrderCheckFormLoad();
        objHeaderPage.setOrderNumberInput("321562323543");
        objHeaderPage.clickConfirmButton();
        OrderStatusPage objOrderStatusPage = new OrderStatusPage(driver);
        objOrderStatusPage.waitStatusPageToLoad();
        objOrderStatusPage.checkTrackNotFoundMessage();
    }

    @ParameterizedTest
    @MethodSource("orderTestData")
    public void testMakingOrderFromHeader(String name, String surname, String clientAdress,
                                          String metroStation, String phoneNumber,
                                          String date, String duration, String color, String comment){
        driver.get("https://qa-scooter.praktikum-services.ru/");
        HeaderPage objHeaderPage = new HeaderPage(driver);
        objHeaderPage.clickHeaderOrderButton();
        OrderPage objOrderPage = new OrderPage(driver);
        objOrderPage.waitOrderPageLoad("Для кого самокат");
        objOrderPage.setOrderInput("* Имя", name);
        objOrderPage.setOrderInput("* Фамилия", surname);
        objOrderPage.setOrderInput("* Адрес: куда привезти заказ", clientAdress);
        objOrderPage.setMetroStationInput(metroStation);
        objOrderPage.setOrderInput("* Телефон: на него позвонит курьер", phoneNumber);
        objOrderPage.clickOrderButton("Далее");
        objOrderPage.waitOrderPageLoad("Про аренду");
        objOrderPage.setStartDate(date);
        objOrderPage.setDurationDropdownInput(duration);
        objOrderPage.setColorCheckBox(color);
        objOrderPage.setOrderInput("Комментарий для курьера", comment);
        objOrderPage.clickOrderButton("Заказать");
        OrderConfirmPage objOrderConfirmPage = new OrderConfirmPage(driver);
        objOrderConfirmPage.waitConfirmOrderModal();
        objOrderConfirmPage.checkConfirmModalText("Хотите оформить заказ?");
        objOrderConfirmPage.clickConfirmButton("Да");
        objOrderConfirmPage.waitConfirmOrderModal();
        objOrderConfirmPage.checkConfirmModalText("Заказ оформлен");
    }

    @ParameterizedTest
    @MethodSource("orderTestData")
    public void testMakingOrderFromPage(String name, String surname, String clientAdress,
                                        String metroStation, String phoneNumber,
                                        String date, String duration, String color, String comment){
        driver.get("https://qa-scooter.praktikum-services.ru/");
        HomePage objHomePage = new HomePage(driver);
        objHomePage.clickOrderButton();
        OrderPage objOrderPage = new OrderPage(driver);
        objOrderPage.waitOrderPageLoad("Для кого самокат");
        objOrderPage.setOrderInput("* Имя", name);
        objOrderPage.setOrderInput("* Фамилия", surname);
        objOrderPage.setOrderInput("* Адрес: куда привезти заказ", clientAdress);
        objOrderPage.setMetroStationInput(metroStation);
        objOrderPage.setOrderInput("* Телефон: на него позвонит курьер", phoneNumber);
        objOrderPage.clickOrderButton("Далее");
        objOrderPage.waitOrderPageLoad("Про аренду");
        objOrderPage.setStartDate(date);
        objOrderPage.setDurationDropdownInput(duration);
        objOrderPage.setColorCheckBox(color);
        objOrderPage.setOrderInput("Комментарий для курьера", comment);
        objOrderPage.clickOrderButton("Заказать");
        OrderConfirmPage objOrderConfirmPage = new OrderConfirmPage(driver);
        objOrderConfirmPage.waitConfirmOrderModal();
        objOrderConfirmPage.checkConfirmModalText("Хотите оформить заказ?");
        objOrderConfirmPage.clickConfirmButton("Да");
        objOrderConfirmPage.waitConfirmOrderModal();
        objOrderConfirmPage.checkConfirmModalText("Заказ оформлен");
    }

    @AfterEach
    public void tearDown() {
        // Закрыть браузер
        driver.quit();
    }

    static Stream<Arguments> orderTestData() {
        return Stream.of(
//                Arguments.of("Иван", "Петров", "г. Москва, ул. Тверская, д.145", "Тверская", "89516523894", "08.03.2026", "трое суток", "чёрный жемчуг", "Позвоните когда подъедете"),
                Arguments.of("Елена", "Оглобля", "г.Железнодорожный, ул. Новая, д. 10", "Курская", "89634658273", "23.02.2026", "сутки", "серая безысходность", "")
        );
    }
}

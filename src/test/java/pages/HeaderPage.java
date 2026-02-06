package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HeaderPage {

    private WebDriver driver;
    //Лого Яндекса в заголовке
    private By yandexLogo= By.xpath("//div[@class = 'Header_Header__214zg']//a[@class = 'Header_LogoYandex__3TSOI']");
    //Лого Самоката в заголовке
    private By scooterLogo= By.xpath("//div[@class = 'Header_Header__214zg']//a[@class = 'Header_LogoScooter__3lsAR']");
    //Кнопка "Заказ" в заголовке
    private By headerOrderButton = By.xpath("//div[@class = 'Header_Nav__AGCXC']/button[@class = 'Button_Button__ra12g']");
    //Кнопка "Статус заказа" в заголовке
    private By orderStatusButton = By.xpath("//div[@class = 'Header_Nav__AGCXC']/button[@class = 'Header_Link__1TAG7']");
    //Поле ввода номера заказа в заголовке
    private By orderNumberInput = By.xpath("//div[@class = 'Header_SearchInput__3YRIQ']//input");
    //Кнопка "Go" в заголовке
    private By confirmButton = By.xpath("//div[@class = 'Header_SearchInput__3YRIQ']//button");

    public HeaderPage (WebDriver driver) {
        this.driver = driver;
    }

    public void clickScooterLogo(){
        driver.findElement(scooterLogo).click();
    }

    public void waitPageToReload() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(driver1 -> ((JavascriptExecutor) driver1)
                        .executeScript("return document.readyState").equals("complete"));
    }

    public void clickYandexLogo(){
        String originalHandle = driver.getWindowHandle();
        driver.findElement(yandexLogo).click();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.numberOfWindowsToBe(2));
        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(originalHandle)) {
                driver.switchTo().window(handle);  // Переключаемся на новую
            }
        }
    }

    public void clickOrderStatusButton(){
        driver.findElement(orderStatusButton).click();
    }

    public void clickHeaderOrderButton(){
        driver.findElement(headerOrderButton).click();
    }

    public void waitOrderCheckFormLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(orderNumberInput));
    }

    public void setOrderNumberInput(String orderNumber) {
        driver.findElement(orderNumberInput).sendKeys(orderNumber);
    }

    public void clickConfirmButton(){
        driver.findElement(confirmButton).click();
    }
}

package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderStatusPage {

    private WebDriver driver;
    //Сообщение о том что заказ не найден
    private By trackNotFound = By.xpath("//div[@class='Track_NotFound__6oaoY' and img]");

    public OrderStatusPage(WebDriver driver) {
        this.driver = driver;
    }

    public void waitStatusPageToLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(driver1 -> ((JavascriptExecutor) driver1)
                        .executeScript("return document.readyState").equals("complete"));
    }

    public void checkTrackNotFoundMessage() {
        driver.findElement(trackNotFound);
    }

}

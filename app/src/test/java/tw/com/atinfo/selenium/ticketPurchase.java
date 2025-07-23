package tw.com.atinfo.selenium;
import java.time.Duration;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;
public class ticketPurchase {

      public static void main(String[] args) {// 使用WebDriverManager自動管理ChromeDriver
        WebDriverManager.chromedriver().setup();

        // 配置Chrome選項
        ChromeOptions options = new ChromeOptions();
 
        // 初始化WebDriver
        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));

        try {
            // 打開搶票練習
            driver.get("https://ticket-training.onrender.com/");
            // 勾選我已閱讀並了解
            WebElement confirmRead = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("#confirmRead"))
            );    
            confirmRead.click();
            // 確定關閉視窗
            WebElement closeModal = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("#closeModal"))
            );         
            closeModal.click();  
            WebElement countdownInput = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("#countdownInput"))
            );         
            countdownInput.sendKeys("1");

            // 取得輸入的秒數
            int waitTime = Integer.parseInt(countdownInput.getAttribute("value")); 

            // 等待輸入的秒數
            Thread.sleep(waitTime * 1000);

             // 找到開始倒數
             WebElement startButton = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("#startButton"))
            );
            startButton.click(); 

            // 找到立即訂票按鈕並點選
            WebElement purchaseButton = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("#purchaseButton"))
            );
            purchaseButton.click();

            // 等待輸入的秒數
            // Thread.sleep(waitTime * 1000);
           
            // 找到立即訂購並點選
            WebElement purchaseButtonNow = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.cssSelector("#purchaseSection > table > tbody > tr > td:nth-child(4) > a > button")
                )
            );
            purchaseButtonNow.click();

            // 找到座位並點選
            WebElement seat = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.cssSelector("body > div.seat-selection-container > div.seat-options > div.seat-categories > div:nth-child(7) > div:nth-child(13)")
                )
            );
            seat.click();

            // 選擇票數
            WebElement quantityDropdown = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector("body > div.ticket-selection > form > table > tbody > tr > td:nth-child(2) > select")
                )
            );
            Select select = new Select(quantityDropdown);
            select.selectByIndex(4); // 選擇第5個選項（索引從0開始）

           

            // 詳閱說明書
            WebElement checkbox = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.cssSelector("#terms-checkbox")
                )
            );
            checkbox.click();        
            
             // 停10秒手動輸入驗證碼 
            Thread.sleep(waitTime * 10000);

            // 提交表單
            WebElement submitButton = driver.findElement(By.id("submit-button"));
            submitButton.click();

            // 等待頁面結果
            wait.until(ExpectedConditions.or(
                ExpectedConditions.urlContains("success"),
                ExpectedConditions.presenceOfElementLocated(By.id("error-message"))
                
            ));

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 關閉瀏覽器和掃描器
            driver.quit();
        }
    }
}
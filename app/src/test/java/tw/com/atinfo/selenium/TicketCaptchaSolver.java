package tw.com.atinfo.selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.File;
import java.time.Duration;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;

import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;

public class TicketCaptchaSolver {
    private WebDriver driver;
    private Tesseract tesseract;

    public TicketCaptchaSolver() {
        // 初始化WebDriver
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);

        // 初始化Tesseract OCR
        tesseract = new Tesseract();
        tesseract.setDatapath("/path/to/tessdata"); // 設定Tesseract資料路徑
    }

    // 增加返回類型
    public String solveCaptcha(String url) {
        try {
            // 打開網站
            driver.get(url);

            // 等待驗證碼圖片載入
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement captchaImage = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.id("captcha-image"))
            );

            // 截取驗證碼圖片
            File captchaFile = captureElementScreenshot(captchaImage);

            // 使用Tesseract識別驗證碼
            String captchaText = recognizeCaptcha(captchaFile);

            // 找到驗證碼輸入框並輸入
            WebElement captchaInput = driver.findElement(By.id("captcha-input"));
            captchaInput.sendKeys(captchaText);

            // 提交表單
            WebElement submitButton = driver.findElement(By.id("submit-button"));
            submitButton.click();

            return captchaText;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private File captureElementScreenshot(WebElement element) {
        try {
            File screenshot = new File("captcha.png");
            BufferedImage fullImg = ImageIO.read(new File(element.getScreenshotAs(OutputType.FILE).getPath()));
            ImageIO.write(fullImg, "png", screenshot);
            return screenshot;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private String recognizeCaptcha(File captchaFile) {
        try {
            // 使用Tesseract進行OCR識別
            String result = tesseract.doOCR(captchaFile);
            return result.trim();
        } catch (TesseractException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void close() {
        if (driver != null) {
            driver.quit();
        }
    }

    public static void main(String[] args) {
        TicketCaptchaSolver solver = new TicketCaptchaSolver();
        try {
            String captchaResult = solver.solveCaptcha("https://ticket-training.onrender.com/checking?seat=%E9%BB%831A-1%E5%8D%80&price=2800&color=%23be75fa");
            System.out.println("驗證碼識別結果: " + captchaResult);
        } finally {
            solver.close();
        }
    }
}
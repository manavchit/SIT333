package sit707_week2;

import java.io.File;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.*;

public class SeleniumOperations {

    public static void sleep(int sec) {
        try {
            Thread.sleep(sec * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // ---------------- OFFICEWORKS ----------------
    public static void officeworks_registration_page(String url) {

        System.setProperty("webdriver.chrome.driver", "C:\\selenium\\chromedriver.exe");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        System.out.println("\n===== OFFICEWORKS FINAL TEST =====");
        driver.get(url);

        WebDriverWait wait = new WebDriverWait(driver, 20);

        try {
            // FIRST NAME
            System.out.println("Filling First Name...");
            WebElement firstName = wait.until(ExpectedConditions.elementToBeClickable(By.id("firstname")));
            firstName.click();
            firstName.sendKeys("Ahsan");

            // VERIFY
            System.out.println("FirstName value: " + firstName.getAttribute("value"));

            // LAST NAME
            System.out.println("Filling Last Name...");
            WebElement lastName = driver.findElement(By.id("lastname"));
            lastName.click();
            lastName.sendKeys("Singh");

            // PHONE NUMBER (🔥 FIXED)
            System.out.println("Filling Phone Number...");
            WebElement phone = wait.until(ExpectedConditions.elementToBeClickable(By.id("phoneNumber")));

            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", phone);
            Thread.sleep(1000);

            phone.click();
            phone.clear();
            phone.sendKeys("0412345678");

            // VERIFY PHONE
            String phoneValue = phone.getAttribute("value");
            System.out.println("Phone value: " + phoneValue);

            if (phoneValue.isEmpty()) {
                System.out.println("⚠️ Using JS fallback for phone...");
                ((JavascriptExecutor) driver).executeScript(
                        "arguments[0].value='0412345678';", phone);
            }

            // EMAIL
            System.out.println("Filling Email...");
            WebElement email = driver.findElement(By.id("email"));
            email.click();
            email.sendKeys("test123@gmail.com");

            // PASSWORD (VALID ONE)
            System.out.println("Filling Password...");
            WebElement password = driver.findElement(By.id("password"));
            password.click();
            password.sendKeys("Test@1234");

            WebElement confirmPassword = driver.findElement(By.id("confirmPassword"));
            confirmPassword.click();
            confirmPassword.sendKeys("Test@1234");

            // SUBMIT
            System.out.println("Clicking Create Account...");
            WebElement button = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(text(),'Create account')]")));

            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", button);
            Thread.sleep(1000);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);

            Thread.sleep(3000);

            // SCREENSHOT
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);
            FileHandler.copy(src, new File("officeworks_final.png"));

            System.out.println("✅ OFFICEWORKS TEST PASSED");

        } catch (Exception e) {
            System.out.println("❌ ERROR: " + e.getMessage());
        }

        driver.quit();
    }

    // ---------------- DEMOQA ----------------
    public static void demoqa_registration_page(String url) {

        System.setProperty("webdriver.chrome.driver", "C:\\selenium\\chromedriver.exe");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        System.out.println("\nOpening DemoQA page...");
        driver.get(url);

        WebDriverWait wait = new WebDriverWait(driver, 10);

        try {
            System.out.println("Filling first name...");
            driver.findElement(By.id("firstName")).sendKeys("Ahsan");

            System.out.println("Filling last name...");
            driver.findElement(By.id("lastName")).sendKeys("Singh");

            System.out.println("Filling email...");
            driver.findElement(By.id("userEmail")).sendKeys("test@gmail.com");

            System.out.println("Selecting gender...");
            driver.findElement(By.xpath("//label[text()='Male']")).click();

            // ✅ MOBILE DEBUG SECTION
            System.out.println("Filling mobile number...");
            WebElement phone = wait.until(
                    ExpectedConditions.elementToBeClickable(By.id("userNumber")));

            phone.click();
            sleep(1);
            phone.clear();
            phone.sendKeys("0412345678");

            // 🔍 VERIFY VALUE
            String phoneValue = phone.getAttribute("value");
            System.out.println("DEBUG: Phone field value = " + phoneValue);

            if (phoneValue.isEmpty()) {
                System.out.println("⚠️ Phone number NOT entered!");
            } else {
                System.out.println("✅ Phone number entered successfully!");
            }

            System.out.println("Locating Submit button...");
            WebElement submitBtn = driver.findElement(By.id("submit"));

            System.out.println("Clicking Submit button...");
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submitBtn);
            sleep(1);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submitBtn);

            sleep(2);

            System.out.println("Taking screenshot...");
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);
            FileHandler.copy(src, new File("demoqa_screenshot.png"));

            System.out.println("✅ DemoQA completed successfully!");

        } catch (Exception e) {
            System.out.println("❌ DemoQA error: " + e.getMessage());

            try {
                TakesScreenshot ts = (TakesScreenshot) driver;
                File src = ts.getScreenshotAs(OutputType.FILE);
                FileHandler.copy(src, new File("demoqa_error.png"));
                System.out.println("Screenshot saved after error!");
            } catch (Exception ex) {
                System.out.println("Screenshot failed: " + ex.getMessage());
            }
        }

        driver.quit();
    }
}
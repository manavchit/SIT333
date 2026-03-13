package SIT333;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Main {

    public static void main(String[] args) {

        // Set the path of chromedriver.exe
        System.setProperty("webdriver.chrome.driver", "C:\\selenium\\chromedriver.exe");

        // Create WebDriver object
        WebDriver driver = new ChromeDriver();

        // Print driver information
        System.out.println(driver);

        // Open Google website
        driver.get("https://www.google.com");

        try {
            // Wait for 5 seconds so browser stays open
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Close the browser
        driver.close();
    }
}
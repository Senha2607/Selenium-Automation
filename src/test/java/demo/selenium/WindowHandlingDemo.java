package demo.selenium;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class WindowHandlingDemo {
	
    public static void main(String[] args) {

        // 1. Launch browser
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // 2. Open dummy site
        driver.get("https://www.w3schools.com/jsref/tryit.asp?filename=tryjsref_win_open");

        // 3. Switch to iframe where button exists
        driver.switchTo().frame("iframeResult");

        // 4. Click button which opens a NEW WINDOW
        driver.findElement(By.tagName("button")).click();

        // 5. Store parent window
        String parentWindow = driver.getWindowHandle();

        // 6. Get all windows
        Set<String> allWindows = driver.getWindowHandles();

        // 7. Switch to child window
        for (String w : allWindows) {
            if (!w.equals(parentWindow)) {
                driver.switchTo().window(w);
                break;
            }
        }

        // 8. Perform action on child
        System.out.println("Child window title: " + driver.getTitle());

        // 9. Close child window
        driver.close();

        // 10. Switch back to parent
        driver.switchTo().window(parentWindow);
        System.out.println("Parent window title: " + driver.getTitle());

        // End
        driver.quit();
    }
}

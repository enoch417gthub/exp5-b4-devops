import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AdditionTest {

    @Test
    public void testAddition() throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("file:///M:/exp5-Helloworld-webapp/src/main/webapp/addition.html");

        driver.findElement(By.id("num1")).sendKeys("5");
        driver.findElement(By.id("num2")).sendKeys("7");

        driver.findElement(By.tagName("button")).click();

        Thread.sleep(3000);

        String result = driver.findElement(By.id("result")).getText();
        System.out.println(result);

        driver.quit();
    }
}
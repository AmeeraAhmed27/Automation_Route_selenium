import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class TestBased {

    private static WebDriver driver;

    private static final By input = By.linkText("Inputs");

    private static final By input2 = By.xpath("//alcontains[text(), 'Inputs')]");

    static void main(String[] args) {

        driver = new ChromeDriver();

        driver.manage().window().maximize();
//driver. manage() .window(). fullscreen() ;
//driver. manage() window() .setSize(new Dimension(430, 932)) ;
// Navigate to URL
        driver.get("https://the-internet.herokuapp.com/");
        String title = driver.getTitle(); // The Internet
        System.out.println(title);

        List<WebElement> links = driver.findElements(By.tagName("a"));

        System.out.println("Number os links: " + links.size());

        WebElement hoverLink = driver.findElement(By.linkText("Hovers"));
        hoverLink.click();
        driver.quit();
        //driver.close();

    }
}
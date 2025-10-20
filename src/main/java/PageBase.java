import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PageBase {
    WebDriver driver;

    public PageBase (WebDriver driver)
    {
        this.driver=driver;
    }

    public void Clicking(WebElement element)
    {
        element.click();
    }

    public void fillData(WebElement element ,String data)
    {
        element.sendKeys(data);
    }

}

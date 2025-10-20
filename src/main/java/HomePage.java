import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage extends PageBase{
    public HomePage(WebDriver driver) {
        super(driver);
    }

    //Locators Part
    protected By AutomationExcLocator = By.xpath("//*[@id=\"slider-carousel\"]/div/div[1]/div[1]/h1/span");
    protected WebElement AutomationExcElement;
    protected By SignupLoginLocator = By.xpath("//a[@href='/login']");
    protected WebElement SignupLoginElement ;
    protected By loggedinLocator = By.xpath("//*[@id=\"header\"]/div/div/div/div[2]/div/ul/li[10]/a");
    protected WebElement loggedinElement ;
    protected By deleteaccLocator = By.xpath("//a[@href='/delete_account']");
    protected WebElement deleteaccElement ;
    protected By accdeletedLocator = By.xpath("//*[@id=\"form\"]/div/div/div/h2/b");   //Assertion
    protected WebElement accdeletedElement ;   //Assertion
    protected By contbuttonLocator = By.xpath("//a[@data-qa='continue-button']");
    protected WebElement contbuttonElement ;

    //Methods Part
    public SignupLoginPage clickonsignuploginPage()
    {
        SignupLoginElement = driver.findElement(SignupLoginLocator);
        Clicking(SignupLoginElement);
        return new SignupLoginPage(driver);
    }
    public void deleteaccField()
    {
        deleteaccElement = driver.findElement(deleteaccLocator);
        Clicking(deleteaccElement);
    }
    public void contField()
    {
        contbuttonElement = driver.findElement(contbuttonLocator);
        Clicking(contbuttonElement);
    }

    //Assertions Part
    public String ActualautoExc()
    {
     AutomationExcElement = driver.findElement(AutomationExcLocator);
     String Actual = AutomationExcElement.getText() ;
     return Actual ;
    }
    public String ExpectedautoExc()
    {
        String Expected = "Automation";
        return Expected;
    }
    public String Actualloggedin()
    {
        loggedinElement = driver.findElement(loggedinLocator);
        String Actual = loggedinElement.getText();
        return Actual ;
    }
    public String Expectedloggedin()
    {
        String Expected = "Logged in as youssef";
        return Expected ;
    }
    public String ActualaccDeleted()
    {
        accdeletedElement = driver.findElement(accdeletedLocator);
        String Actual = accdeletedElement.getText();
        return Actual ;
    }
    public String ExpectedaccDeleted()
    {
        String Excpected = "ACCOUNT DELETED!" ;
        return Excpected ;
    }

}

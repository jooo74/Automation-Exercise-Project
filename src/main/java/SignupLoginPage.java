import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class SignupLoginPage extends PageBase {

    public SignupLoginPage(WebDriver driver) {
        super(driver);
    }

    //Locators Part
    protected By titleLocator = By.xpath("(//div[@class='radio'])[1]");
    protected WebElement titleElement ;
    protected By NewUserSignupLocator = By.xpath("//*[@id=\"form\"]/div/div/div[3]/div/h2"); //Assertion
    protected WebElement NewUserSignupElment ;  //Assertion
    protected By nameLocator = By.xpath("//input[@type='text']");
    protected WebElement nameElement ;
    protected By emailLocator = By.xpath("(//input[@type='email'])[2]");
    protected WebElement emailElement ;
    protected By clickLocator = By.xpath("(//button[@type='submit'])[2]");
    protected WebElement clickElement ;
    protected By enteraccountinfoLocator = By.xpath("(//h2[@class='title text-center'])[1]");  //Assertion
    protected WebElement enteraccountinfoElement ;   //Assertion
    protected By passwordLocator = By.xpath("//input[@type='password']");
    protected WebElement passwordElement ;
    protected By dayLocator = By.name("days");
    protected WebElement dayElement ;
    protected By monthLocator = By.name("months");
    protected WebElement monthElement ;
    protected By yearLocator = By.name("years");
    protected WebElement yearElement ;
    protected By box1Locator = By.name("newsletter");
    protected WebElement box1Element ;
    protected By box2Locator = By.name("optin");
    protected WebElement box2Element ;
    protected By firstnameLocator = By.name("first_name");
    protected WebElement firstnameElement ;
    protected By lastnameLocator = By.name("last_name");
    protected WebElement lastnameElement ;
    protected  By companyLocator = By.name("company");
    protected WebElement companyElement ;
    protected By address1Locator = By.name("address1");
    protected WebElement address1Element ;
    protected By countryLocator = By.name("country");
    protected WebElement countryElement ;
    protected By stateLocator = By.xpath("//input[@id='state']");
    protected WebElement stateElement ;
    protected By cityLocator = By.xpath("//input[@id='city']");
    protected WebElement cityElement ;
    protected By zipcodeLocator = By.xpath("//input[@id='zipcode']");
    protected WebElement zipcodeElement ;
    protected By mobilenumberLocator = By.xpath("//input[@id='mobile_number']");
    protected WebElement mobilenumberElement ;
    protected By createaccLocator = By.xpath("(//button[@type='submit'])[1]");
    protected WebElement createaccElement ;
    protected By accCreatedLocator = By.xpath("//*[@id=\"form\"]/div/div/div/h2/b"); //Assertions
    protected WebElement accCreatedElement ;  //Asertion
    protected By continueLocator = By.xpath("//a[@data-qa='continue-button']");
    protected WebElement continueElement ;
    protected  By logintoyouraccLocator = By.xpath("//*[@id=\"form\"]/div/div/div[1]/div/h2");
    protected WebElement logintoyouraccElement ;
    protected By loginbyemailLocator = By.xpath("(//input[@type='email'])[1]");
    protected WebElement loginbyemailElement ;
    protected By loginbypasswordLocator = By.xpath("(//input[@type='password'])[1]");
    protected WebElement loginbypasswordElement ;
    protected By loginbuttonLocator = By.xpath("(//button[@data-qa='login-button'])[1]");
    protected WebElement loginbuttonElement ;

    //Methods Part
   public void fillName(String name)
   {
       nameElement = driver.findElement(nameLocator);
       fillData(nameElement,name);
   }
   public void fillEmail(String email)
   {
       emailElement = driver.findElement(emailLocator);
       fillData(emailElement,email);
   }
   public void signupClick()
   {
       clickElement = driver.findElement(clickLocator);
       Clicking(clickElement);
   }
   public void titlebox()
   {
       titleElement = driver.findElement(titleLocator);
       Clicking(titleElement);
   }
   public void passwordfield(String password)
   {
       passwordElement = driver.findElement(passwordLocator);
       fillData(passwordElement,password);
   }
   public void dayfield()
   {
       dayElement = driver.findElement(dayLocator);
       Select select = new Select(dayElement);
       select.selectByValue("7");
   }
   public void monthField()
   {
       monthElement = driver.findElement(monthLocator);
       Select select = new Select(monthElement);
       select.selectByValue("4");
   }
   public void yearField()
   {
       yearElement = driver.findElement(yearLocator);
       Select select = new Select(yearElement);
       select.selectByValue("1998");
   }
   public void box1Field()
   {
       box1Element = driver.findElement(box1Locator);
       Clicking(box1Element);
   }
   public void box2Field()
   {
       box2Element = driver.findElement(box2Locator);
       Clicking(box2Element);
   }
   public void firstnameField(String firstname)
   {
       firstnameElement = driver.findElement(firstnameLocator);
       fillData(firstnameElement,firstname);
   }
   public void lastnameField(String lastname)
   {
       lastnameElement = driver.findElement(lastnameLocator);
       fillData(lastnameElement,lastname);
   }
   public void companyField(String companyname)
   {
       companyElement = driver.findElement(companyLocator);
       fillData(companyElement,companyname);
   }
   public void addressField(String address)
   {
       address1Element = driver.findElement(address1Locator);
       fillData(address1Element,address);
   }
   public void countryField()
   {
       countryElement = driver.findElement(countryLocator);
       Select select =new Select(countryElement);
       select.selectByValue("Canada");
   }
   public void stateField(String state)
   {
       stateElement = driver.findElement(stateLocator);
       fillData(stateElement,state);
   }
   public void cityField(String city)
   {
       cityElement = driver.findElement(cityLocator);
       fillData(cityElement,city);
   }
   public void zipcodeField(String zipcode)
   {
       zipcodeElement = driver.findElement(zipcodeLocator);
       fillData(zipcodeElement,zipcode);
   }
   public void mobilenumberField(String mobilenumber)
   {
       mobilenumberElement = driver.findElement(mobilenumberLocator);
       fillData(mobilenumberElement,mobilenumber);
   }
   public void createaccField()
   {
       createaccElement = driver.findElement(createaccLocator);
       Clicking(createaccElement);
   }
   public HomePage continueField()
   {
       continueElement =driver.findElement(continueLocator);
       Clicking(continueElement);
       return new HomePage(driver);
   }
   public void loginbyemailField(String emailaddress)
   {
       loginbyemailElement = driver.findElement(loginbyemailLocator);
       fillData(loginbyemailElement,emailaddress);
   }
   public void loginbypasswordField(String password)
   {
       loginbypasswordElement = driver.findElement(loginbypasswordLocator);
       fillData(loginbypasswordElement,password);
   }
   public HomePage loginbuttonField()
   {
       loginbuttonElement =driver.findElement(loginbuttonLocator);
       Clicking(loginbuttonElement);
       return new HomePage(driver);
   }

    //Assertions Part
    public String ActualNewUserSignup()
    {
        NewUserSignupElment = driver.findElement(NewUserSignupLocator);
        String Actual = NewUserSignupElment.getText();
        return Actual;
    }
    public String ExpectedNewUserSignup()
    {
        String Expected = "New User Signup!" ;
        return Expected ;
    }
    public String Actualenteraccountinfo ()
    {
        enteraccountinfoElement = driver.findElement(enteraccountinfoLocator);
       String Actual = enteraccountinfoElement.getText();
       return Actual ;
    }
    public String Expectedenteraccountinfo ()
    {
        String Expected = "ENTER ACCOUNT INFORMATION" ;
        return Expected;
    }
    public String ActualaccCreated ()
    {
        accCreatedElement = driver.findElement(accCreatedLocator);
        String Actual = accCreatedElement.getText();
        return Actual ;
    }
    public String ExpectedaccCreated ()
    {
        String Expexted = "ACCOUNT CREATED!";
        return Expexted ;
    }
    public String Actuallogintoyouracc ()
    {
        logintoyouraccElement = driver.findElement(logintoyouraccLocator);
        String Actual = logintoyouraccElement.getText();
        return Actual ;
    }
    public String Expectedlogintoyouracc ()
    {
        String Expected = "Login to your account";
        return  Expected ;
    }

}

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class HomePageTest extends PageBaseTest{
    HomePage homePage ;
    SignupLoginPage signupLoginPage ;
    SoftAssert softAssert = new SoftAssert();

    @Test(priority = 1)
    public void TestCase1() throws InterruptedException {
        homePage = new HomePage(driver);
        Thread.sleep(2000);
        String Actual_verify_homepage = homePage.ActualautoExc();
        String Expected_verify_homepage = homePage.ExpectedautoExc();
        softAssert.assertEquals(Actual_verify_homepage,Expected_verify_homepage,"Verify home page visibility");

        signupLoginPage = homePage.clickonsignuploginPage();
        Thread.sleep(3000);
        String Actual_verify_NewUser = signupLoginPage.ActualNewUserSignup();
        String Expected_verify_NewUser = signupLoginPage.ExpectedNewUserSignup();
        softAssert.assertEquals(Actual_verify_NewUser,Expected_verify_NewUser,"Verify New User Message");

        signupLoginPage.fillName("youssef");
        signupLoginPage.fillEmail("elkingyosssef80@gmail.com");
        Thread.sleep(1000);
        signupLoginPage.signupClick();
        Thread.sleep(2000);
        String Actual_verify_enterAcc = signupLoginPage.Actualenteraccountinfo();
        String Expected_verify_enterAcc = signupLoginPage.Expectedenteraccountinfo();
        softAssert.assertEquals(Actual_verify_enterAcc,Expected_verify_enterAcc,"Verify EnterAccount");

        signupLoginPage.titlebox();
        signupLoginPage.passwordfield("01006216258Ym!");
        signupLoginPage.dayfield();
        signupLoginPage.monthField();
        signupLoginPage.yearField();
        signupLoginPage.box1Field();
        signupLoginPage.box2Field();
        signupLoginPage.firstnameField("Youssef");
        signupLoginPage.lastnameField("Medhat");
        signupLoginPage.companyField("Huawei");
        signupLoginPage.addressField("الحلمية الجديدة");
        signupLoginPage.countryField();
        signupLoginPage.stateField("أعزب");
        signupLoginPage.cityField("Cairo");
        signupLoginPage.zipcodeField("11617");
        signupLoginPage.mobilenumberField("01063085299");
        signupLoginPage.createaccField();
        Thread.sleep(4000);

        String Actual_verify_accCreated = signupLoginPage.ActualaccCreated();
        String Expected_verify_accCreated = signupLoginPage.ExpectedaccCreated();
        softAssert.assertEquals(Actual_verify_accCreated,Expected_verify_accCreated,"Verify Account Created");

        homePage = signupLoginPage.continueField();
        String Actual_verify_loggedin = homePage.Actualloggedin();
        String Expected_verify_loggedin = homePage.Expectedloggedin();
        softAssert.assertEquals(Actual_verify_loggedin,Expected_verify_loggedin, "Verify Logged in");

        /*
        homePage.deleteaccField();
        Thread.sleep(3000);
        String Actual_verify_accdeleted = homePage.ActualaccDeleted();
        String Expected_verify_accdeleted = homePage.ExpectedaccDeleted();
        softAssert.assertEquals(Actual_verify_accdeleted,Expected_verify_accdeleted,"Verify Account Deleted");
        Thread.sleep(4000);

        homePage.contField();
        */
        softAssert.assertAll();
    }

}

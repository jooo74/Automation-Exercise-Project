import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SignupLoginTest extends PageBaseTest {
    HomePage homePage;
    SignupLoginPage signupLoginPage ;
    SoftAssert softAssert = new SoftAssert();

    @Test(priority = 2)
    public void TestCase2() throws InterruptedException {
        homePage = new HomePage(driver);
        Thread.sleep(2000);
        String Actual_Verify_homepage = homePage.ActualautoExc();
        String Expected_Verify_homepage = homePage.ExpectedautoExc();
        softAssert.assertEquals(Actual_Verify_homepage,Expected_Verify_homepage,"Verify Home Page visibility");

        signupLoginPage = homePage.clickonsignuploginPage();
        Thread.sleep(3000);
        String Actual_Verify_logintoyouracc = signupLoginPage.Actuallogintoyouracc();
        String Expected_Verify_logintoyouracc = signupLoginPage.Expectedlogintoyouracc();
        softAssert.assertEquals(Actual_Verify_logintoyouracc,Expected_Verify_logintoyouracc,"Verify Login to your Account visibility");

        signupLoginPage.loginbyemailField("elkingyosssef80@gmail.com");
        signupLoginPage.loginbypasswordField("01006216258Ym!");
        homePage = signupLoginPage.loginbuttonField();
        Thread.sleep(3000);
        String Actual_verify_loggedin = homePage.Actualloggedin();
        String Expected_verify_loggedin = homePage.Expectedloggedin();
        softAssert.assertEquals(Actual_verify_loggedin,Expected_verify_loggedin,"Verify Logged in Successfully");

        homePage.deleteaccField();
        Thread.sleep(3000);
        String Actual_verify_accdeleted = homePage.ActualaccDeleted();
        String Expected_verify_accdeleted = homePage.ExpectedaccDeleted();
        softAssert.assertEquals(Actual_verify_accdeleted,Expected_verify_accdeleted,"Verify Account Deleted");
        Thread.sleep(4000);

        softAssert.assertAll();
    }


}

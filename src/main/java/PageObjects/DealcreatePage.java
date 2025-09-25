

package PageObjects;

import configuration.Config;
import io.cucumber.java.et.Ja;
import org.openqa.selenium.*;
        import org.openqa.selenium.devtools.v85.page.Page;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


import javax.security.auth.x500.X500Principal;
import java.nio.channels.ScatteringByteChannel;
import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.UUID;


public class DealcreatePage {

    WebDriver driver = Config.getDriver();
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(25));

    @FindBy(xpath = "//input[@placeholder='Email ID']")
    WebElement emailfield;

    @FindBy(xpath = "//input[@placeholder='Password']")
    WebElement pswdfield;

    @FindBy(xpath = "//input[@value='Sign In']")
    WebElement submitclick;

    @FindBy(xpath = "//i[@class='icon-user-2 font-lg']")
    WebElement profile;

    @FindBy(xpath = "//i[@class=' icon-autorenew font-xxxl']")
    WebElement impersonate;

    @FindBy(xpath = "//input[@placeholder=\"Enter the user's email address and submit\"]")
    WebElement imperonate_email;

    @FindBy(xpath ="//input[@value='Submit']")
    WebElement submit_imp;

    @FindBy(xpath = "//li[contains(@data-name,'Create Deal')]//span[2]")
    WebElement createdeal;

    @FindBy(xpath = "//input[@placeholder='Type a deal name']")
    WebElement dealname;

    @FindBy(xpath = "//div[6]//button[1]")
    WebElement findarranger;

    @FindBy(xpath = "//input[@placeholder='Find']")
    WebElement find;

    @FindBy(xpath = "//button[@data-email='sana@vizru.com']")
    WebElement dataemail;

    @FindBy(xpath = "//div[10]//button[1]")
    WebElement findsecfo;

    @FindBy(xpath = "//input[@placeholder='Find']")
    WebElement findfo;

    @FindBy(xpath = "//button[@data-email='vishnu@vizru.com']")
    WebElement dataemailfo;

    @FindBy(xpath = "//input[@name='FacilityAgentRoleFlag']")
    WebElement facilityrole;

    @FindBy(xpath = "//body//section//div[@data-content-type='htmlcard']//div//div//div//div//div//div[2]//div[1]//button[1]")
    WebElement createnewdeal;

    @FindBy(xpath = "//div[@data-name='Add Borrower']//div//a")
    WebElement addborrower;

    @FindBy(xpath = "//input[@placeholder='Find']")
    WebElement findborrower;

    @FindBy(xpath = "//button[@data-borroweremail='lini@shenga.com']")
    WebElement borroweremail;

    @FindBy(xpath = "//div[@data-content-type='htmlcard']//div[2]//button[1]")
    WebElement nextbtn;

    @FindBy(xpath = "//body//section//div[@data-content-type='htmlcard']//div//div//div//div//div[2]//span[1]//div[1]//div[1]//button[1]")
    WebElement producttype;

    @FindBy(xpath = "//input[@value='3rd Party Mandate']")
    WebElement partymandate;

    @FindBy(xpath = "//body//section//div[@data-content-type='htmlcard']//div//div//div//div//div[2]//span[2]//div[1]//div[1]//button[1]")
    WebElement jurisdiction;

    @FindBy(xpath ="//input[@value='SA']")
    WebElement sa;

    @FindBy(xpath ="//span[3]//div[1]//div[1]//button[1]")
    WebElement currency;

    @FindBy(xpath ="//span[3]//div[1]//div[1]//button[1]")
    WebElement ZAR;

    @FindBy(xpath = "//input[@placeholder='e.g., 5']")
    WebElement exchangerate;

    @FindBy(xpath ="//div[4]//span[1]//div[1]//div[1]//button[1]")
    WebElement sophistication;

    @FindBy(xpath="//input[@value='Yes']")
    WebElement selectYes;

    @FindBy(xpath = "//div[4]//span[2]//div[1]//div[1]//button[1]")
    WebElement dealsize;

    @FindBy(xpath = "(//input[@value='1-2 bn'])[1]")
    WebElement sizebn;

    @FindBy(xpath = "//input[contains(@name,'tenor')]")
    WebElement tenor;

    @FindBy(xpath = "//a[normalize-space()='Lender Info']")
    WebElement lenderinfo;

    @FindBy(xpath ="//body/section/div/div/div/div/div/div/div/ul/li/div/div[@data-content-type='htmlcard']/div/div/div/div/div[@role='tabpanel']/div/div[@data-content-type='htmlcard']/div/div/div/div/div/div/span[@dir='ltr']/span/span[1]" )
    WebElement lendertype;

    @FindBy(xpath = "//span[@dir='ltr']//li[2]")
    WebElement ltype;

    @FindBy(xpath ="//input[@placeholder='0']" )
    WebElement noflender;

    @FindBy(xpath = "//body/section/div/div/div/div/div/div/div/ul/li/div/div[@data-content-type='htmlcard']/div/div/div/div/div[@role='tabpanel']/div/div[@data-content-type='htmlcard']/div/div/div/div/div/div/div/button[2]")
    WebElement addlender;

    @FindBy(xpath = "//a[normalize-space()='Facility Info']")
    WebElement facilityinfo;

    @FindBy(xpath = "//body[1]/section[1]/div[2]/div[2]/div[2]/div[2]/div[1]/div[1]/div[1]/ul[1]/li[2]/div[1]/div[2]/div[1]/div[1]/div[1]/div[2]/div[3]/div[1]/div[2]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/span[1]/span[1]/span[1]")
    WebElement facilities;

    @FindBy(xpath = "//span[@dir='ltr']//li[2]")
    WebElement selectfacility;

    @FindBy(xpath ="//body[1]/section[1]/div[2]/div[2]/div[2]/div[2]/div[1]/div[1]/div[1]/ul[1]/li[2]/div[1]/div[2]/div[1]/div[1]/div[1]/div[2]/div[3]/div[1]/div[2]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/span[1]/span[1]/span[1]")
    WebElement dealstructures;

    @FindBy(xpath = "//span[@dir='ltr']//li[3]")
    WebElement termloans;

    @FindBy(xpath = "//body[1]/section[1]/div[2]/div[2]/div[2]/div[2]/div[1]/div[1]/div[1]/ul[1]/li[2]/div[1]/div[2]/div[1]/div[1]/div[1]/div[2]/div[3]/div[1]/div[2]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[3]/div[1]/span[1]/span[1]/span[1]")
    WebElement repaymentprofile;

    @FindBy(xpath = "//span[@dir='ltr']//li[5]")
    WebElement monthly;

    @FindBy(xpath = "//input[@name='numberofdrawdowns']")
    WebElement nofdrawdons;

    @FindBy(xpath = "//body[1]/section[1]/div[2]/div[2]/div[2]/div[2]/div[1]/div[1]/div[1]/ul[1]/li[2]/div[1]/div[2]/div[1]/div[1]/div[1]/div[2]/div[3]/div[1]/div[2]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[4]/div[2]/button[2]")
    WebElement addfacility;

    @FindBy(xpath = "//body/section/div/div/div/div/div/div/div/ul/li/div/div[@data-content-type='htmlcard']/div/div/div/div/div/div[2]/button[1]")
    WebElement dealinfonext;

    @FindBy(xpath ="//button[normalize-space()='Next']")
    WebElement dealreviewnxt;

    @FindBy(xpath = "//button[normalize-space()='Generate Fee Quote']")
    WebElement feequote;

    @FindBy(xpath = "//input[@placeholder=\'MM/DD/YYYY\']")
    WebElement date;

    @FindBy(xpath = "//tbody/tr[5]/td[3]/a[1]")
    WebElement selectdate;

    @FindBy(xpath = "//input[@title=\'Total Loan Amount\']")
    WebElement loanAmount;

    @FindBy(xpath = "//input[@placeholder='e.g., Term Loan']")
    WebElement facilityType;

    @FindBy(xpath = "//input[@title='Hourly Rate']")
    WebElement hourlyRate;

    @FindBy(xpath = "//input[@placeholder=' e.g., Manager']")
    WebElement agentTitle;

    @FindBy(xpath ="//button[@value='update']")
    WebElement saveButton;

    @FindBy(xpath = "//a[normalize-space()='Submit']")
    WebElement feeSubmit;

    @FindBy(xpath = "//span[normalize-space()='Borrower']")
    WebElement toBorrower;

    @FindBy(xpath = "//button[normalize-space()='Yes']")
    WebElement confirmYes;

    @FindBy(xpath = "//body/div/header/div[3]/a[1]/i[1]")
    WebElement profileBorrower;

    @FindBy(xpath = "//a[@title='Unimpersonate']//i")
    WebElement unimpersonateFO;

    @FindBy(xpath = "//body/div/header/div[3]/a[1]/i[1]")
    WebElement profileAgain;

    @FindBy(xpath = "//body/div/header/div[3]/a[1]/i[1]")
    WebElement profileAgainAfterRefresh;

    @FindBy(xpath = "//body/div/header/div[3]/a[1]/i[1]")
    WebElement profileAfterSecondRefresh;

    @FindBy(xpath = "//a[@title='Impersonate']//i")
    WebElement impersonateAgain;

    @FindBy(xpath = "//input[@placeholder=\"Enter the user's email address and submit\"]")
    WebElement borrowerEmail;

    @FindBy(xpath = "//input[@value='Submit']")
    WebElement submitEmail;

    @FindBy(xpath = "//li[@data-name='Task List']//span[2]")
    WebElement tasklistBorrower;

    @FindBy(xpath = "//div[3]//div[1]//div[1]//div[1]//div[1]//div[1]//section[1]//div[1]//ul[1]//li[1]//ul[1]//li[1]//div[1]//article[1]//div[3]//span[1]//div[2]//a[1]")
    WebElement taskView;

    @FindBy(xpath = "//body//section//button[2]")
    WebElement taskApprove;

    @FindBy(xpath = "//div[@role='dialog']//button[2]")
    WebElement borrower_Yes;

    @FindBy(xpath = "//body/div/header/div[3]/a[1]/i[1]")
    WebElement profileFO;

    @FindBy(xpath ="//a[@title='Unimpersonate']//i")
    WebElement unimpersonateBorrower;

    @FindBy(xpath = "//body/div/header/div[3]/a[1]/i[1]")
    WebElement changeprofileFO;

    @FindBy(xpath = "//body/div/header/div[3]/a[1]/i[1]")
    WebElement changeprofileFOAgain;

    @FindBy(xpath = "//a[@title='Impersonate']//i")
    WebElement impersonateFO;

    @FindBy(xpath = "//input[@placeholder=\"Enter the user's email address and submit\"]")
    WebElement foEmail;

    @FindBy(xpath = "//input[@value='Submit']")
    WebElement submitfoEmail;

    @FindBy(xpath = "//li[contains(@data-name,'Task List')]//span[1]")
    WebElement tasklistFO;

    @FindBy(xpath ="//body//section//div[@data-content-type='htmlcard']//div//div//div//div[1]//div[1]//div[1]//div[1]//div[1]//div[1]//section[1]//div[1]//ul[1]//li[1]//ul[1]//li[1]//div[1]//article[1]//div[3]//span[1]//div[1]//div[2]//a[1]" )
    WebElement taskviewFO;

    @FindBy(xpath = "//div[3]//button[1]")
    WebElement foNxt;

    @FindBy(xpath = "//body/section/div/div/div/div/div/div/div/ul/li/div/div[contains(@data-content-type,'htmlcard')]/div/div/button[2]")
    WebElement primaryTMU;

    @FindBy(xpath = "//input[@placeholder='Find']")
    WebElement findPTMU;

    @FindBy(xpath = "//div[contains(@role,'tabpanel')]//button[1]")
    WebElement selectPTMU;

    @FindBy(xpath = "//body//section//button[3]")
    WebElement secondaryTMU;

    @FindBy(xpath = "//input[contains(@placeholder,'Find')]")
    WebElement findSTMU;

    @FindBy(xpath = "//div[contains(@role,'tabpanel')]//button[2]")
    WebElement selectSTMU;

    @FindBy(xpath = "//body//section//div[@data-content-type='htmlcard']//div//div//div//button[2]")
    WebElement generateTransaction;

    @FindBy(xpath = "//button[@data-actionval='Yes']")
    WebElement transactionYes;



    public DealcreatePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }


    public void enter_email () {

        emailfield.sendKeys("systemuser@vizru.com");
    }

    public void enter_pswd() {

        pswdfield.sendKeys("Vizru@#1234");
    }

    public void submit_button () {
        submitclick.click();
        try {
            Thread.sleep(2000);
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
        driver.navigate().refresh();
    }

    public void setprofile (){
        profile.click();
    }
    public void setImpersonate () {
        impersonate.click();
    }
    public void setImperonate_email() {
        imperonate_email.sendKeys("EV.EV@standardbank.co.za");
    }
    public void setSubmitclick() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();",submit_imp);
    }
    public void setCreatedeal() {
        createdeal.click();
    }

    public void setDealname() {
        String randomDealName = "Dealinitiation-Automation - "+ UUID.randomUUID().toString().substring(0,8);
        dealname.sendKeys(randomDealName);
    }
    public void setFindarranger() {
        findarranger.click();
    }
    public void setFind() {
        find.sendKeys("sana@vizru.com", Keys.ENTER);

    }
    public void setDataemail() {
        dataemail.click();
    }
    public void setFindsecfo() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);",findsecfo);
        findsecfo.click();
    }
    public void setFindfo() {
        findfo.sendKeys("vishnu@vizru.com" , Keys.ENTER);
    }
    public void setDataemailfo() {
        dataemailfo.click();
    }
    public void setFacilityrole() {

        facilityrole.click();
    }
    public void setCreatenewdeal() {
        createnewdeal.click();
    }
    public void setAddborrower() {
        addborrower.click();
    }
    public void setFindborrower() {
        findborrower.sendKeys("lini@shenga.com");
    }
    public void setBorroweremail() {
        try {
            borroweremail.click();
        }
        catch (StaleElementReferenceException e) {
            System.out.println("Element was stale, re-finding...");
            borroweremail = driver.findElement(By.xpath("//button[@data-borroweremail='lini@shenga.com']"));
            borroweremail.click();
        }
    }
    public void setNextbtn(){
        nextbtn.click();
    }
    public void setProducttype() {
        producttype.click();
    }
    public void setPartymandate() {
        partymandate.click();
    }
    public void setJurisdiction() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();",jurisdiction);
        //jurisdiction.click();
    }
    public void setSa() {
        try{
            sa.click();
        }catch (StaleElementReferenceException e) {
            System.out.println("Element was stale, re-finding...");
            sa = driver.findElement(By.xpath("//input[@value='SA']"));
            sa.click();
        }

    }
    public void setCurrency() {
        currency.click();
    }
    public void setZAR() {
        ZAR.click();
    }
    public void setExchangerate() {

        exchangerate.click();
        exchangerate.sendKeys("5");
        /*
        try {
            exchangerate.click();
            exchangerate.sendKeys("5");
        }
        catch (StaleElementReferenceException e){
            System.out.println("Stale exception " + e.getMessage());
            exchangerate = driver.findElement(By.xpath("//input[@placeholder='e.g., 5']"));
            exchangerate.click();
            exchangerate.sendKeys("5");
        }*/
    }
    public void setSophistication(){

        sophistication.click();
    }
    public void setSelectYes() {

        JavascriptExecutor js = (JavascriptExecutor)driver;
        js.executeScript("arguments[0].click();", selectYes);
    }
    public void setDealsize() {
        dealsize.click();
    }
    public void setSizebn() {
        sizebn.click();
    }
    public void  setTenor(){
        tenor.click();
        tenor.sendKeys("5");
    }
    public void setLenderinfo() {

        lenderinfo.click();
    }
    public void setLendertype() {

        lendertype.click();
    }
    public void setLtype() {

        ltype.click();
    }
    public void setNoflender() {
        noflender.click();
        noflender.sendKeys("2");
    }
    public void setAddlender(){

        addlender.click();
    }
    public void setFacilityinfo() {

        facilityinfo.click();
    }
    public void setFacilities() {

        facilities.click();
    }
    public void setSelectfacility() {

        selectfacility.click();
    }
    public void setDealstructures() {

        dealstructures.click();
    }
    public void setTermloans() {

        termloans.click();
    }
    public void setRepaymentprofile() {

        repaymentprofile.click();
    }
    public void setMonthly() {

        monthly.click();
    }
    public void setNofdrawdons() {
        nofdrawdons.click();
        nofdrawdons.sendKeys("2");
    }
    public void setAddfacility() {

        addfacility.click();
    }
    public void setDealinfonext() {
        dealinfonext.click();
        /*JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();",dealinfonext);*/
    }
    public void setDealreviewnxt() {
        try {
            dealreviewnxt.click();
        }
        catch (StaleElementReferenceException e) {
            System.out.println("Caught stale element. Refinding and retrying click: " + e.getMessage());
            dealreviewnxt = driver.findElement(By.xpath("//button[normalize-space()='Next']"));
            dealreviewnxt.click();

        }
    }
    public void setFeequote() {
        feequote.click();
    }
    public void setdate() {
        date.click();
    }
    public void setSelectdate(){
        try {
            selectdate.click();
        }
        catch (StaleElementReferenceException e) {
            System.out.println("Element was stale, re-finding...");
            selectdate = driver.findElement(By.xpath("//button[normalize-space()='Next']"));
            selectdate.click();
        }
    }

    public void setLoanAmount() {
        loanAmount.sendKeys("20000000");
    }
    public void setFacilityType() {
        facilityType.sendKeys("Term Loan");
    }
    public void setHourlyRate() {
        hourlyRate.sendKeys("1000000");
    }
    public void setAgentTitle() {
        agentTitle.sendKeys("Manager");
    }
    public void setSaveButton() {
        saveButton.click();
    }
    public void setFeeSubmit() {
        try {
            feeSubmit = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Submit']")));
            feeSubmit.click();
        }
        catch (ElementNotInteractableException  e) {
            System.out.println("Element not found" + e.getMessage());
            feeSubmit = driver.findElement(By.xpath("//a[normalize-space()='Submit']"));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();",feeSubmit);
        }
    }
    public void setToBorrower() {
        toBorrower.click();
    }
    public void setConfirmYes() {
        confirmYes.click();
    }
    public void setProfileBorrower() {
        profileBorrower.click();
    }
    public void setUnimpersonateFO() {
        JavascriptExecutor js = (JavascriptExecutor)driver;
        js.executeScript("arguments[0].click();",unimpersonateFO);
        //unimpersonateFO.click();
        driver.navigate().refresh();
    }
    public void setProfileAgain() {
        WebDriverWait shortwait = new WebDriverWait(driver,Duration.ofSeconds(10));
        By profileiconLocator = By.xpath("//body/div/header/div[3]/a[1]/i[1]");
        shortwait.until(ExpectedConditions.visibilityOfElementLocated(profileiconLocator));
        profileAgain.click();
    /*    driver.navigate().refresh();
        shortwait.until(ExpectedConditions.visibilityOfElementLocated(profileiconLocator));
        profileAgainAfterRefresh = driver.findElement(profileiconLocator);
        profileAgainAfterRefresh.click();
        driver.navigate().refresh();
        shortwait.until(ExpectedConditions.visibilityOfElementLocated(profileiconLocator));
        profileAfterSecondRefresh.click();*/

        //profileAgain.click();
    }
    public void setImpersonateAgain() {
        PageFactory.initElements(driver,this);
        WebDriverWait shortwait = new WebDriverWait(driver,Duration.ofSeconds(50));
        shortwait.until(ExpectedConditions.elementToBeClickable(impersonateAgain));
        impersonateAgain.click();

    }
    public void setBorrowerEmail() {
        JavascriptExecutor js = (JavascriptExecutor)driver;
        js.executeScript("arguments[0].value='lini@shenga.com';",borrowerEmail);
        //borrowerEmail.sendKeys("lini@shenga.com");
    }
    public void setSubmitEmail() {
        submitEmail.click();
    }
    public void setTasklistBorrower() {
        //tasklistBorrower.click();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();",tasklistBorrower);
    }
    public void setTaskView() {
        taskView.click();
    }
    public void setTaskApprove() {
        taskApprove.click();
    }

    public void setBorrower_Yes() {
        borrower_Yes.click();
    }
    public void setProfileFO() {
        try {
            // profileFO = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("setProfileFO()")));
            profileFO.click();
        }
        catch(ElementClickInterceptedException e) {
            System.out.println("Click was intercepted. Trying JavaScript click...");
            //profileFO = driver.findElement(By.xpath("//body/div/header/div[3]/a[1]/i[1]"));
            //JavascriptExecutor js = (JavascriptExecutor) driver;
            //js.executeScript("arguments[0].click();",profileFO);
            profileFO = driver.findElement(By.xpath("//body/div/header/div[3]/a[1]/i[1]"));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();",profileFO);

        }
    }
    public void setUnimpersonateBorrower() {
        try {
            unimpersonateBorrower.click();
        }
        catch (ElementClickInterceptedException e) {
            System.out.println("Click was intercepted. Trying JavaScript click...");
            unimpersonateBorrower = driver.findElement(By.xpath("//a[@title='Unimpersonate']//i"));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();",unimpersonateBorrower);
        }
        //driver.navigate().refresh();
    }
    public void setChangeprofileFO() {
        WebDriverWait shortwait = new WebDriverWait(driver,Duration.ofSeconds(10));
        By profileiconLocator = By.xpath("//body/div/header/div[3]/a[1]/i[1]");
        shortwait.until(ExpectedConditions.visibilityOfElementLocated(profileiconLocator));
        changeprofileFO.click();
        driver.navigate().refresh();
        //changeprofileFOAgain.click();
    }
    public void setChangeprofileFOAgain() {
        //driver.navigate().refresh();
        changeprofileFOAgain.click();
    }
    public void setImpersonateFO() {
        PageFactory.initElements(driver,this);
        WebDriverWait shortwait = new WebDriverWait(driver,Duration.ofSeconds(60));
        shortwait.until(ExpectedConditions.elementToBeClickable(impersonateFO));
        impersonateFO.click();
    }
    public void setFoEmail() {
        try {
            WebDriverWait shortwait = new WebDriverWait(driver, Duration.ofSeconds(5));
            By emailFieldLocator = By.xpath("//input[@placeholder=\"Enter the user's email address and submit\"]");
            WebElement foSetEmail = shortwait.until(ExpectedConditions.visibilityOfElementLocated(emailFieldLocator));
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].value='EV.EV@standardbank.co.za';",foSetEmail);
            //foEmail.sendKeys("EV.EV@standardbank.co.za");
        } catch (TimeoutException e) {
            System.out.println("Timed out waiting for the email input field: "+e.getMessage());
        } catch (NoSuchElementException e) {
            System.out.println("Could not find email input field: " + e.getMessage());
        }
        /*JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].value='EV.EV@standardbank.co.za';", foEmail);*/

    }
    public void setSubmitfoEmail() {
        submitfoEmail.click();
    }
    public void setTasklistFO() {
        tasklistFO.click();
    }
    public void setTaskviewFO() {
        taskviewFO.click();
    }
    public void setfoNxt() {
        foNxt.click();
    }
    public void setPrimaryTMU() {
        JavascriptExecutor js = (JavascriptExecutor)driver;
        js.executeScript("arguments[0].click();",primaryTMU);
        //primaryTMU.click();
    }
    public void setFindPTMU() {
        findPTMU.sendKeys("Prabi" , Keys.ENTER);
    }
    public void setSelectPTMU() {
        //WebDriverWait shortwait = new WebDriverWait(driver,Duration.ofSeconds(10));
        //selectPTMU = shortwait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(@role,'tabpanel')]//button[2]")));
        selectPTMU.click();
    }
    public void setSecondaryTMU() {
        JavascriptExecutor js = (JavascriptExecutor)driver;
        js.executeScript("arguments[0].click();",secondaryTMU);
        //secondaryTMU.click();
    }
    public  void setFindSTMU(){
        findSTMU.sendKeys("afsal" , Keys.ENTER);
    }
    public void setSelectSTMU() {
        selectSTMU.click();
    }
    public void setGenerateTransaction() {
        generateTransaction.click();
    }
    public void setTransactionYes() {
        transactionYes.click();
    }
}

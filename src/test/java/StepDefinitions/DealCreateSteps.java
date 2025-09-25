

package StepDefinitions;

import configuration.Config;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import pageObjects.DealcreatePage;

public class DealCreateSteps {

    WebDriver driver = Config.getDriver();

    DealcreatePage dcp = new DealcreatePage(driver);

    @Given("Open the browser and pass the URL")
    public void pass_url() {
        driver.get("https://qa-reach.standardbank.co.za/user.signin");
    }

    @Then("I enter the email")
    public void email() {
        dcp.enter_email();
    }

    @And("Enter the password")
    public void password() {
        dcp.enter_pswd();
    }

    @Then("click the Submit")
    public void submit_btn() {
        dcp.submit_button();


    }

    @When("Open the homepage and click the profile")
    public void profile_set() throws InterruptedException {
        Thread.sleep(2000);
        dcp.setprofile();
    }

    @Then("Click impersonation icon")
    public void impersonate_set() {

        dcp.setImpersonate();
    }

    @And(("Pass the email"))
    public void impersonateemail_set() {

        dcp.setImperonate_email();
    }

    @Then("Click the submit button")
    public void submitClick_set() throws InterruptedException {
        Thread.sleep(1000);
        dcp.setSubmitclick();
    }

    @When("Open the main page click the create deal")
    public void creatingdeal() {

        dcp.setCreatedeal();
    }

    @Then("Enter the deal name")
    public void deal_name() {

        dcp.setDealname();
    }

    @And("Click the find arranger button")
    public void find_arranger() {

        dcp.setFindarranger();
    }

    @When("Open th page search data in find")
    public void find() {

        dcp.setFind();
    }

    @Then("Enter the data email")
    public void data_email() throws InterruptedException {
        Thread.sleep(2000);
        dcp.setDataemail();
    }

    @And("Click Find Secondary FO")
    public void findsec_fo() {

        dcp.setFindsecfo();
    }

    @When("Open the page search secondary FO")
    public void find_fo() throws InterruptedException {
        Thread.sleep(2000);
        dcp.setFindfo();
    }

    @Then("Select the Secondary Fo")
    public void sec_fo() throws InterruptedException {
        Thread.sleep(2000);
        dcp.setDataemailfo();
    }

    @And("Select the facility role")
    public void facility_role() {

        dcp.setFacilityrole();
    }

    @Then("Create a new deal")
    public void newdeal() {

        dcp.setCreatenewdeal();
    }

    @When("Open the page add borrower")
    public void add_borrower() {

        dcp.setAddborrower();
    }

    @Then("Find a borrower")
    public void find_borrower() {

        dcp.setFindborrower();
    }

    @And("Select the borrower")
    public void select_borrower() {
        dcp.setBorroweremail();
    }

    @Then("click next button")
    public void next_btn() throws InterruptedException {
        Thread.sleep(2000);
        dcp.setNextbtn();
    }

    @When("In deal info page set product type")
    public void product_type() {
        dcp.setProducttype();
    }

    @Then("Select party mandate")
    public void party_mandate() {

        dcp.setPartymandate();
    }

    @And("Set jurisdiction")
    public void jurisdiction() throws InterruptedException {
        Thread.sleep(2000);
        dcp.setJurisdiction();
    }

    @Then("Select SA")
    public void southafrica() {

        dcp.setSa();
    }

    @Then("Set currency")
    public void currency() {

        dcp.setCurrency();
    }

    @Then("Select ZAR")
    public void Zar() {

        dcp.setZAR();
    }

    @Then("Set the exchange rate")
    public void exchange_rate() {
        dcp.setExchangerate();
    }

    @And("Set sophistication")
    public void sophistication() throws InterruptedException {
        Thread.sleep(2000);
        dcp.setSophistication();
    }

    @Then("Select yes")
    public void select_yes() {
        dcp.setSelectYes();
    }

    @And("Set Deal Size")
    public void deal_size() throws InterruptedException {
        Thread.sleep(2000);
        dcp.setDealsize();
    }

    @Then("Select bn")
    public void bn() {

        dcp.setSizebn();
    }

    @And("Set tenor")
    public void tenor() {

        dcp.setTenor();
    }

    @When("Move to next tab lender info")
    public void lender_info() {
        dcp.setLenderinfo();
    }

    @Then("Set a lender type")
    public void lender_type() {

        dcp.setLendertype();
    }

    @And("Select a lender type")
    public void l_type() {

        dcp.setLtype();
    }

    @Then("Set number of lenders")
    public void number_lender() {

        dcp.setNoflender();
    }

    @And("Click the add button")
    public void add_lender() {

        dcp.setAddlender();
    }

    @When("Move to next tab facility info")
    public void facility_info() {

        dcp.setFacilityinfo();
    }

    @Then("Set the facilities")
    public void facilities() {

        dcp.setFacilities();
    }

    @And("Select a facility")
    public void select_facility() {

        dcp.setSelectfacility();
    }

    @Then("Set the deal structures")
    public void deal_structures() {

        dcp.setDealstructures();
    }

    @And("Select a term loan")
    public void termloan() {

        dcp.setTermloans();
    }

    @Then("set repayment profile")
    public void repayment_profile() {

        dcp.setRepaymentprofile();
    }

    @And("Select monthly")
    public void select_month() {

        dcp.setMonthly();
    }

    @Then("Set number of drawdowns")
    public void nofdrawdowns() {

        dcp.setNofdrawdons();
    }

    @And("Add facility")
    public void add_facility() {
        dcp.setAddfacility();
    }
    @Then("Click the next button")
    public void dealinfo() throws InterruptedException {
        Thread.sleep(1000);
        dcp.setDealinfonext();
    }

    @And("Click the Deal Review button")
    public void deal_review() throws InterruptedException {
        Thread.sleep(2000);
        dcp.setDealreviewnxt();
    }

    @When("Open the page click Generate Fee Quote")
    public void fee_quote() {
        dcp.setFeequote();
    }

    @Then("Set a Date in date field")
    public void date() {
        dcp.setdate();
    }

    @And("Select a Date from the Calender")
    public void select_date() {
        dcp.setSelectdate();
    }

    @Then("Set a Loan Amount")
    public void loan_Amount() {
        dcp.setLoanAmount();
    }

    @And("Set the Facility Type")
    public void facility_Type() {
        dcp.setFacilityType();
    }

    @Then("Set Hourly Rate")
    public void hourly_Rate() {
        dcp.setHourlyRate();
    }

    @And("Set Agent Title")
    public void agent_Title() {
        dcp.setAgentTitle();
    }

    @Then("Click the Save button")
    public void save_Button() {
        dcp.setSaveButton();
    }

    @When("After generating fee quote then Submit")
    public void fee_Submit() throws InterruptedException {
        //Thread.sleep(6000);
        dcp.setFeeSubmit();
    }

    @Then("Send to Borrower")
    public void to_Borrower() throws InterruptedException {
        Thread.sleep(2000);
        dcp.setToBorrower();
    }

    @And("Confirm Yes")
    public void confirm_Yes() {
        dcp.setConfirmYes();
    }

    @Then("Click the Profile")
    public void click_Profile() throws InterruptedException {
        Thread.sleep(5000);
        dcp.setProfileBorrower();
    }

    @And("Click the Un-impersonate icon")
    public void click_unimpersonate() throws InterruptedException {
        Thread.sleep(3000);
        dcp.setUnimpersonateFO();
    }

    @When("Going to the Home Page and click the profile once again")
    public void profile_Again() throws InterruptedException {
        Thread.sleep(3000);
        dcp.setProfileAgain();
    }

    @Then("Click Impersonate icon again")
    public void impersonate_again() throws InterruptedException {
        Thread.sleep(3000);
        dcp.setImpersonateAgain();
    }

    @And("Pass the Borrower Email")
    public void borrower_Email() throws InterruptedException {
        //Thread.sleep(1000);
        dcp.setBorrowerEmail();
    }

    @Then("Click the submit button for accessing borrower screen")
    public void submit_Button() throws InterruptedException {
        //Thread.sleep(2000);
        dcp.setSubmitEmail();
    }
    @When("Open the page click the Tasklist of borrower")
    public void tasklist_Borrower() throws InterruptedException {
        Thread.sleep(3000);
        dcp.setTasklistBorrower();
    }
    @Then("View the Task")
    public void task_View() {
        dcp.setTaskView();
    }
    @And("Approve the task")
    public void task_Approve() {
        dcp.setTaskApprove();
    }
    @Then("Confirmation by Borrower")
    public void borrowerScreen_Yes() {
        dcp.setBorrower_Yes();
    }
    @When("After the process click the profile")
    public void profile_FO() throws InterruptedException {
        Thread.sleep(5000);
        dcp.setProfileFO();
    }
    @Then("un-impersonate borrower")
    public void unimpBorrower() throws InterruptedException {
        Thread.sleep(3000);
        dcp.setUnimpersonateBorrower();
    }
    @And("Change Profile as FO")
    public void changeProfile_FO() throws InterruptedException {
        Thread.sleep(3000);
        dcp.setChangeprofileFO();
    }
    @Then("Again Click the profile icon")
    public void clickprofileAgain() throws InterruptedException {
        Thread.sleep(3000);
        dcp.setChangeprofileFOAgain();
    }
    @Then("Impersonate as FO")
    public void impFO() throws InterruptedException {
        Thread.sleep(2000);
        dcp.setImpersonateFO();
    }
    @And("Pass the Email of FO")
    public void foEmail() throws InterruptedException {
        Thread.sleep(2000);
        dcp.setFoEmail();
    }
    @Then("submit FO Email")
    public void submitFO_email() throws InterruptedException {
        Thread.sleep(2000);
        dcp.setSubmitfoEmail();
    }
    @And("open the Task List")
    public void tasklistFO() {
        dcp.setTasklistFO();
    }
    @Then("View the Task in FO screen")
    public void taskviewFO() {
        dcp.setTaskviewFO();
    }
    @And("click Next button in FO screen")
    public void foNext() {
        dcp.setfoNxt();
    }
    @Then("Click the Primary TMU button")
    public void primary_TMU() throws InterruptedException {
        Thread.sleep(3000);
        dcp.setPrimaryTMU();
    }
    @And("Find the TMU")
    public void findTMU() throws InterruptedException {
        Thread.sleep(3000);
        dcp.setFindPTMU();
    }
    @Then("Select a TMU from the list")
    public void selectPrimary_TMU() throws InterruptedException {
        //Thread.sleep(2000);
        dcp.setSelectPTMU();
    }
    @Then("Click the Secondary TMU button")
    public void secondary_TMU() throws InterruptedException {
        Thread.sleep(3000);
        dcp.setSecondaryTMU();
    }
    @And("Find the Secondary TMU")
    public void findSTMU() throws InterruptedException {
        Thread.sleep(3000);
        dcp.setFindSTMU();
    }
    @Then("Select a secondary TMU from the list")
    public void selectSecondary_TMU() {
        dcp.setSelectSTMU();
    }
    @And("Generate the Transaction")
    public void generateTransaction() throws InterruptedException {
        Thread.sleep(3000);
        dcp.setGenerateTransaction();
    }
    @Then("Click Yes for generating transaction")
    public void generateYes() {
        dcp.setTransactionYes();
    }
}

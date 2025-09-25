@smoke
Feature: DealInitiation

  Scenario: Creating Deal

    Given Open the browser and pass the URL
    Then I enter the email
    And Enter the password
    Then click the Submit
    When Open the homepage and click the profile
    Then Click impersonation icon
    And Pass the email
    Then Click the submit button
    When Open the main page click the create deal
    Then Enter the deal name
    And Click the find arranger button
    When Open th page search data in find
    Then Enter the data email
    And Click Find Secondary FO
    When Open the page search secondary FO
    Then Select the Secondary Fo
    And Select the facility role
    Then Create a new deal
    When Open the page add borrower
    Then Find a borrower
    And Select the borrower
    Then click next button
    When In deal info page set product type
    Then Select party mandate
    And Set jurisdiction
    Then Select SA
    And Set currency
    Then Select ZAR
    Then Set the exchange rate
    And Set sophistication
    Then Select yes
    And Set Deal Size
    Then Select bn
    And Set tenor
    When Move to next tab lender info
    Then Set a lender type
    And Select a lender type
    Then Set number of lenders
    Then Click the add button
    When Move to next tab facility info
    Then Set the facilities
    And Select a facility
    Then Set the deal structures
    And Select a term loan
    Then set repayment profile
    And Select monthly
    Then Set number of drawdowns
    And Add facility
    Then Click the next button
    And Click the Deal Review button
    When Open the page click Generate Fee Quote
    Then Set a Date in date field
    And Select a Date from the Calender
    Then Set a Loan Amount
    And Set the Facility Type
    Then Set Hourly Rate
    And Set Agent Title
    Then Click the Save button
    When After generating fee quote then Submit
    Then Send to Borrower
    And Confirm Yes
    Then Click the Profile
    And Click the Un-impersonate icon
    When Going to the Home Page and click the profile once again
    Then Click Impersonate icon again
    And Pass the Borrower Email
    Then Click the submit button
    When Open the page click the Tasklist of borrower
    Then View the Task
    And Approve the task
    Then Confirmation by Borrower
    When After the process click the profile
    Then un-impersonate borrower
    And Change Profile as FO
    Then Again Click the profile icon
    Then Impersonate as FO
    And Pass the Email of FO
    Then submit FO Email
    And open the Task List
    Then View the Task in FO screen
    And click Next button in FO screen
    Then Click the Primary TMU button
    And Find the TMU
    Then Select a TMU from the list
    Then Click the Secondary TMU button
    And Find the Secondary TMU
    Then Select a secondary TMU from the list
    And Generate the Transaction
    Then Click Yes for generating transaction


















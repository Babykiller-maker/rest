#author siddhant
Feature: Login Functionality
Scenario: Check Whether that User can Login With Valid Credentials
Given Launch the browser
And Navigate to the appplication
When Enter Username
And Enter Password
And Click on SignInButton 
Then Validate  HomePage

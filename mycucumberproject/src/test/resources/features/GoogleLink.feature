@AllGmail
Feature: This file holds google page links scenario
@Gmail
Scenario: Test Gmail Link
Given I Open Google URL "https://google.co.in"
When I click on Gmail Link
Then  Gmail page should opened
When I close 
@Image
Scenario: Test Images Link
Given I Open Google URL "https://google.co.in"
When I click on Images Link
Then  Images page should opened
When I close browser

@Adv
Scenario: Test Adv Link
Given I Open Google URL "https://google.co.in"
When I click on Adv Link
Then  Adv page should opened
When I close browser

@Business
Scenario: Test Business Link
Given I Open Google URL "https://google.co.in"
When I click on Business Link
Then  Business page should opened
When I close browser

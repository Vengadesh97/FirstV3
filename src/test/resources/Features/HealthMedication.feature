Feature: Verify the Medication functionality.

Scenario: Fill only the mandatory fields for Medication
Given the user click the Add button for medication 
When the user Fill the mandatory fields and click on save
Then Verify that the added details appear in the list


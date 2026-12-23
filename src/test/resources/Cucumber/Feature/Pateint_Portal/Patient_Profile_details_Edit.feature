Feature: Patient_Profile_details_Edit with Cucumber

  # Each scenario is one row of the TestNG data provider; each data step's table goes into the TestNG method as a map (DataTable asMap).
  # [blank] = empty value.

  Scenario: Patient_Profile_details_Edit | Pierina Dimmock | Marcella Dalrymple
    Given Pateint_Portal patient data
      | Address                 | 1423 QA Tremont Street |
      | Biological Sex at Birth | Female |
      | Card Number             | 1444444444444440 |
      | Cardholder Name         | Pierina Dimmock |
      | City                    | Boston |
      | Current Location State  | MA |
      | Date of Birth           | 08/27/1994 |
      | Delivery Country        | United States |
      | Delivery State          | Massachusetts |
      | Doctor Name             | Dr. Paraschiva Urrutia |
      | Email                   | pierina.ayan23@yopmail.com |
      | Expiry Date             | 12/29 |
      | First Name              | Pierina |
      | Height                  | 68 |
      | ID Verification Image   | ID_Verification_data12.png |
      | ID Verification Type    | SSN and Image |
      | Last Name               | Dimmock |
      | Patient Password        | Password@123 |
      | Phone                   | 6175550483 |
      | Residential State       | MA |
      | SSN                     | 1234 |
      | Security Code           | 123 |
      | State                   | Massachusetts |
      | Unit System             | Imperial (lbs/inches) |
      | Weight                  | 149 |
      | Weight Loss Goal        | 21-50 lbs |
      | ZIP Code                | 02108 |
      | Zipcode                 | 02108 |
    And Pateint_Portal edit patient data
      | First Name   | Marcella |
      | Last Name    | Dalrymple |
      | Middle Name  | Jane |
      | Phone Number | 6025550254 |
    When Patient_Profile_details_Edit runs

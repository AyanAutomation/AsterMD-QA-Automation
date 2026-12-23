Feature: Add_Patient with Cucumber

  # Each scenario is one row of the TestNG data provider; each data step's table goes into the TestNG method as a map (DataTable asMap).
  # [blank] = empty value.

  Scenario: Add_Patient | Lorenz Thiel
    Given Patient_Module patient data
      | Address Line 1    | 245 Beacon Street |
      | Address Line 2    | Apartment 6B |
      | City              | Boston |
      | Country           | United States |
      | Email             | lorenz.thiel51@yopmail.com |
      | First Name        | Lorenz |
      | Last Name         | Thiel |
      | Middle Name       | Nikolaus |
      | Phone Number      | +1 617-555-0151 |
      | State             | Massachusetts |
      | ZIP / Postal Code | 02116 |
    When Add_Patient runs

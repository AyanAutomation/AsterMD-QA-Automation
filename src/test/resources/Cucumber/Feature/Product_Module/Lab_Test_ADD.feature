Feature: Lab_Test_ADD with Cucumber

  # Each scenario is one row of the TestNG data provider; each data step's table goes into the TestNG method as a map (DataTable asMap).
  # [blank] = empty value.

  Scenario: Lab_Test_ADD | Hair Loss Thyroid and Ferritin Panel
    Given Product_Module lab test data
      | Lab Test Name | Hair Loss Thyroid and Ferritin Panel |
      | Method        | Home Visit |
      | Price         | 139.00 |
    When Lab_Test_ADD runs

  Scenario: Lab_Test_ADD | Hair Loss Vitamin and Mineral Screening
    Given Product_Module lab test data
      | Kit Provided By | Store Owner (You) |
      | Lab Test Name   | Hair Loss Vitamin and Mineral Screening |
      | Method          | Test Kit |
      | Price           | 109.00 |
    When Lab_Test_ADD runs

  Scenario: Lab_Test_ADD | Hair Loss Androgen Hormone Profile
    Given Product_Module lab test data
      | Address Line 1         | 820 North Michigan Avenue |
      | Address Line 2         | Floor 6, Hair Health Laboratory |
      | City                   | Chicago |
      | Country                | United States |
      | Lab Test Name          | Hair Loss Androgen Hormone Profile |
      | Method                 | Walk-In |
      | Postal Code / Zip Code | 60611 |
      | Price                  | 159.00 |
      | State                  | Illinois |
    When Lab_Test_ADD runs

  Scenario: Lab_Test_ADD | HGH Deficiency IGF-1 Screening
    Given Product_Module lab test data
      | Address Line 1         | 2250 West Holcombe Boulevard |
      | Address Line 2         | Suite 410, Endocrine Diagnostics Wing |
      | City                   | Houston |
      | Country                | United States |
      | Lab Test Name          | HGH Deficiency IGF-1 Screening |
      | Method                 | Walk-In |
      | Postal Code / Zip Code | 77030 |
      | Price                  | 189.00 |
      | State                  | Texas |
    When Lab_Test_ADD runs

  Scenario: Lab_Test_ADD | HGH Deficiency Pituitary Hormone Panel
    Given Product_Module lab test data
      | Lab Test Name | HGH Deficiency Pituitary Hormone Panel |
      | Method        | Home Visit |
      | Price         | 229.00 |
    When Lab_Test_ADD runs

  Scenario: Lab_Test_ADD | Growth Hormone Stimulation Assessment
    Given Product_Module lab test data
      | Address Line 1         | 3100 Wilshire Boulevard |
      | Address Line 2         | Suite 720, Hormone Evaluation Center |
      | City                   | Los Angeles |
      | Country                | United States |
      | Lab Test Name          | Growth Hormone Stimulation Assessment |
      | Method                 | Walk-In |
      | Postal Code / Zip Code | 90010 |
      | Price                  | 375.00 |
      | State                  | California |
    When Lab_Test_ADD runs

  Scenario: Lab_Test_ADD | Insomnia Thyroid and Iron Screening
    Given Product_Module lab test data
      | Lab Test Name | Insomnia Thyroid and Iron Screening |
      | Method        | Home Visit |
      | Price         | 129.00 |
    When Lab_Test_ADD runs

  Scenario: Lab_Test_ADD | Insomnia Vitamin D and B12 Panel
    Given Product_Module lab test data
      | Kit Provided By | Provider |
      | Lab Test Name   | Insomnia Vitamin D and B12 Panel |
      | Method          | Test Kit |
      | Price           | 99.00 |
    When Lab_Test_ADD runs

  Scenario: Lab_Test_ADD | Low Mood and Focus Nutrient Deficiency Panel
    Given Product_Module lab test data
      | Kit Provided By | Store Owner (You) |
      | Lab Test Name   | Low Mood and Focus Nutrient Deficiency Panel |
      | Method          | Test Kit |
      | Price           | 119.00 |
    When Lab_Test_ADD runs

  Scenario: Lab_Test_ADD | Low Mood and Focus Thyroid CBC Panel
    Given Product_Module lab test data
      | Lab Test Name | Low Mood and Focus Thyroid CBC Panel |
      | Method        | Home Visit |
      | Price         | 145.00 |
    When Lab_Test_ADD runs

  Scenario: Lab_Test_ADD | Low Mood and Focus Metabolic Screening
    Given Product_Module lab test data
      | Address Line 1         | 175 Cambridge Street |
      | Address Line 2         | Suite 402, Behavioral Health Diagnostics |
      | City                   | Boston |
      | Country                | United States |
      | Lab Test Name          | Low Mood and Focus Metabolic Screening |
      | Method                 | Walk-In |
      | Postal Code / Zip Code | 02114 |
      | Price                  | 135.00 |
      | State                  | Massachusetts |
    When Lab_Test_ADD runs

  Scenario: Lab_Test_ADD | Obesity Comprehensive Metabolic Panel
    Given Product_Module lab test data
      | Lab Test Name | Obesity Comprehensive Metabolic Panel |
      | Method        | Home Visit |
      | Price         | 149.00 |
    When Lab_Test_ADD runs

  Scenario: Lab_Test_ADD | Obesity HbA1c and Insulin Resistance Panel
    Given Product_Module lab test data
      | Kit Provided By | Store Owner (You) |
      | Lab Test Name   | Obesity HbA1c and Insulin Resistance Panel |
      | Method          | Test Kit |
      | Price           | 159.00 |
    When Lab_Test_ADD runs

  Scenario: Lab_Test_ADD | Obesity Lipid and Liver Function Panel
    Given Product_Module lab test data
      | Address Line 1         | 950 East Washington Street |
      | Address Line 2         | Suite 330, Metabolic Health Laboratory |
      | City                   | Phoenix |
      | Country                | United States |
      | Lab Test Name          | Obesity Lipid and Liver Function Panel |
      | Method                 | Walk-In |
      | Postal Code / Zip Code | 85034 |
      | Price                  | 175.00 |
      | State                  | Arizona |
    When Lab_Test_ADD runs

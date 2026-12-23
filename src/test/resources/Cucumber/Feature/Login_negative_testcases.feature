Feature: Login_negative_testcases with Cucumber

  # Each scenario is one row of the TestNG data provider; each data step's table goes into the TestNG method as a map (DataTable asMap).
  # [blank] = empty value.

  Scenario: login_validation | data row 1
    Given Login_negative_testcases login data
      | id   | ayan.sengupta@codeclouds.com |
      | pass | InvalidPassword22355 |
    When login_validation runs

  Scenario: login_validation | data row 2
    Given Login_negative_testcases login data
      | id   | invalid.astermd.user@example.com |
      | pass | zKs4%CzRii&88 |
    When login_validation runs

  Scenario: login_validation | data row 3
    Given Login_negative_testcases login data
      | id   | invalid.astermd.user@example.com |
      | pass | InvalidPassword4455 |
    When login_validation runs

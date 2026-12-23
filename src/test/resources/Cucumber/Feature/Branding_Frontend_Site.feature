Feature: Branding_Frontend_Site with Cucumber

  # Each scenario is one row of the TestNG data provider; each data step's table goes into the TestNG method as a map (DataTable asMap).
  # [blank] = empty value.

  Scenario: Footer_Form_Fillup | Ethan Brooks
    Given Branding_Frontend_Site footer form data
      | Category | Happy |
      | Company  | Brightpath Telehealth |
      | Country  | United States |
      | Email    | ethan.brooks@brightpathtelehealth.com |
      | Expected | Submitted |
      | Message  | Hi, we are launching a virtual primary-care service in the US and comparing white-label telehealth platforms. Could we get a demo of AsterMD? Keen on HIPAA readiness, e-prescriptions and the free trial. |
      | Name     | Ethan Brooks |
      | Phone    | 2125550173 |
    When Footer_Form_Fillup runs

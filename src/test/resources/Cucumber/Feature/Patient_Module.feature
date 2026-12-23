Feature: Patient_Module with Cucumber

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

  Scenario: Patient_Edit | Ewald Pfaff
    Given Patient_Module patient data
      | Email       | ewald.pfaff401@yopmail.com |
      | First Name  | Ewald |
      | Last Name   | Pfaff |
      | Middle Name | Severus |
      | Row Number  | 1 |
    When Patient_Edit runs

  Scenario: Patient_Edit | Marit Koenig
    Given Patient_Module patient data
      | Email       | marit.koenig402@yopmail.com |
      | First Name  | Marit |
      | Last Name   | Koenig |
      | Middle Name | Linnea |
      | Row Number  | 2 |
    When Patient_Edit runs

  Scenario: Patient_Edit | Jorik Albrecht
    Given Patient_Module patient data
      | Email       | jorik.albrecht403@yopmail.com |
      | First Name  | Jorik |
      | Last Name   | Albrecht |
      | Middle Name | Theodor |
      | Row Number  | 3 |
    When Patient_Edit runs

  Scenario: Patient_Edit | Ottilie Clausen
    Given Patient_Module patient data
      | Email       | ottilie.clausen404@yopmail.com |
      | First Name  | Ottilie |
      | Last Name   | Clausen |
      | Middle Name | Ruth |
      | Row Number  | 4 |
    When Patient_Edit runs

  Scenario: Patient_Edit | Caspar Naber
    Given Patient_Module patient data
      | Email       | caspar.naber405@yopmail.com |
      | First Name  | Caspar |
      | Last Name   | Naber |
      | Middle Name | Emilian |
      | Row Number  | 5 |
    When Patient_Edit runs

  Scenario: Patient_Edit | Fenja Kronberg
    Given Patient_Module patient data
      | Email       | fenja.kronberg406@yopmail.com |
      | First Name  | Fenja |
      | Last Name   | Kronberg |
      | Middle Name | Elise |
      | Row Number  | 6 |
    When Patient_Edit runs

  Scenario: Patient_Edit | Arvid Voss
    Given Patient_Module patient data
      | Email       | arvid.voss407@yopmail.com |
      | First Name  | Arvid |
      | Last Name   | Voss |
      | Middle Name | Laurent |
      | Row Number  | 7 |
    When Patient_Edit runs

  Scenario: Patient_Edit | Tilda Eckert
    Given Patient_Module patient data
      | Email       | tilda.eckert408@yopmail.com |
      | First Name  | Tilda |
      | Last Name   | Eckert |
      | Middle Name | Romy |
      | Row Number  | 8 |
    When Patient_Edit runs

  Scenario: Patient_Edit | Leander Faulkner
    Given Patient_Module patient data
      | Email       | leander.faulkner409@yopmail.com |
      | First Name  | Leander |
      | Last Name   | Faulkner |
      | Middle Name | Hugo |
      | Row Number  | 9 |
    When Patient_Edit runs

  Scenario: Patient_Edit | Melina Wiegand
    Given Patient_Module patient data
      | Email       | melina.wiegand410@yopmail.com |
      | First Name  | Melina |
      | Last Name   | Wiegand |
      | Middle Name | Noelle |
      | Row Number  | 10 |
    When Patient_Edit runs

  Scenario: Patient_Edit | Bjarne Sander
    Given Patient_Module patient data
      | Email       | bjarne.sander411@yopmail.com |
      | First Name  | Bjarne |
      | Last Name   | Sander |
      | Middle Name | Ulrich |
      | Row Number  | 11 |
    When Patient_Edit runs

  Scenario: Patient_Edit | Ronja Matzen
    Given Patient_Module patient data
      | Email       | ronja.matzen412@yopmail.com |
      | First Name  | Ronja |
      | Last Name   | Matzen |
      | Middle Name | Ida |
      | Row Number  | 12 |
    When Patient_Edit runs

  Scenario: Patient_Edit | Elian Kirchner
    Given Patient_Module patient data
      | Email       | elian.kirchner413@yopmail.com |
      | First Name  | Elian |
      | Last Name   | Kirchner |
      | Middle Name | Raphael |
      | Row Number  | 13 |
    When Patient_Edit runs

  Scenario: Patient_Edit | Svea Bertram
    Given Patient_Module patient data
      | Email       | svea.bertram414@yopmail.com |
      | First Name  | Svea |
      | Last Name   | Bertram |
      | Middle Name | Mathilde |
      | Row Number  | 14 |
    When Patient_Edit runs

  Scenario: Patient_Edit | Malte Rohde
    Given Patient_Module patient data
      | Email       | malte.rohde415@yopmail.com |
      | First Name  | Malte |
      | Last Name   | Rohde |
      | Middle Name | Benjamin |
      | Row Number  | 15 |
    When Patient_Edit runs

  Scenario: Patient_Edit | Livka Falk
    Given Patient_Module patient data
      | Email       | livka.falk416@yopmail.com |
      | First Name  | Livka |
      | Last Name   | Falk |
      | Middle Name | Helene |
      | Row Number  | 16 |
    When Patient_Edit runs

  Scenario: Patient_Edit | Ove Hartmann
    Given Patient_Module patient data
      | Email       | ove.hartmann417@yopmail.com |
      | First Name  | Ove |
      | Last Name   | Hartmann |
      | Middle Name | Clemens |
      | Row Number  | 17 |
    When Patient_Edit runs

  Scenario: Patient_Edit | Elin Auer
    Given Patient_Module patient data
      | Email       | elin.auer418@yopmail.com |
      | First Name  | Elin |
      | Last Name   | Auer |
      | Middle Name | Margrit |
      | Row Number  | 18 |
    When Patient_Edit runs

  Scenario: Patient_Edit | Jasper Waldner
    Given Patient_Module patient data
      | Email       | jasper.waldner419@yopmail.com |
      | First Name  | Jasper |
      | Last Name   | Waldner |
      | Middle Name | Mika |
      | Row Number  | 19 |
    When Patient_Edit runs

  Scenario: Patient_Edit | Thora Frey
    Given Patient_Module patient data
      | Email       | thora.frey420@yopmail.com |
      | First Name  | Thora |
      | Last Name   | Frey |
      | Middle Name | Juliane |
      | Row Number  | 20 |
    When Patient_Edit runs

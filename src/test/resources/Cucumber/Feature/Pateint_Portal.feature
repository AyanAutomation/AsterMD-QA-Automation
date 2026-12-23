Feature: Pateint_Portal with Cucumber

  # Each scenario is one row of the TestNG data provider; each data step's table goes into the TestNG method as a map (DataTable asMap).
  # [blank] = empty value.

  Scenario: swap_treatment | Patrizia Birtwistle | AsterSomnera Sleep Support Tablets
    Given Pateint_Portal patient data
      | Address                 | 1421 QA Cerrillos Road |
      | Biological Sex at Birth | Female |
      | Card Number             | 1444444444444440 |
      | Cardholder Name         | Patrizia Birtwistle |
      | City                    | Santa Fe |
      | Current Location State  | NM |
      | Date of Birth           | 08/14/1992 |
      | Delivery Country        | United States |
      | Delivery State          | New Mexico |
      | Doctor Name             | Dr. Smaranda Vandeventer |
      | Email                   | patrizia.ayan21@yopmail.com |
      | Expiry Date             | 12/29 |
      | First Name              | Patrizia |
      | Height                  | 65 |
      | ID Verification Image   | ID_Verification_data11.png |
      | ID Verification Type    | SSN Only |
      | Last Name               | Birtwistle |
      | Patient Password        | Password@123 |
      | Phone                   | 5055550481 |
      | Residential State       | NM |
      | SSN                     | 1234 |
      | Security Code           | 123 |
      | State                   | New Mexico |
      | Unit System             | Imperial (lbs/inches) |
      | Weight                  | 146 |
      | Weight Loss Goal        | 21-50 lbs |
      | ZIP Code                | 87501 |
      | Zipcode                 | 87501 |
    And Pateint_Portal product data
      | Expected Price                                                                                                                                                                                       | 40.00 |
      | Intake Q&A - Are you currently taking any of the following medicines or supplements, either regularly or as needed? Select all that apply. Select None only if you take no medicines or supplements. | Melatonin |
      | Intake Q&A - Are you pregnant, breastfeeding, or planning a pregnancy?                                                                                                                               | No |
      | Intake Q&A - Describe the treatments or changes you have tried for sleep and how they worked. Enter None if you have tried none.                                                                     | Tried a regular bedtime and reduced evening screen time; sleep difficulty continues. |
      | Intake Q&A - Describe your caffeine, nicotine, alcohol, cannabis or other substance use, including amount and frequency. Enter None if you use none.                                                 | I drink one 8-ounce cup of coffee most mornings and have one glass of wine about once a month. I do not use nicotine, cannabis, or other substances. |
      | Intake Q&A - Do you snore loudly, wake up gasping, or have a diagnosis of sleep apnea?                                                                                                               | No |
      | Intake Q&A - How long have you had this sleep difficulty?                                                                                                                                            | 3 months or longer |
      | Intake Q&A - How many nights a week do you have difficulty sleeping?                                                                                                                                 | 3-4 nights |
      | Intake Q&A - How much does poor sleep affect your daytime activities?                                                                                                                                | Mildly |
      | Intake Q&A - List all medicines and supplements you currently take, including doses and frequency. Enter None if you take none.                                                                      | Melatonin, dose unknown, taken on some nights. |
      | Intake Q&A - List your allergies and what reaction each causes. Enter None if you have no known allergies.                                                                                           | Grass pollen causes sneezing and watery eyes in spring. Nickel jewelry leaves an itchy rash where it touches my skin. |
      | Intake Q&A - List your medical conditions, relevant mental health history, and significant past illnesses or operations. Enter None if you have none to report.                                      | I have seasonal allergic rhinitis and have had trouble falling asleep for several months. I had an appendectomy in 2016 and recovered fully. |
      | Intake Q&A - What is your main sleep difficulty?                                                                                                                                                     | Falling asleep |
      | Intake Reason                                                                                                                                                                                        | Sleep or insomnia |
      | Notes                                                                                                                                                                                                | I would like to discuss sleep quality, occasional sleeplessness, and appropriate sleep support options. |
      | Proceed to Checkout Directly                                                                                                                                                                         | true |
      | Product Name                                                                                                                                                                                         | AsterSomnera Sleep Support Tablets |
      | Subscription Type                                                                                                                                                                                    | One-Time Sale |
      | Swap Desired Product                                                                                                                                                                                 | AsterSomnera Sleep Support Tablets - 60 Tablet Supply |
      | Swap Health Changes                                                                                                                                                                                  | No new allergies, diagnoses, or medicines since I started this treatment. |
      | Swap Reason                                                                                                                                                                                          | The 30-tablet supply runs out before my refill date in weeks with poor sleep. I would like the 60-tablet supply. |
      | Swap Side Effects                                                                                                                                                                                    | Mild morning grogginess on a few days in the first week. No headaches, nausea, or unusual dreams. |
      | Swap Treatment Effectiveness                                                                                                                                                                         | It has helped somewhat |
      | Treatment Variant                                                                                                                                                                                    | 30 Tablet Supply |
      | VRIO Offer ID                                                                                                                                                                                        | [blank] |
      | VRIO Product ID                                                                                                                                                                                      | [blank] |
    When swap_treatment runs

  Scenario: Video_Visit_Check | Patrizia Birtwistle | AsterSomnera Sleep Support Tablets
    Given Pateint_Portal patient data
      | Address                 | 1421 QA Cerrillos Road |
      | Biological Sex at Birth | Female |
      | Card Number             | 1444444444444440 |
      | Cardholder Name         | Patrizia Birtwistle |
      | City                    | Santa Fe |
      | Current Location State  | NM |
      | Date of Birth           | 08/14/1992 |
      | Delivery Country        | United States |
      | Delivery State          | New Mexico |
      | Doctor Name             | Dr. Smaranda Vandeventer |
      | Email                   | patrizia.ayan21@yopmail.com |
      | Expiry Date             | 12/29 |
      | First Name              | Patrizia |
      | Height                  | 65 |
      | ID Verification Image   | ID_Verification_data11.png |
      | ID Verification Type    | SSN Only |
      | Last Name               | Birtwistle |
      | Patient Password        | Password@123 |
      | Phone                   | 5055550481 |
      | Residential State       | NM |
      | SSN                     | 1234 |
      | Security Code           | 123 |
      | State                   | New Mexico |
      | Unit System             | Imperial (lbs/inches) |
      | Weight                  | 146 |
      | Weight Loss Goal        | 21-50 lbs |
      | ZIP Code                | 87501 |
      | Zipcode                 | 87501 |
    And Pateint_Portal product data
      | Expected Price                                                                                                                                                                                       | 40.00 |
      | Intake Q&A - Are you currently taking any of the following medicines or supplements, either regularly or as needed? Select all that apply. Select None only if you take no medicines or supplements. | Melatonin |
      | Intake Q&A - Are you pregnant, breastfeeding, or planning a pregnancy?                                                                                                                               | No |
      | Intake Q&A - Describe the treatments or changes you have tried for sleep and how they worked. Enter None if you have tried none.                                                                     | Tried a regular bedtime and reduced evening screen time; sleep difficulty continues. |
      | Intake Q&A - Describe your caffeine, nicotine, alcohol, cannabis or other substance use, including amount and frequency. Enter None if you use none.                                                 | I drink one 8-ounce cup of coffee most mornings and have one glass of wine about once a month. I do not use nicotine, cannabis, or other substances. |
      | Intake Q&A - Do you snore loudly, wake up gasping, or have a diagnosis of sleep apnea?                                                                                                               | No |
      | Intake Q&A - How long have you had this sleep difficulty?                                                                                                                                            | 3 months or longer |
      | Intake Q&A - How many nights a week do you have difficulty sleeping?                                                                                                                                 | 3-4 nights |
      | Intake Q&A - How much does poor sleep affect your daytime activities?                                                                                                                                | Mildly |
      | Intake Q&A - List all medicines and supplements you currently take, including doses and frequency. Enter None if you take none.                                                                      | Melatonin, dose unknown, taken on some nights. |
      | Intake Q&A - List your allergies and what reaction each causes. Enter None if you have no known allergies.                                                                                           | Grass pollen causes sneezing and watery eyes in spring. Nickel jewelry leaves an itchy rash where it touches my skin. |
      | Intake Q&A - List your medical conditions, relevant mental health history, and significant past illnesses or operations. Enter None if you have none to report.                                      | I have seasonal allergic rhinitis and have had trouble falling asleep for several months. I had an appendectomy in 2016 and recovered fully. |
      | Intake Q&A - What is your main sleep difficulty?                                                                                                                                                     | Falling asleep |
      | Intake Reason                                                                                                                                                                                        | Sleep or insomnia |
      | Notes                                                                                                                                                                                                | I would like to discuss sleep quality, occasional sleeplessness, and appropriate sleep support options. |
      | Proceed to Checkout Directly                                                                                                                                                                         | true |
      | Product Name                                                                                                                                                                                         | AsterSomnera Sleep Support Tablets |
      | Subscription Type                                                                                                                                                                                    | One-Time Sale |
      | Swap Desired Product                                                                                                                                                                                 | AsterSomnera Sleep Support Tablets - 60 Tablet Supply |
      | Swap Health Changes                                                                                                                                                                                  | No new allergies, diagnoses, or medicines since I started this treatment. |
      | Swap Reason                                                                                                                                                                                          | The 30-tablet supply runs out before my refill date in weeks with poor sleep. I would like the 60-tablet supply. |
      | Swap Side Effects                                                                                                                                                                                    | Mild morning grogginess on a few days in the first week. No headaches, nausea, or unusual dreams. |
      | Swap Treatment Effectiveness                                                                                                                                                                         | It has helped somewhat |
      | Treatment Variant                                                                                                                                                                                    | 30 Tablet Supply |
      | VRIO Offer ID                                                                                                                                                                                        | [blank] |
      | VRIO Product ID                                                                                                                                                                                      | [blank] |
    When Video_Visit_Check runs

  Scenario: Patient_Profile_details_Edit | Patrizia Birtwistle | Marcella Dalrymple
    Given Pateint_Portal patient data
      | Address                 | 1421 QA Cerrillos Road |
      | Biological Sex at Birth | Female |
      | Card Number             | 1444444444444440 |
      | Cardholder Name         | Patrizia Birtwistle |
      | City                    | Santa Fe |
      | Current Location State  | NM |
      | Date of Birth           | 08/14/1992 |
      | Delivery Country        | United States |
      | Delivery State          | New Mexico |
      | Doctor Name             | Dr. Smaranda Vandeventer |
      | Email                   | patrizia.ayan21@yopmail.com |
      | Expiry Date             | 12/29 |
      | First Name              | Patrizia |
      | Height                  | 65 |
      | ID Verification Image   | ID_Verification_data11.png |
      | ID Verification Type    | SSN Only |
      | Last Name               | Birtwistle |
      | Patient Password        | Password@123 |
      | Phone                   | 5055550481 |
      | Residential State       | NM |
      | SSN                     | 1234 |
      | Security Code           | 123 |
      | State                   | New Mexico |
      | Unit System             | Imperial (lbs/inches) |
      | Weight                  | 146 |
      | Weight Loss Goal        | 21-50 lbs |
      | ZIP Code                | 87501 |
      | Zipcode                 | 87501 |
    And Pateint_Portal edit patient data
      | First Name   | Marcella |
      | Last Name    | Dalrymple |
      | Middle Name  | Jane |
      | Phone Number | 6025550254 |
    When Patient_Profile_details_Edit runs

  Scenario: Intake_form_filling | Patrizia Birtwistle | AsterSomnera Sleep Support Tablets
    Given Pateint_Portal patient data
      | Address                 | 1421 QA Cerrillos Road |
      | Biological Sex at Birth | Female |
      | Card Number             | 1444444444444440 |
      | Cardholder Name         | Patrizia Birtwistle |
      | City                    | Santa Fe |
      | Current Location State  | NM |
      | Date of Birth           | 08/14/1992 |
      | Delivery Country        | United States |
      | Delivery State          | New Mexico |
      | Doctor Name             | Dr. Smaranda Vandeventer |
      | Email                   | patrizia.ayan21@yopmail.com |
      | Expiry Date             | 12/29 |
      | First Name              | Patrizia |
      | Height                  | 65 |
      | ID Verification Image   | ID_Verification_data11.png |
      | ID Verification Type    | SSN Only |
      | Last Name               | Birtwistle |
      | Patient Password        | Password@123 |
      | Phone                   | 5055550481 |
      | Residential State       | NM |
      | SSN                     | 1234 |
      | Security Code           | 123 |
      | State                   | New Mexico |
      | Unit System             | Imperial (lbs/inches) |
      | Weight                  | 146 |
      | Weight Loss Goal        | 21-50 lbs |
      | ZIP Code                | 87501 |
      | Zipcode                 | 87501 |
    And Pateint_Portal product data
      | Expected Price                                                                                                                                                                                       | 40.00 |
      | Intake Q&A - Are you currently taking any of the following medicines or supplements, either regularly or as needed? Select all that apply. Select None only if you take no medicines or supplements. | Melatonin |
      | Intake Q&A - Are you pregnant, breastfeeding, or planning a pregnancy?                                                                                                                               | No |
      | Intake Q&A - Describe the treatments or changes you have tried for sleep and how they worked. Enter None if you have tried none.                                                                     | Tried a regular bedtime and reduced evening screen time; sleep difficulty continues. |
      | Intake Q&A - Describe your caffeine, nicotine, alcohol, cannabis or other substance use, including amount and frequency. Enter None if you use none.                                                 | I drink one 8-ounce cup of coffee most mornings and have one glass of wine about once a month. I do not use nicotine, cannabis, or other substances. |
      | Intake Q&A - Do you snore loudly, wake up gasping, or have a diagnosis of sleep apnea?                                                                                                               | No |
      | Intake Q&A - How long have you had this sleep difficulty?                                                                                                                                            | 3 months or longer |
      | Intake Q&A - How many nights a week do you have difficulty sleeping?                                                                                                                                 | 3-4 nights |
      | Intake Q&A - How much does poor sleep affect your daytime activities?                                                                                                                                | Mildly |
      | Intake Q&A - List all medicines and supplements you currently take, including doses and frequency. Enter None if you take none.                                                                      | Melatonin, dose unknown, taken on some nights. |
      | Intake Q&A - List your allergies and what reaction each causes. Enter None if you have no known allergies.                                                                                           | Grass pollen causes sneezing and watery eyes in spring. Nickel jewelry leaves an itchy rash where it touches my skin. |
      | Intake Q&A - List your medical conditions, relevant mental health history, and significant past illnesses or operations. Enter None if you have none to report.                                      | I have seasonal allergic rhinitis and have had trouble falling asleep for several months. I had an appendectomy in 2016 and recovered fully. |
      | Intake Q&A - What is your main sleep difficulty?                                                                                                                                                     | Falling asleep |
      | Intake Reason                                                                                                                                                                                        | Sleep or insomnia |
      | Notes                                                                                                                                                                                                | I would like to discuss sleep quality, occasional sleeplessness, and appropriate sleep support options. |
      | Proceed to Checkout Directly                                                                                                                                                                         | true |
      | Product Name                                                                                                                                                                                         | AsterSomnera Sleep Support Tablets |
      | Subscription Type                                                                                                                                                                                    | One-Time Sale |
      | Swap Desired Product                                                                                                                                                                                 | AsterSomnera Sleep Support Tablets - 60 Tablet Supply |
      | Swap Health Changes                                                                                                                                                                                  | No new allergies, diagnoses, or medicines since I started this treatment. |
      | Swap Reason                                                                                                                                                                                          | The 30-tablet supply runs out before my refill date in weeks with poor sleep. I would like the 60-tablet supply. |
      | Swap Side Effects                                                                                                                                                                                    | Mild morning grogginess on a few days in the first week. No headaches, nausea, or unusual dreams. |
      | Swap Treatment Effectiveness                                                                                                                                                                         | It has helped somewhat |
      | Treatment Variant                                                                                                                                                                                    | 30 Tablet Supply |
      | VRIO Offer ID                                                                                                                                                                                        | [blank] |
      | VRIO Product ID                                                                                                                                                                                      | [blank] |
    When Intake_form_filling runs

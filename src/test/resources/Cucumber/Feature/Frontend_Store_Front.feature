Feature: Frontend_Store_Front with Cucumber

  # Each scenario is one row of the TestNG data provider; each data step's table goes into the TestNG method as a map (DataTable asMap).
  # [blank] = empty value.

  Scenario: Product_Choose | Patrizia Birtwistle | AsterSomnera Sleep Support Tablets
    Given Frontend_Store_Front patient data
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
    And Frontend_Store_Front product data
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
    When Product_Choose runs

  Scenario: Multiple_Product_Choose | Patrizia Birtwistle | AsterMigraNova Migraine Wellness Tablets, AsterSomnera Sleep Support Tablets, AsterRosaCalm Facial Serum, AsterMigraEase Headache Support Tablets
    Given Frontend_Store_Front patient data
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
    And Frontend_Store_Front cart product data
      | Expected Price                                                                                                                                                                                       | 49.99 |
      | Intake Q&A - Are you currently taking any of the following medicines or supplements, either regularly or as needed? Select all that apply. Select None only if you take no medicines or supplements. | Sumatriptan |
      | Intake Q&A - Are you pregnant, breastfeeding, or planning a pregnancy?                                                                                                                               | No |
      | Intake Q&A - Before or during your usual headaches, do you notice symptoms that go away, such as flashing lights, zigzag lines, or tingling?                                                         | Yes |
      | Intake Q&A - Describe your caffeine, nicotine, alcohol, cannabis or other substance use, including amount and frequency. Enter None if you use none.                                                 | I drink one cup of coffee three mornings a week and one 12-ounce beer about once a month. |
      | Intake Q&A - Describe your usual headache: where it hurts, severity, and any nausea, light or sound sensitivity, visual changes, or other symptoms.                                                  | I get strong pulsing pain on one side of my head, nausea, and sensitivity to both light and sound. |
      | Intake Q&A - Do you currently have a sudden extremely severe headache, new weakness, difficulty speaking, confusion, or loss of vision?                                                              | No |
      | Intake Q&A - Has a clinician previously diagnosed you with migraine?                                                                                                                                 | Yes |
      | Intake Q&A - How long does a typical headache last?                                                                                                                                                  | More than 24 hours up to 3 days |
      | Intake Q&A - How much do your headaches interfere with work, school, or usual daily activities?                                                                                                      | I cannot carry out usual activities |
      | Intake Q&A - If you notice these symptoms, describe what happens, when it starts in relation to the headache, and how long it lasts.                                                                 | A shimmering spot slowly spreads across my vision before some attacks. It usually clears within 20 minutes. |
      | Intake Q&A - In the last 30 days, on how many days did you take medicine to relieve a headache?                                                                                                      | 1-4 days |
      | Intake Q&A - List all medicines and supplements you currently take, including doses and frequency. Enter None if you take none.                                                                      | Sumatriptan, dose unknown, taken as prescribed during attacks. I used it on four days in the last 30 days. |
      | Intake Q&A - List headache treatments you have tried, how often you use them, and how they worked. Enter None if you have tried none.                                                                | Sumatriptan gave partial relief on four days this month. Rest in a quiet, dark room helped me get through longer attacks. |
      | Intake Q&A - List your allergies and what reaction each causes. Enter None if you have no known allergies.                                                                                           | Cat dander causes itchy eyes and congestion. Some scented lotions leave an itchy rash on my arms. |
      | Intake Q&A - List your medical conditions, relevant mental health history, and significant past illnesses or operations. Enter None if you have none to report.                                      | A clinician diagnosed migraine in 2023. I also have seasonal allergic rhinitis and recovered fully after a sinus infection in 2022. |
      | Intake Q&A - On how many days a month do you have a headache?                                                                                                                                        | 4-14 days |
      | Intake Q&A - When did your headaches start, and have they recently changed in frequency, severity, or location?                                                                                      | These headaches began about three years ago. They have affected roughly eight days per month for the last six months. |
      | Intake Reason                                                                                                                                                                                        | Migraine or recurring headaches |
      | Notes                                                                                                                                                                                                | Poor sleep sometimes precedes a longer attack. I would like the clinician to review my recent headache diary. |
      | Proceed to Checkout Directly                                                                                                                                                                         | false |
      | Product Name                                                                                                                                                                                         | AsterMigraNova Migraine Wellness Tablets |
      | Subscription Type                                                                                                                                                                                    | One-Time Sale |
      | Swap Desired Product                                                                                                                                                                                 | AsterMigraEase Headache Support Tablets - AsterMigraEase Headache Support Tablets (Single item) |
      | Swap Health Changes                                                                                                                                                                                  | No new allergies or diagnoses. I started a magnesium glycinate supplement, 200 mg nightly, three weeks ago. |
      | Swap Reason                                                                                                                                                                                          | My migraine days have dropped to one or two a month. I would like to move to a lighter headache support product for the occasional tension headache. |
      | Swap Side Effects                                                                                                                                                                                    | Mild drowsiness for a few hours after a dose on two occasions. No nausea, rash, or dizziness. |
      | Swap Treatment Effectiveness                                                                                                                                                                         | It has helped somewhat |
      | Treatment Variant                                                                                                                                                                                    | AsterMigraNova - 60 Tablets |
      | VRIO Offer ID                                                                                                                                                                                        | [blank] |
      | VRIO Product ID                                                                                                                                                                                      | [blank] |
    And Frontend_Store_Front cart product data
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
    And Frontend_Store_Front cart product data
      | Checkout Only                                                                                                                                                                                        | false |
      | Expected Price                                                                                                                                                                                       | 29.45 |
      | Intake Q&A - Are you currently taking any of the following medicines or supplements, either regularly or as needed? Select all that apply. Select None only if you take no medicines or supplements. | Sumatriptan |
      | Intake Q&A - Are you pregnant, breastfeeding, or planning a pregnancy?                                                                                                                               | No |
      | Intake Q&A - Before or during your usual headaches, do you notice symptoms that go away, such as flashing lights, zigzag lines, or tingling?                                                         | Yes |
      | Intake Q&A - Describe your caffeine, nicotine, alcohol, cannabis or other substance use, including amount and frequency. Enter None if you use none.                                                 | I drink one cup of coffee three mornings a week and one 12-ounce beer about once a month. |
      | Intake Q&A - Describe your usual headache: where it hurts, severity, and any nausea, light or sound sensitivity, visual changes, or other symptoms.                                                  | I get strong pulsing pain on one side of my head, nausea, and sensitivity to both light and sound. |
      | Intake Q&A - Do you currently have a sudden extremely severe headache, new weakness, difficulty speaking, confusion, or loss of vision?                                                              | No |
      | Intake Q&A - Has a clinician previously diagnosed you with migraine?                                                                                                                                 | Yes |
      | Intake Q&A - How long does a typical headache last?                                                                                                                                                  | More than 24 hours up to 3 days |
      | Intake Q&A - How much do your headaches interfere with work, school, or usual daily activities?                                                                                                      | I cannot carry out usual activities |
      | Intake Q&A - If you notice these symptoms, describe what happens, when it starts in relation to the headache, and how long it lasts.                                                                 | A shimmering spot slowly spreads across my vision before some attacks. It usually clears within 20 minutes. |
      | Intake Q&A - In the last 30 days, on how many days did you take medicine to relieve a headache?                                                                                                      | 1-4 days |
      | Intake Q&A - List all medicines and supplements you currently take, including doses and frequency. Enter None if you take none.                                                                      | Sumatriptan, dose unknown, taken as prescribed during attacks. I used it on four days in the last 30 days. |
      | Intake Q&A - List headache treatments you have tried, how often you use them, and how they worked. Enter None if you have tried none.                                                                | Sumatriptan gave partial relief on four days this month. Rest in a quiet, dark room helped me get through longer attacks. |
      | Intake Q&A - List your allergies and what reaction each causes. Enter None if you have no known allergies.                                                                                           | Cat dander causes itchy eyes and congestion. Some scented lotions leave an itchy rash on my arms. |
      | Intake Q&A - List your medical conditions, relevant mental health history, and significant past illnesses or operations. Enter None if you have none to report.                                      | A clinician diagnosed migraine in 2023. I also have seasonal allergic rhinitis and recovered fully after a sinus infection in 2022. |
      | Intake Q&A - On how many days a month do you have a headache?                                                                                                                                        | 4-14 days |
      | Intake Q&A - When did your headaches start, and have they recently changed in frequency, severity, or location?                                                                                      | These headaches began about three years ago. They have affected roughly eight days per month for the last six months. |
      | Intake Reason                                                                                                                                                                                        | Migraine or recurring headaches |
      | Notes                                                                                                                                                                                                | Poor sleep sometimes precedes a longer attack. I would like the clinician to review my recent headache diary. |
      | Proceed to Checkout Directly                                                                                                                                                                         | true |
      | Product Name                                                                                                                                                                                         | AsterRosaCalm Facial Serum |
      | Product Type                                                                                                                                                                                         | Prescription |
      | Subscription Type                                                                                                                                                                                    | One-Time Sale |
      | Swap Desired Product                                                                                                                                                                                 | AsterMigraEase Headache Support Tablets - AsterMigraEase Headache Support Tablets (Single item) |
      | Swap Health Changes                                                                                                                                                                                  | No new allergies or diagnoses. I started a magnesium glycinate supplement, 200 mg nightly, three weeks ago. |
      | Swap Reason                                                                                                                                                                                          | My migraine days have dropped to one or two a month. I would like to move to a lighter headache support product for the occasional tension headache. |
      | Swap Side Effects                                                                                                                                                                                    | Mild drowsiness for a few hours after a dose on two occasions. No nausea, rash, or dizziness. |
      | Swap Treatment Effectiveness                                                                                                                                                                         | It has helped somewhat |
      | Treatment Variant                                                                                                                                                                                    | [blank] |
      | VRIO Offer ID                                                                                                                                                                                        | [blank] |
      | VRIO Product ID                                                                                                                                                                                      | [blank] |
    And Frontend_Store_Front cart product data
      | Expected Price                                                                                                                                                                                       | 47.90 |
      | Intake Q&A - Are you currently taking any of the following medicines or supplements, either regularly or as needed? Select all that apply. Select None only if you take no medicines or supplements. | Sumatriptan |
      | Intake Q&A - Are you pregnant, breastfeeding, or planning a pregnancy?                                                                                                                               | No |
      | Intake Q&A - Before or during your usual headaches, do you notice symptoms that go away, such as flashing lights, zigzag lines, or tingling?                                                         | Yes |
      | Intake Q&A - Describe your caffeine, nicotine, alcohol, cannabis or other substance use, including amount and frequency. Enter None if you use none.                                                 | I drink one cup of coffee three mornings a week and one 12-ounce beer about once a month. |
      | Intake Q&A - Describe your usual headache: where it hurts, severity, and any nausea, light or sound sensitivity, visual changes, or other symptoms.                                                  | I get strong pulsing pain on one side of my head, nausea, and sensitivity to both light and sound. |
      | Intake Q&A - Do you currently have a sudden extremely severe headache, new weakness, difficulty speaking, confusion, or loss of vision?                                                              | No |
      | Intake Q&A - Has a clinician previously diagnosed you with migraine?                                                                                                                                 | Yes |
      | Intake Q&A - How long does a typical headache last?                                                                                                                                                  | More than 24 hours up to 3 days |
      | Intake Q&A - How much do your headaches interfere with work, school, or usual daily activities?                                                                                                      | I cannot carry out usual activities |
      | Intake Q&A - If you notice these symptoms, describe what happens, when it starts in relation to the headache, and how long it lasts.                                                                 | A shimmering spot slowly spreads across my vision before some attacks. It usually clears within 20 minutes. |
      | Intake Q&A - In the last 30 days, on how many days did you take medicine to relieve a headache?                                                                                                      | 1-4 days |
      | Intake Q&A - List all medicines and supplements you currently take, including doses and frequency. Enter None if you take none.                                                                      | Sumatriptan, dose unknown, taken as prescribed during attacks. I used it on four days in the last 30 days. |
      | Intake Q&A - List headache treatments you have tried, how often you use them, and how they worked. Enter None if you have tried none.                                                                | Sumatriptan gave partial relief on four days this month. Rest in a quiet, dark room helped me get through longer attacks. |
      | Intake Q&A - List your allergies and what reaction each causes. Enter None if you have no known allergies.                                                                                           | Cat dander causes itchy eyes and congestion. Some scented lotions leave an itchy rash on my arms. |
      | Intake Q&A - List your medical conditions, relevant mental health history, and significant past illnesses or operations. Enter None if you have none to report.                                      | A clinician diagnosed migraine in 2023. I also have seasonal allergic rhinitis and recovered fully after a sinus infection in 2022. |
      | Intake Q&A - On how many days a month do you have a headache?                                                                                                                                        | 4-14 days |
      | Intake Q&A - When did your headaches start, and have they recently changed in frequency, severity, or location?                                                                                      | These headaches began about three years ago. They have affected roughly eight days per month for the last six months. |
      | Intake Reason                                                                                                                                                                                        | Migraine or recurring headaches |
      | Notes                                                                                                                                                                                                | Poor sleep sometimes precedes a longer attack. I would like the clinician to review my recent headache diary. |
      | Proceed to Checkout Directly                                                                                                                                                                         | true |
      | Product Name                                                                                                                                                                                         | AsterMigraEase Headache Support Tablets |
      | Subscription Type                                                                                                                                                                                    | One-Time Sale |
      | Swap Desired Product                                                                                                                                                                                 | AsterMigraEase Headache Support Tablets - AsterMigraEase Headache Support Tablets (Single item) |
      | Swap Health Changes                                                                                                                                                                                  | No new allergies or diagnoses. I started a magnesium glycinate supplement, 200 mg nightly, three weeks ago. |
      | Swap Reason                                                                                                                                                                                          | My migraine days have dropped to one or two a month. I would like to move to a lighter headache support product for the occasional tension headache. |
      | Swap Side Effects                                                                                                                                                                                    | Mild drowsiness for a few hours after a dose on two occasions. No nausea, rash, or dizziness. |
      | Swap Treatment Effectiveness                                                                                                                                                                         | It has helped somewhat |
      | Treatment Variant                                                                                                                                                                                    | AsterMigraEase Headache Support Tablets |
      | VRIO Offer ID                                                                                                                                                                                        | [blank] |
      | VRIO Product ID                                                                                                                                                                                      | [blank] |
    When Multiple_Product_Choose runs

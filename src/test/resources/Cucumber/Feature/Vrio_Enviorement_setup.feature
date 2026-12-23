Feature: Vrio_Enviorement_setup with Cucumber

  # Each scenario is one row of the TestNG data provider; each data step's table goes into the TestNG method as a map (DataTable asMap).
  # [blank] = empty value.

  Scenario: Campaign_Add | AsterMD Men's Health Access Campaign
    Given Vrio_Enviorement_setup campaign data
      | Active           | Yes |
      | Merchant Account | 60 - AbundRx Merchant |
      | Name             | AsterMD Men's Health Access Campaign |
      | Notes            | Telehealth campaign supporting eligible patients with confidential online consultation, treatment assessment, prescription review, medicine access, and ongoing healthcare support. |
      | Payment Type     | Merchant |
    When Campaign_Add runs

  Scenario: Campaign_Add | AsterMD Men's Wellness Care Campaign
    Given Vrio_Enviorement_setup campaign data
      | Active           | Yes |
      | Merchant Account | 60 - AbundRx Merchant |
      | Name             | AsterMD Men's Wellness Care Campaign |
      | Notes            | Digital healthcare campaign supporting adult patients through online clinical assessment, treatment guidance, medicine-management services, and scheduled follow-up care. |
      | Payment Type     | Merchant |
    When Campaign_Add runs

  Scenario: Campaign_Add | AsterMD Vitality Support Campaign
    Given Vrio_Enviorement_setup campaign data
      | Active           | Yes |
      | Merchant Account | 60 - AbundRx Merchant |
      | Name             | AsterMD Vitality Support Campaign |
      | Notes            | Patient-focused telehealth campaign providing wellness assessment, clinician consultation, suitable treatment support, medicine access, and continued digital care. |
      | Payment Type     | Merchant |
    When Campaign_Add runs

  Scenario: Campaign_Add | AsterMD Hormone Health Management Campaign
    Given Vrio_Enviorement_setup campaign data
      | Active           | Yes |
      | Merchant Account | 60 - AbundRx Merchant |
      | Name             | AsterMD Hormone Health Management Campaign |
      | Notes            | Telehealth campaign supporting hormone-related healthcare through patient intake, clinician assessment, laboratory review where applicable, treatment selection, and ongoing monitoring. |
      | Payment Type     | Merchant |
    When Campaign_Add runs

  Scenario: Campaign_Add | AsterMD Reproductive Wellness Campaign
    Given Vrio_Enviorement_setup campaign data
      | Active           | Yes |
      | Merchant Account | 60 - AbundRx Merchant |
      | Name             | AsterMD Reproductive Wellness Campaign |
      | Notes            | Healthcare campaign supporting eligible patients through digital consultation, clinical assessment, relevant laboratory workflows, treatment guidance, and ongoing care management. |
      | Payment Type     | Merchant |
    When Campaign_Add runs

  Scenario: Campaign_Add | AsterMD Hair Restoration Care Campaign
    Given Vrio_Enviorement_setup campaign data
      | Active           | Yes |
      | Merchant Account | 60 - AbundRx Merchant |
      | Name             | AsterMD Hair Restoration Care Campaign |
      | Notes            | Telehealth campaign supporting patients with hair and scalp concerns through online assessment, treatment selection, medicine access, progress monitoring, and follow-up care. |
      | Payment Type     | Merchant |
    When Campaign_Add runs

  Scenario: Campaign_Add | AsterMD Scalp Wellness Support Campaign
    Given Vrio_Enviorement_setup campaign data
      | Active           | Yes |
      | Merchant Account | 60 - AbundRx Merchant |
      | Name             | AsterMD Scalp Wellness Support Campaign |
      | Notes            | Digital dermatology campaign providing assessment and care support for patients experiencing scalp and hair-health concerns requiring structured treatment management. |
      | Payment Type     | Merchant |
    When Campaign_Add runs

  Scenario: Campaign_Add | AsterMD Medical Weight Care Campaign
    Given Vrio_Enviorement_setup campaign data
      | Active           | Yes |
      | Merchant Account | 60 - AbundRx Merchant |
      | Name             | AsterMD Medical Weight Care Campaign |
      | Notes            | Telehealth campaign supporting weight-management patients with clinical assessment, treatment eligibility review, medicine-management services, lifestyle guidance, and progress monitoring. |
      | Payment Type     | Merchant |
    When Campaign_Add runs

  Scenario: Campaign_Add | AsterMD Healthy Weight Support Campaign
    Given Vrio_Enviorement_setup campaign data
      | Active           | Yes |
      | Merchant Account | 60 - AbundRx Merchant |
      | Name             | AsterMD Healthy Weight Support Campaign |
      | Notes            | Digital care campaign focused on sustainable weight management through patient assessment, treatment guidance, metabolic-health support, and regular follow-up. |
      | Payment Type     | Merchant |
    When Campaign_Add runs

  Scenario: Campaign_Add | AsterMD Metabolic Wellness Campaign
    Given Vrio_Enviorement_setup campaign data
      | Active           | Yes |
      | Merchant Account | 60 - AbundRx Merchant |
      | Name             | AsterMD Metabolic Wellness Campaign |
      | Notes            | Telehealth campaign supporting patients requiring metabolic-health assessment, laboratory review, clinician consultation, medicine management, and ongoing health monitoring. |
      | Payment Type     | Merchant |
    When Campaign_Add runs

  Scenario: Campaign_Add | AsterMD Glucose Care Management Campaign
    Given Vrio_Enviorement_setup campaign data
      | Active           | Yes |
      | Merchant Account | 60 - AbundRx Merchant |
      | Name             | AsterMD Glucose Care Management Campaign |
      | Notes            | Digital healthcare campaign supporting glucose-management workflows through patient assessment, treatment review, laboratory monitoring, medicine support, and continued follow-up. |
      | Payment Type     | Merchant |
    When Campaign_Add runs

  Scenario: Campaign_Add | AsterMD Restful Sleep Care Campaign
    Given Vrio_Enviorement_setup campaign data
      | Active           | Yes |
      | Merchant Account | 60 - AbundRx Merchant |
      | Name             | AsterMD Restful Sleep Care Campaign |
      | Notes            | Telehealth sleep-care campaign supporting patients with persistent sleep concerns through clinical assessment, treatment review, medicine-management services, and follow-up care. |
      | Payment Type     | Merchant |
    When Campaign_Add runs

  Scenario: Campaign_Add | AsterMD Sleep Wellness Support Campaign
    Given Vrio_Enviorement_setup campaign data
      | Active           | Yes |
      | Merchant Account | 60 - AbundRx Merchant |
      | Name             | AsterMD Sleep Wellness Support Campaign |
      | Notes            | Digital health campaign designed to support patients experiencing sleep-quality concerns through online evaluation, healthcare guidance, and appropriate treatment pathways. |
      | Payment Type     | Merchant |
    When Campaign_Add runs

  Scenario: Campaign_Add | AsterMD Calm Mind Care Campaign
    Given Vrio_Enviorement_setup campaign data
      | Active           | Yes |
      | Merchant Account | 60 - AbundRx Merchant |
      | Name             | AsterMD Calm Mind Care Campaign |
      | Notes            | Confidential telehealth campaign supporting emotional wellbeing through patient assessment, clinician consultation, treatment planning, medicine review, and continued care. |
      | Payment Type     | Merchant |
    When Campaign_Add runs

  Scenario: Campaign_Add | AsterMD Mood Wellness Support Campaign
    Given Vrio_Enviorement_setup campaign data
      | Active           | Yes |
      | Merchant Account | 60 - AbundRx Merchant |
      | Name             | AsterMD Mood Wellness Support Campaign |
      | Notes            | Digital wellness campaign supporting patients through structured assessment, treatment guidance, ongoing clinical review, and appropriate healthcare-management services. |
      | Payment Type     | Merchant |
    When Campaign_Add runs

  Scenario: Campaign_Add | AsterMD Focus and Productivity Care Campaign
    Given Vrio_Enviorement_setup campaign data
      | Active           | Yes |
      | Merchant Account | 60 - AbundRx Merchant |
      | Name             | AsterMD Focus and Productivity Care Campaign |
      | Notes            | Telehealth campaign supporting patients experiencing attention and concentration concerns through clinical evaluation, treatment review, medicine-management services, and continued care. |
      | Payment Type     | Merchant |
    When Campaign_Add runs

  Scenario: Campaign_Add | AsterMD Clear Skin Treatment Campaign
    Given Vrio_Enviorement_setup campaign data
      | Active           | Yes |
      | Merchant Account | 60 - AbundRx Merchant |
      | Name             | AsterMD Clear Skin Treatment Campaign |
      | Notes            | Online dermatology campaign providing skin assessment, treatment selection, medicine-management support, progress monitoring, and follow-up care. |
      | Payment Type     | Merchant |
    When Campaign_Add runs

  Scenario: Campaign_Add | AsterMD Skin Barrier Wellness Campaign
    Given Vrio_Enviorement_setup campaign data
      | Active           | Yes |
      | Merchant Account | 60 - AbundRx Merchant |
      | Name             | AsterMD Skin Barrier Wellness Campaign |
      | Notes            | Teledermatology campaign supporting patients with recurring skin irritation and barrier-related concerns through assessment, treatment guidance, medicine access, and ongoing care. |
      | Payment Type     | Merchant |
    When Campaign_Add runs

  Scenario: Campaign_Add | AsterMD Facial Skin Care Campaign
    Given Vrio_Enviorement_setup campaign data
      | Active           | Yes |
      | Merchant Account | 60 - AbundRx Merchant |
      | Name             | AsterMD Facial Skin Care Campaign |
      | Notes            | Digital dermatology campaign supporting facial skin concerns through online consultation, treatment assessment, medicine access, progress monitoring, and ongoing care. |
      | Payment Type     | Merchant |
    When Campaign_Add runs

  Scenario: Campaign_Add | AsterMD Headache Relief Care Campaign
    Given Vrio_Enviorement_setup campaign data
      | Active           | Yes |
      | Merchant Account | 60 - AbundRx Merchant |
      | Name             | AsterMD Headache Relief Care Campaign |
      | Notes            | Telehealth campaign supporting recurring headache concerns through clinical assessment, treatment planning, medicine-management services, symptom monitoring, and follow-up care. |
      | Payment Type     | Merchant |
    When Campaign_Add runs

  Scenario: item_Add_Vrio | AsterGrip Acupressure Wristband
    Given Vrio_Enviorement_setup product data
      | Category                               | Migraine Neurological Care Products |
      | Condition Treated                      | [blank] |
      | Default Price                          | 10.99 |
      | Default SKU / Identifier               | AST-AMN-ADD-908 |
      | Description                            | A fictional acupressure wristband pair for testing optional add-on purchases with AsterMigraNova Migraine Wellness Tablets, including quantity limits, inventory tracking, and checkout totals. |
      | Intake Form                            | [blank] |
      | Intro Price                            | [blank] |
      | Lab Test                               | No |
      | Maximum Buy Quantity                   | 3 |
      | Minimum Buy Quantity                   | 1 |
      | Pricing Type                           | Single Item |
      | Product Image                          | C:\\Users\\CODECLOUDS-AYAN\\OneDrive\\Documents\\Automation Projects\\Aster_MD_Project\\Aster MD\\Images\\AsterGrip Acupressure Wristband.png |
      | Product Name                           | AsterGrip Acupressure Wristband |
      | Product Type                           | Add-On |
      | Restrict Multiple Active Prescriptions | No |
      | Sale Price                             | [blank] |
      | Sale Start Date                        | [blank] |
      | Sales End Date                         | [blank] |
      | Stock Count                            | 110 |
      | Visibility                             | Public |
    When item_Add_Vrio runs

  Scenario: Campaign_item_Add | AsterGrip Acupressure Wristband | AsterMD Men's Health Access Campaign | AsterMD Quarterly Health Management Offer
    Given Vrio_Enviorement_setup product data
      | Category                               | Migraine Neurological Care Products |
      | Condition Treated                      | [blank] |
      | Default Price                          | 10.99 |
      | Default SKU / Identifier               | AST-AMN-ADD-908 |
      | Description                            | A fictional acupressure wristband pair for testing optional add-on purchases with AsterMigraNova Migraine Wellness Tablets, including quantity limits, inventory tracking, and checkout totals. |
      | Intake Form                            | [blank] |
      | Intro Price                            | [blank] |
      | Lab Test                               | No |
      | Maximum Buy Quantity                   | 3 |
      | Minimum Buy Quantity                   | 1 |
      | Pricing Type                           | Single Item |
      | Product Image                          | C:\\Users\\CODECLOUDS-AYAN\\OneDrive\\Documents\\Automation Projects\\Aster_MD_Project\\Aster MD\\Images\\AsterGrip Acupressure Wristband.png |
      | Product Name                           | AsterGrip Acupressure Wristband |
      | Product Type                           | Add-On |
      | Restrict Multiple Active Prescriptions | No |
      | Sale Price                             | [blank] |
      | Sale Start Date                        | [blank] |
      | Sales End Date                         | [blank] |
      | Stock Count                            | 110 |
      | Visibility                             | Public |
    And Vrio_Enviorement_setup campaign data
      | Active           | Yes |
      | Merchant Account | 60 - AbundRx Merchant |
      | Name             | AsterMD Men's Health Access Campaign |
      | Notes            | Telehealth campaign supporting eligible patients with confidential online consultation, treatment assessment, prescription review, medicine access, and ongoing healthcare support. |
      | Payment Type     | Merchant |
    And Vrio_Enviorement_setup offer data
      | Charge Frequency    | Quarterly |
      | Name                | AsterMD Quarterly Health Management Offer |
      | Offer Configuration | Shared |
      | Offer Type          | Recurring |
    When Campaign_item_Add runs

  Scenario: Offer_Add_Vrio | AsterGrip Acupressure Wristband | AsterMD Quarterly Health Management Offer
    Given Vrio_Enviorement_setup product data
      | Category                               | Migraine Neurological Care Products |
      | Condition Treated                      | [blank] |
      | Default Price                          | 10.99 |
      | Default SKU / Identifier               | AST-AMN-ADD-908 |
      | Description                            | A fictional acupressure wristband pair for testing optional add-on purchases with AsterMigraNova Migraine Wellness Tablets, including quantity limits, inventory tracking, and checkout totals. |
      | Intake Form                            | [blank] |
      | Intro Price                            | [blank] |
      | Lab Test                               | No |
      | Maximum Buy Quantity                   | 3 |
      | Minimum Buy Quantity                   | 1 |
      | Pricing Type                           | Single Item |
      | Product Image                          | C:\\Users\\CODECLOUDS-AYAN\\OneDrive\\Documents\\Automation Projects\\Aster_MD_Project\\Aster MD\\Images\\AsterGrip Acupressure Wristband.png |
      | Product Name                           | AsterGrip Acupressure Wristband |
      | Product Type                           | Add-On |
      | Restrict Multiple Active Prescriptions | No |
      | Sale Price                             | [blank] |
      | Sale Start Date                        | [blank] |
      | Sales End Date                         | [blank] |
      | Stock Count                            | 110 |
      | Visibility                             | Public |
    And Vrio_Enviorement_setup offer data
      | Charge Frequency    | Quarterly |
      | Name                | AsterMD Quarterly Health Management Offer |
      | Offer Configuration | Shared |
      | Offer Type          | Recurring |
    When Offer_Add_Vrio runs

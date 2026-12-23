Feature: Campaign_item_Add with Cucumber

  # Each scenario is one row of the TestNG data provider; each data step's table goes into the TestNG method as a map (DataTable asMap).
  # [blank] = empty value.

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

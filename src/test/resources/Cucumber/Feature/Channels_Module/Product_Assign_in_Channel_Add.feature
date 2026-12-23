Feature: Product_Assign_in_Channel_Add with Cucumber

  # Each scenario is one row of the TestNG data provider; each data step's table goes into the TestNG method as a map (DataTable asMap).
  # [blank] = empty value.

  Scenario: Product_Assign_in_Channel_Add | AsterGrip Acupressure Wristband
    Given Channels_Module product data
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
    When Product_Assign_in_Channel_Add runs

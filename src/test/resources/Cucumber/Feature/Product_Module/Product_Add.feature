Feature: Product_Add with Cucumber

  # Each scenario is one row of the TestNG data provider; each data step's table goes into the TestNG method as a map (DataTable asMap).
  # [blank] = empty value.

  Scenario: Product_Add | Migraine Neurological Care Products | AsterGrip Acupressure Wristband
    Given Product_Module category data
      | Category Name     | Migraine Neurological Care Products |
      | Description       | Neurological-care products intended for patients experiencing recurrent migraine episodes involving headache, sensory sensitivity, nausea, aura, or associated functional impairment. This category may support treatment pathways that review attack frequency, symptom severity, potential triggers, medication use, previous therapeutic response, neurological history, treatment tolerance, and ongoing migraine-control outcomes. |
      | Drug Class / Code | NEU-MNC-422 |
    # No lab test data for this row (the data provider passes an empty map), so its step is left out.
    And Product_Module product data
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
    When Product_Add runs

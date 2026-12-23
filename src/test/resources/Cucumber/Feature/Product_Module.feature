Feature: Product_Module with Cucumber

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

  Scenario: Category_Add | Male Pattern Hair Restoration Products
    Given Product_Module category data
      | Category Name     | Male Pattern Hair Restoration Products |
      | Description       | Hair-restoration products intended for patients experiencing male pattern hair loss characterized by progressive androgen-related thinning and reduced follicular density. Products classified under this category may support treatment programs involving scalp assessment, progression-pattern review, family history, hormonal influence, treatment adherence, hair-density monitoring, and long-term maintenance of therapeutic results. |
      | Drug Class / Code | DERM-MPH-406 |
    When Category_Add runs

  Scenario: Category_Add | Alopecia Scalp Renewal Products
    Given Product_Module category data
      | Category Name     | Alopecia Scalp Renewal Products |
      | Description       | Scalp and follicular-care products intended for patients experiencing alopecia or clinically significant hair loss requiring structured evaluation and supportive management. This category supports products that may be used alongside assessment of scalp health, nutritional status, immune or hormonal factors, hair-loss pattern, treatment history, follicular condition, and measurable changes in hair growth or retention. |
      | Drug Class / Code | DERM-ASR-407 |
    When Category_Add runs

  Scenario: Category_Add | Clinical Obesity Management Products
    Given Product_Module category data
      | Category Name     | Clinical Obesity Management Products |
      | Description       | Medical and supportive products intended for eligible patients with obesity requiring structured weight-management intervention. This category may support treatment programs involving nutritional planning, physical activity, behavioral modification, metabolic laboratory assessment, cardiovascular risk evaluation, monitoring of treatment tolerance, body-weight tracking, and periodic review of long-term weight-management outcomes. |
      | Drug Class / Code | META-COM-408 |
    When Category_Add runs

  Scenario: Category_Add | Healthy Weight Optimization Products
    Given Product_Module category data
      | Category Name     | Healthy Weight Optimization Products |
      | Description       | Products intended to support patients classified as overweight who may benefit from structured body-weight optimization and metabolic-health improvement. Items in this category may be incorporated into care pathways involving dietary guidance, physical activity, behavioral changes, weight monitoring, assessment of metabolic risk factors, lifestyle review, and evaluation of progress toward sustainable healthy-weight targets. |
      | Drug Class / Code | META-HWO-409 |
    When Category_Add runs

  Scenario: Category_Add | Prediabetes Metabolic Support Products
    Given Product_Module category data
      | Category Name     | Prediabetes Metabolic Support Products |
      | Description       | Metabolic-support products intended for patients with prediabetes or elevated glucose-related risk who require structured lifestyle and metabolic-health management. This category may support care programs involving blood-glucose monitoring, nutritional modification, physical activity, weight management, laboratory review, cardiovascular risk assessment, and periodic evaluation of progression toward or prevention of Type 2 diabetes. |
      | Drug Class / Code | META-PMS-410 |
    When Category_Add runs

  Scenario: Category_Add | Type 2 Diabetes Management Products
    Given Product_Module category data
      | Category Name     | Type 2 Diabetes Management Products |
      | Description       | Clinical products intended for management of Type 2 diabetes and associated disturbances in glucose metabolism. Products within this category may be used as part of medically supervised care involving blood-glucose monitoring, HbA1c assessment, dietary management, medication review, metabolic laboratory testing, cardiovascular and renal risk evaluation, treatment adherence monitoring, and ongoing assessment of glycemic control. |
      | Drug Class / Code | META-TDM-411 |
    When Category_Add runs

  Scenario: Category_Add | Insomnia Sleep Regulation Products
    Given Product_Module category data
      | Category Name     | Insomnia Sleep Regulation Products |
      | Description       | Sleep-management products intended for patients experiencing persistent difficulty initiating sleep, maintaining sleep, or obtaining restorative nighttime rest. This category supports products used within insomnia pathways where sleep patterns, medication history, behavioral factors, daytime impairment, lifestyle influences, underlying conditions, treatment tolerance, and response to ongoing sleep therapy may be evaluated. |
      | Drug Class / Code | SLEEP-ISR-412 |
    When Category_Add runs

  Scenario: Category_Add | Sleep Breathing Support Products
    Given Product_Module category data
      | Category Name     | Sleep Breathing Support Products |
      | Description       | Supportive products associated with sleep-related breathing concerns such as sleep apnea and impaired nighttime respiratory function. Products within this category may form part of care pathways involving sleep-quality assessment, breathing-pattern evaluation, daytime symptoms, body-weight review, cardiovascular risk factors, sleep-study findings, treatment adherence, and ongoing monitoring of sleep-related respiratory health. |
      | Drug Class / Code | SLEEP-SBS-413 |
    When Category_Add runs

  Scenario: Category_Add | Anxiety Management Care Products
    Given Product_Module category data
      | Category Name     | Anxiety Management Care Products |
      | Description       | Clinically managed and supportive products intended for patients experiencing persistent anxiety, excessive worry, restlessness, tension, or related functional impairment. This category may support treatment pathways involving symptom assessment, emotional functioning, medical and medication history, sleep patterns, daily-life impact, previous therapy response, treatment tolerance, and continued monitoring of psychological wellbeing. |
      | Drug Class / Code | PSY-AMC-414 |
    When Category_Add runs

  Scenario: Category_Add | Depression Care Management Products
    Given Product_Module category data
      | Category Name     | Depression Care Management Products |
      | Description       | Products associated with clinically supervised management of depression and persistent depressive symptoms affecting mood, motivation, sleep, energy, and everyday functioning. This category may include products used within care pathways involving symptom-severity assessment, previous treatment history, medication review, functional impact, emotional wellbeing, treatment-response monitoring, and periodic clinical reassessment. |
      | Drug Class / Code | PSY-DCM-415 |
    When Category_Add runs

  Scenario: Category_Add | ADHD Attention Management Products
    Given Product_Module category data
      | Category Name     | ADHD Attention Management Products |
      | Description       | Clinical and supportive products associated with management of ADHD-related attention, concentration, impulsivity, and executive-function difficulties. Products classified under this category may be used within structured treatment pathways involving symptom history, daily functional impairment, behavioral assessment, medication response, cardiovascular considerations, treatment adherence, and continued monitoring of attention-related outcomes. |
      | Drug Class / Code | PSY-AAM-416 |
    When Category_Add runs

  Scenario: Category_Add | Low Mood Wellness Support Products
    Given Product_Module category data
      | Category Name     | Low Mood Wellness Support Products |
      | Description       | Supportive products intended for patients experiencing persistent low mood, reduced motivation, diminished emotional energy, or mild impairment in everyday wellbeing. This category supports wellness-oriented care pathways where symptom duration, sleep quality, stress, daily functioning, nutritional factors, medication history, emotional health, and changes in mood over time may be reviewed. |
      | Drug Class / Code | PSY-LMW-417 |
    When Category_Add runs

  Scenario: Category_Add | Focus and Concentration Support Products
    Given Product_Module category data
      | Category Name     | Focus and Concentration Support Products |
      | Description       | Products intended to support patients experiencing reduced concentration, mental fatigue, difficulty sustaining attention, or impaired cognitive productivity. Products in this category may be incorporated into care pathways that evaluate sleep, stress, mood, medication use, nutritional status, workload, cognitive functioning, symptom persistence, and measurable response to supportive interventions. |
      | Drug Class / Code | PSY-FCS-418 |
    When Category_Add runs

  Scenario: Category_Add | Clinical Acne Management Products
    Given Product_Module category data
      | Category Name     | Clinical Acne Management Products |
      | Description       | Dermatological products intended for patients experiencing acne involving inflammatory lesions, comedones, excess sebum, or recurrent breakouts requiring structured skin-care management. Products within this category may support treatment programs involving skin-type evaluation, acne severity, previous therapies, topical or systemic treatment suitability, treatment tolerance, scar risk, and monitoring of dermatological response. |
      | Drug Class / Code | DERM-CAM-419 |
    When Category_Add runs

  Scenario: Category_Add | Eczema Barrier Care Products
    Given Product_Module category data
      | Category Name     | Eczema Barrier Care Products |
      | Description       | Skin-barrier and dermatological care products intended for patients experiencing eczema, dryness, irritation, itching, or recurrent inflammatory skin changes. This category may include products supporting restoration of skin-barrier function while considering trigger exposure, disease severity, affected body areas, previous treatments, skin sensitivity, treatment adherence, and ongoing response to dermatological care. |
      | Drug Class / Code | DERM-EBC-420 |
    When Category_Add runs

  Scenario: Category_Add | Rosacea Facial Care Products
    Given Product_Module category data
      | Category Name     | Rosacea Facial Care Products |
      | Description       | Facial dermatology products intended for patients experiencing rosacea-related redness, flushing, visible blood vessels, inflammatory lesions, or skin sensitivity. Products classified under this category may support structured care involving trigger identification, symptom severity assessment, previous treatment history, skin-barrier evaluation, treatment tolerance, flare monitoring, and long-term management of facial symptoms. |
      | Drug Class / Code | DERM-RFC-421 |
    When Category_Add runs

  Scenario: Category_Add | Migraine Neurological Care Products
    Given Product_Module category data
      | Category Name     | Migraine Neurological Care Products |
      | Description       | Neurological-care products intended for patients experiencing recurrent migraine episodes involving headache, sensory sensitivity, nausea, aura, or associated functional impairment. This category may support treatment pathways that review attack frequency, symptom severity, potential triggers, medication use, previous therapeutic response, neurological history, treatment tolerance, and ongoing migraine-control outcomes. |
      | Drug Class / Code | NEU-MNC-422 |
    When Category_Add runs

  Scenario: Category_Add | GERD Digestive Care Products
    Given Product_Module category data
      | Category Name     | GERD Digestive Care Products |
      | Description       | Digestive-care products intended for patients experiencing gastroesophageal reflux disease, recurring heartburn, acid regurgitation, or related upper gastrointestinal symptoms. Products in this category may support care pathways involving symptom-frequency assessment, dietary patterns, medication history, lifestyle triggers, treatment response, recurrence monitoring, and evaluation of symptoms requiring further gastrointestinal investigation. |
      | Drug Class / Code | GI-GDC-423 |
    When Category_Add runs

  Scenario: Category_Add | Urinary Tract Infection Care Products
    Given Product_Module category data
      | Category Name     | Urinary Tract Infection Care Products |
      | Description       | Clinical products associated with assessment and management of urinary tract infections presenting with urinary discomfort, urgency, frequency, or related symptoms. This category may support treatment workflows involving symptom review, infection-history assessment, laboratory or urine testing when appropriate, medication suitability, treatment response, recurrence monitoring, and identification of symptoms requiring additional medical evaluation. |
      | Drug Class / Code | URO-UTI-424 |
    When Category_Add runs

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

  Scenario: Variant_Adder | AsterGrip Acupressure Wristband
    Given Product_Module product data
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
    When Variant_Adder runs

  Scenario: Product_Delete | AsterGrip Acupressure Wristband
    Given Product_Module product data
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
    When Product_Delete runs

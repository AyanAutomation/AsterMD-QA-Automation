package AsterMD.Project.AsterMD;

import java.math.BigDecimal;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.stream.IntStream;

import com.aventstack.extentreports.ExtentTest;

import Listerners.Report_Listen;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Locaters.Product_Module_Locaters;
import Repeatative_codes.Repeat;

public class Product_Module extends Side_Menu_Navigator{

	
	
public WebElement Product_Module_Accessor() throws Exception {

	int step = 1;

	try {

		Report_Listen.log_print_in_report().info("──────────────────── 📦 PRODUCT MODULE ACCESS ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Action:</b> Initialize Product Module locators and access the Catalog module.");

		System.out.println("📦 PRODUCT MODULE ACCESS");
		System.out.println();
		System.out.println("🔹 Initializing Product Module locators and accessing the Catalog module.");
		System.out.println();

		Product_Module_Locaters p = new Product_Module_Locaters(d);

		Report_Listen.log_print_in_report().info("<b>Step " + step + ":</b> Product Module locator class initialized.");
		System.out.println("🔹 Step " + step + ": Product Module locator class initialized.");
		System.out.println();

		step++;

		Report_Listen.log_print_in_report().info("──────────────────── 🧭 CATALOG NAVIGATION ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Action:</b> Navigate to the Catalog option through the side menu.");

		System.out.println("🧭 CATALOG NAVIGATION");
		System.out.println();
		System.out.println("🔹 Step " + step + ": Navigating to the Catalog option through the side menu.");
		System.out.println();
        
		Side_Menu_Navigation("Catalog");

		Report_Listen.log_print_in_report().pass("✅ Catalog side-menu navigation completed successfully.");
		System.out.println("✅ Catalog side-menu navigation completed successfully.");
		System.out.println();

		step++;

		Report_Listen.log_print_in_report().info("──────────────────── 🧭 PRODUCT NAVIGATION BAR ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Action:</b> Verify and retrieve the Product Module top navigation bar.");

		System.out.println("🧭 PRODUCT NAVIGATION BAR");
		System.out.println();
		System.out.println("🔹 Step " + step + ": Verifying the Product Module top navigation bar.");
		System.out.println();

		p.Top_Navigation_bar();

		Report_Listen.log_print_in_report().pass("✅ Product Module top navigation bar verified successfully.");
		System.out.println("✅ Product Module top navigation bar verified successfully.");
		System.out.println();

		step++;

		Report_Listen.log_print_in_report().info("──────────────────── ➕ PRODUCT ADD ACCESS ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Action:</b> Retrieve the Product Add button.");

		System.out.println("➕ PRODUCT ADD ACCESS");
		System.out.println();
		System.out.println("🔹 Step " + step + ": Retrieving the Product Add button.");
		System.out.println();

		WebElement Product_Add = p.Product_Add_Button();

		Report_Listen.log_print_in_report().pass("✅ Product Add button retrieved successfully.");
		System.out.println("✅ Product Add button retrieved successfully.");
		System.out.println();

		return Product_Add;

	} catch(Exception e) {

		if(Report_Listen.log_print_in_report() != null) Report_Listen.log_print_in_report().fail("❌ Product Module access failed. Failure reason: " + e.getMessage());

		System.out.println("❌ Product Module access failed.");
		System.out.println();

		String Failure_Reason = e.getMessage();
		System.out.println("❌ Failure reason: " + Failure_Reason);
		System.out.println();

		throw e;
	}
}



@DataProvider
public Object[][] Category_Create_Data(){

	TreeMap<String, String> data1 = new TreeMap<String, String>();
	data1.put("Category Name", "Erectile Function Therapeutic Care Products");
	data1.put("Drug Class / Code", "URO-EFT-401");
	data1.put("Description", "Therapeutic products intended for adult patients experiencing erectile dysfunction where impaired erectile response, vascular function, medication suitability, and related health factors require structured clinical assessment. This category supports products used within erectile-function treatment pathways involving medical-history review, cardiovascular risk evaluation, medication interaction screening, symptom assessment, treatment-response monitoring, and continued review of patient suitability.");

	TreeMap<String, String> data2 = new TreeMap<String, String>();
	data2.put("Category Name", "Male Ejaculatory Control Care Products");
	data2.put("Drug Class / Code", "URO-MEC-402");
	data2.put("Description", "Clinical and supportive products associated with premature ejaculation management and improvement of ejaculatory control in eligible adult patients. Products within this category may be incorporated into treatment pathways that evaluate symptom duration, sexual-health history, psychological contributors, medication use, treatment tolerance, behavioral factors, and ongoing response to therapy.");

	TreeMap<String, String> data3 = new TreeMap<String, String>();
	data3.put("Category Name", "Male Libido Wellness Support Products");
	data3.put("Drug Class / Code", "URO-MLW-403");
	data3.put("Description", "Supportive products intended for adult patients experiencing reduced sexual desire or persistent low libido. This category supports catalog products used within male wellness pathways where hormonal status, stress, medication history, sleep, emotional wellbeing, relationship factors, lifestyle influences, and other potential contributors to decreased libido may be considered during assessment and continued care.");

	TreeMap<String, String> data4 = new TreeMap<String, String>();
	data4.put("Category Name", "Testosterone Restoration Clinical Products");
	data4.put("Drug Class / Code", "ENDO-TRC-404");
	data4.put("Description", "Hormone-related products intended for clinically evaluated low testosterone and associated symptoms in eligible adult male patients. Products in this category may require baseline testosterone measurements, endocrine assessment, symptom evaluation, laboratory monitoring, dosage review, hematological and metabolic safety checks, and periodic reassessment of treatment effectiveness and hormonal balance.");

	TreeMap<String, String> data5 = new TreeMap<String, String>();
	data5.put("Category Name", "Male Fertility Clinical Support Products");
	data5.put("Drug Class / Code", "REPRO-MFC-405");
	data5.put("Description", "Clinical and supportive products associated with male infertility evaluation and fertility-management pathways. This category may include products used alongside assessment of reproductive history, semen parameters, hormonal status, lifestyle factors, medication exposure, nutritional status, underlying medical conditions, and specialist-directed monitoring of fertility-related treatment response.");

	TreeMap<String, String> data6 = new TreeMap<String, String>();
	data6.put("Category Name", "Male Pattern Hair Restoration Products");
	data6.put("Drug Class / Code", "DERM-MPH-406");
	data6.put("Description", "Hair-restoration products intended for patients experiencing male pattern hair loss characterized by progressive androgen-related thinning and reduced follicular density. Products classified under this category may support treatment programs involving scalp assessment, progression-pattern review, family history, hormonal influence, treatment adherence, hair-density monitoring, and long-term maintenance of therapeutic results.");

	TreeMap<String, String> data7 = new TreeMap<String, String>();
	data7.put("Category Name", "Alopecia Scalp Renewal Products");
	data7.put("Drug Class / Code", "DERM-ASR-407");
	data7.put("Description", "Scalp and follicular-care products intended for patients experiencing alopecia or clinically significant hair loss requiring structured evaluation and supportive management. This category supports products that may be used alongside assessment of scalp health, nutritional status, immune or hormonal factors, hair-loss pattern, treatment history, follicular condition, and measurable changes in hair growth or retention.");

	TreeMap<String, String> data8 = new TreeMap<String, String>();
	data8.put("Category Name", "Clinical Obesity Management Products");
	data8.put("Drug Class / Code", "META-COM-408");
	data8.put("Description", "Medical and supportive products intended for eligible patients with obesity requiring structured weight-management intervention. This category may support treatment programs involving nutritional planning, physical activity, behavioral modification, metabolic laboratory assessment, cardiovascular risk evaluation, monitoring of treatment tolerance, body-weight tracking, and periodic review of long-term weight-management outcomes.");

	TreeMap<String, String> data9 = new TreeMap<String, String>();
	data9.put("Category Name", "Healthy Weight Optimization Products");
	data9.put("Drug Class / Code", "META-HWO-409");
	data9.put("Description", "Products intended to support patients classified as overweight who may benefit from structured body-weight optimization and metabolic-health improvement. Items in this category may be incorporated into care pathways involving dietary guidance, physical activity, behavioral changes, weight monitoring, assessment of metabolic risk factors, lifestyle review, and evaluation of progress toward sustainable healthy-weight targets.");

	TreeMap<String, String> data10 = new TreeMap<String, String>();
	data10.put("Category Name", "Prediabetes Metabolic Support Products");
	data10.put("Drug Class / Code", "META-PMS-410");
	data10.put("Description", "Metabolic-support products intended for patients with prediabetes or elevated glucose-related risk who require structured lifestyle and metabolic-health management. This category may support care programs involving blood-glucose monitoring, nutritional modification, physical activity, weight management, laboratory review, cardiovascular risk assessment, and periodic evaluation of progression toward or prevention of Type 2 diabetes.");

	TreeMap<String, String> data11 = new TreeMap<String, String>();
	data11.put("Category Name", "Type 2 Diabetes Management Products");
	data11.put("Drug Class / Code", "META-TDM-411");
	data11.put("Description", "Clinical products intended for management of Type 2 diabetes and associated disturbances in glucose metabolism. Products within this category may be used as part of medically supervised care involving blood-glucose monitoring, HbA1c assessment, dietary management, medication review, metabolic laboratory testing, cardiovascular and renal risk evaluation, treatment adherence monitoring, and ongoing assessment of glycemic control.");

	TreeMap<String, String> data12 = new TreeMap<String, String>();
	data12.put("Category Name", "Insomnia Sleep Regulation Products");
	data12.put("Drug Class / Code", "SLEEP-ISR-412");
	data12.put("Description", "Sleep-management products intended for patients experiencing persistent difficulty initiating sleep, maintaining sleep, or obtaining restorative nighttime rest. This category supports products used within insomnia pathways where sleep patterns, medication history, behavioral factors, daytime impairment, lifestyle influences, underlying conditions, treatment tolerance, and response to ongoing sleep therapy may be evaluated.");

	TreeMap<String, String> data13 = new TreeMap<String, String>();
	data13.put("Category Name", "Sleep Breathing Support Products");
	data13.put("Drug Class / Code", "SLEEP-SBS-413");
	data13.put("Description", "Supportive products associated with sleep-related breathing concerns such as sleep apnea and impaired nighttime respiratory function. Products within this category may form part of care pathways involving sleep-quality assessment, breathing-pattern evaluation, daytime symptoms, body-weight review, cardiovascular risk factors, sleep-study findings, treatment adherence, and ongoing monitoring of sleep-related respiratory health.");

	TreeMap<String, String> data14 = new TreeMap<String, String>();
	data14.put("Category Name", "Anxiety Management Care Products");
	data14.put("Drug Class / Code", "PSY-AMC-414");
	data14.put("Description", "Clinically managed and supportive products intended for patients experiencing persistent anxiety, excessive worry, restlessness, tension, or related functional impairment. This category may support treatment pathways involving symptom assessment, emotional functioning, medical and medication history, sleep patterns, daily-life impact, previous therapy response, treatment tolerance, and continued monitoring of psychological wellbeing.");

	TreeMap<String, String> data15 = new TreeMap<String, String>();
	data15.put("Category Name", "Depression Care Management Products");
	data15.put("Drug Class / Code", "PSY-DCM-415");
	data15.put("Description", "Products associated with clinically supervised management of depression and persistent depressive symptoms affecting mood, motivation, sleep, energy, and everyday functioning. This category may include products used within care pathways involving symptom-severity assessment, previous treatment history, medication review, functional impact, emotional wellbeing, treatment-response monitoring, and periodic clinical reassessment.");

	TreeMap<String, String> data16 = new TreeMap<String, String>();
	data16.put("Category Name", "ADHD Attention Management Products");
	data16.put("Drug Class / Code", "PSY-AAM-416");
	data16.put("Description", "Clinical and supportive products associated with management of ADHD-related attention, concentration, impulsivity, and executive-function difficulties. Products classified under this category may be used within structured treatment pathways involving symptom history, daily functional impairment, behavioral assessment, medication response, cardiovascular considerations, treatment adherence, and continued monitoring of attention-related outcomes.");

	TreeMap<String, String> data17 = new TreeMap<String, String>();
	data17.put("Category Name", "Low Mood Wellness Support Products");
	data17.put("Drug Class / Code", "PSY-LMW-417");
	data17.put("Description", "Supportive products intended for patients experiencing persistent low mood, reduced motivation, diminished emotional energy, or mild impairment in everyday wellbeing. This category supports wellness-oriented care pathways where symptom duration, sleep quality, stress, daily functioning, nutritional factors, medication history, emotional health, and changes in mood over time may be reviewed.");

	TreeMap<String, String> data18 = new TreeMap<String, String>();
	data18.put("Category Name", "Focus and Concentration Support Products");
	data18.put("Drug Class / Code", "PSY-FCS-418");
	data18.put("Description", "Products intended to support patients experiencing reduced concentration, mental fatigue, difficulty sustaining attention, or impaired cognitive productivity. Products in this category may be incorporated into care pathways that evaluate sleep, stress, mood, medication use, nutritional status, workload, cognitive functioning, symptom persistence, and measurable response to supportive interventions.");

	TreeMap<String, String> data19 = new TreeMap<String, String>();
	data19.put("Category Name", "Clinical Acne Management Products");
	data19.put("Drug Class / Code", "DERM-CAM-419");
	data19.put("Description", "Dermatological products intended for patients experiencing acne involving inflammatory lesions, comedones, excess sebum, or recurrent breakouts requiring structured skin-care management. Products within this category may support treatment programs involving skin-type evaluation, acne severity, previous therapies, topical or systemic treatment suitability, treatment tolerance, scar risk, and monitoring of dermatological response.");

	TreeMap<String, String> data20 = new TreeMap<String, String>();
	data20.put("Category Name", "Eczema Barrier Care Products");
	data20.put("Drug Class / Code", "DERM-EBC-420");
	data20.put("Description", "Skin-barrier and dermatological care products intended for patients experiencing eczema, dryness, irritation, itching, or recurrent inflammatory skin changes. This category may include products supporting restoration of skin-barrier function while considering trigger exposure, disease severity, affected body areas, previous treatments, skin sensitivity, treatment adherence, and ongoing response to dermatological care.");

	TreeMap<String, String> data21 = new TreeMap<String, String>();
	data21.put("Category Name", "Rosacea Facial Care Products");
	data21.put("Drug Class / Code", "DERM-RFC-421");
	data21.put("Description", "Facial dermatology products intended for patients experiencing rosacea-related redness, flushing, visible blood vessels, inflammatory lesions, or skin sensitivity. Products classified under this category may support structured care involving trigger identification, symptom severity assessment, previous treatment history, skin-barrier evaluation, treatment tolerance, flare monitoring, and long-term management of facial symptoms.");

	TreeMap<String, String> data22 = new TreeMap<String, String>();
	data22.put("Category Name", "Migraine Neurological Care Products");
	data22.put("Drug Class / Code", "NEU-MNC-422");
	data22.put("Description", "Neurological-care products intended for patients experiencing recurrent migraine episodes involving headache, sensory sensitivity, nausea, aura, or associated functional impairment. This category may support treatment pathways that review attack frequency, symptom severity, potential triggers, medication use, previous therapeutic response, neurological history, treatment tolerance, and ongoing migraine-control outcomes.");

	TreeMap<String, String> data23 = new TreeMap<String, String>();
	data23.put("Category Name", "GERD Digestive Care Products");
	data23.put("Drug Class / Code", "GI-GDC-423");
	data23.put("Description", "Digestive-care products intended for patients experiencing gastroesophageal reflux disease, recurring heartburn, acid regurgitation, or related upper gastrointestinal symptoms. Products in this category may support care pathways involving symptom-frequency assessment, dietary patterns, medication history, lifestyle triggers, treatment response, recurrence monitoring, and evaluation of symptoms requiring further gastrointestinal investigation.");

	TreeMap<String, String> data24 = new TreeMap<String, String>();
	data24.put("Category Name", "Urinary Tract Infection Care Products");
	data24.put("Drug Class / Code", "URO-UTI-424");
	data24.put("Description", "Clinical products associated with assessment and management of urinary tract infections presenting with urinary discomfort, urgency, frequency, or related symptoms. This category may support treatment workflows involving symptom review, infection-history assessment, laboratory or urine testing when appropriate, medication suitability, treatment response, recurrence monitoring, and identification of symptoms requiring additional medical evaluation.");

	TreeMap<String, String> data25 = new TreeMap<String, String>();
	data25.put("Category Name", "Sexually Transmitted Infection Care Products");
	data25.put("Drug Class / Code", "ID-STI-425");
	data25.put("Description", "Clinical products associated with assessment, testing, treatment, and follow-up of sexually transmitted infections in eligible patients. This category supports care pathways that may involve exposure-history review, symptom assessment, laboratory testing, treatment selection, partner-related considerations, prevention guidance, treatment-response monitoring, and follow-up testing where clinically appropriate.");

	TreeMap<String, String> data26 = new TreeMap<String, String>();
	data26.put("Category Name", "HIV Metabolic Body Composition Products");
	data26.put("Drug Class / Code", "META-HMB-426");
	data26.put("Description", "Specialized metabolic-support products associated with management of body-composition and fat-distribution changes occurring in patients with HIV-associated lipodystrophy. This category may support clinically supervised care involving metabolic assessment, antiretroviral treatment history, glucose and lipid monitoring, cardiovascular risk review, body-composition evaluation, treatment-response assessment, and continued specialist oversight.");


return new Object[][] {
	{ data6 }, { data7 }, { data8 }, { data9 }, { data10 },
	{ data11 }, { data12 }, { data13 }, { data14 }, { data15 },
	{ data16 }, { data17 }, { data18 }, { data19 }, { data20 },
	{ data21 }, { data22 }, { data23 }, { data24 }
};

}

@DataProvider
public Object[][] Lab_Test_Create_Data(){

	TreeMap<String, String> data1 = new TreeMap<String, String>();
	data1.put("Lab Test Name", "Erectile Dysfunction Hormonal Screening Panel");
	data1.put("Method", "Walk-In");
	data1.put("Price", "129.00");
	data1.put("Address Line 1", "1450 Madison Avenue");
	data1.put("Address Line 2", "Suite 305, Aster Diagnostics Center");
	data1.put("Country", "United States");
	data1.put("State", "New York");
	data1.put("City", "New York");
	data1.put("Postal Code / Zip Code", "10029");

	TreeMap<String, String> data2 = new TreeMap<String, String>();
	data2.put("Lab Test Name", "Erectile Dysfunction Metabolic Risk Panel");
	data2.put("Method", "Home Visit");
	data2.put("Price", "149.00");

	TreeMap<String, String> data3 = new TreeMap<String, String>();
	data3.put("Lab Test Name", "Erectile Dysfunction Cardiovascular Risk Screening");
	data3.put("Method", "Test Kit");
	data3.put("Kit Provided By", "Provider");
	data3.put("Price", "119.00");

	TreeMap<String, String> data4 = new TreeMap<String, String>();
	data4.put("Lab Test Name", "Hair Loss Thyroid and Ferritin Panel");
	data4.put("Method", "Home Visit");
	data4.put("Price", "139.00");

	TreeMap<String, String> data5 = new TreeMap<String, String>();
	data5.put("Lab Test Name", "Hair Loss Vitamin and Mineral Screening");
	data5.put("Method", "Test Kit");
	data5.put("Kit Provided By", "Store Owner (You)");
	data5.put("Price", "109.00");

	TreeMap<String, String> data6 = new TreeMap<String, String>();
	data6.put("Lab Test Name", "Hair Loss Androgen Hormone Profile");
	data6.put("Method", "Walk-In");
	data6.put("Price", "159.00");
	data6.put("Address Line 1", "820 North Michigan Avenue");
	data6.put("Address Line 2", "Floor 6, Hair Health Laboratory");
	data6.put("Country", "United States");
	data6.put("State", "Illinois");
	data6.put("City", "Chicago");
	data6.put("Postal Code / Zip Code", "60611");

	TreeMap<String, String> data7 = new TreeMap<String, String>();
	data7.put("Lab Test Name", "HGH Deficiency IGF-1 Screening");
	data7.put("Method", "Walk-In");
	data7.put("Price", "189.00");
	data7.put("Address Line 1", "2250 West Holcombe Boulevard");
	data7.put("Address Line 2", "Suite 410, Endocrine Diagnostics Wing");
	data7.put("Country", "United States");
	data7.put("State", "Texas");
	data7.put("City", "Houston");
	data7.put("Postal Code / Zip Code", "77030");

	TreeMap<String, String> data8 = new TreeMap<String, String>();
	data8.put("Lab Test Name", "HGH Deficiency Pituitary Hormone Panel");
	data8.put("Method", "Home Visit");
	data8.put("Price", "229.00");

	TreeMap<String, String> data9 = new TreeMap<String, String>();
	data9.put("Lab Test Name", "Growth Hormone Stimulation Assessment");
	data9.put("Method", "Walk-In");
	data9.put("Price", "375.00");
	data9.put("Address Line 1", "3100 Wilshire Boulevard");
	data9.put("Address Line 2", "Suite 720, Hormone Evaluation Center");
	data9.put("Country", "United States");
	data9.put("State", "California");
	data9.put("City", "Los Angeles");
	data9.put("Postal Code / Zip Code", "90010");

	TreeMap<String, String> data10 = new TreeMap<String, String>();
	data10.put("Lab Test Name", "Insomnia Thyroid and Iron Screening");
	data10.put("Method", "Home Visit");
	data10.put("Price", "129.00");

	TreeMap<String, String> data11 = new TreeMap<String, String>();
	data11.put("Lab Test Name", "Insomnia Vitamin D and B12 Panel");
	data11.put("Method", "Test Kit");
	data11.put("Kit Provided By", "Provider");
	data11.put("Price", "99.00");

	TreeMap<String, String> data12 = new TreeMap<String, String>();
	data12.put("Lab Test Name", "Low Mood and Focus Nutrient Deficiency Panel");
	data12.put("Method", "Test Kit");
	data12.put("Kit Provided By", "Store Owner (You)");
	data12.put("Price", "119.00");

	TreeMap<String, String> data13 = new TreeMap<String, String>();
	data13.put("Lab Test Name", "Low Mood and Focus Thyroid CBC Panel");
	data13.put("Method", "Home Visit");
	data13.put("Price", "145.00");

	TreeMap<String, String> data14 = new TreeMap<String, String>();
	data14.put("Lab Test Name", "Low Mood and Focus Metabolic Screening");
	data14.put("Method", "Walk-In");
	data14.put("Price", "135.00");
	data14.put("Address Line 1", "175 Cambridge Street");
	data14.put("Address Line 2", "Suite 402, Behavioral Health Diagnostics");
	data14.put("Country", "United States");
	data14.put("State", "Massachusetts");
	data14.put("City", "Boston");
	data14.put("Postal Code / Zip Code", "02114");

	TreeMap<String, String> data15 = new TreeMap<String, String>();
	data15.put("Lab Test Name", "Total and Free Testosterone Assessment");
	data15.put("Method", "Home Visit");
	data15.put("Price", "169.00");

	TreeMap<String, String> data16 = new TreeMap<String, String>();
	data16.put("Lab Test Name", "LH FSH and Prolactin Hormone Panel");
	data16.put("Method", "Walk-In");
	data16.put("Price", "185.00");
	data16.put("Address Line 1", "4800 North Federal Highway");
	data16.put("Address Line 2", "Suite 215, Andrology Laboratory");
	data16.put("Country", "United States");
	data16.put("State", "Florida");
	data16.put("City", "Fort Lauderdale");
	data16.put("Postal Code / Zip Code", "33308");

	TreeMap<String, String> data17 = new TreeMap<String, String>();
	data17.put("Lab Test Name", "Testosterone Therapy PSA and Hematocrit Panel");
	data17.put("Method", "Test Kit");
	data17.put("Kit Provided By", "Provider");
	data17.put("Price", "155.00");

	TreeMap<String, String> data18 = new TreeMap<String, String>();
	data18.put("Lab Test Name", "Obesity Comprehensive Metabolic Panel");
	data18.put("Method", "Home Visit");
	data18.put("Price", "149.00");

	TreeMap<String, String> data19 = new TreeMap<String, String>();
	data19.put("Lab Test Name", "Obesity HbA1c and Insulin Resistance Panel");
	data19.put("Method", "Test Kit");
	data19.put("Kit Provided By", "Store Owner (You)");
	data19.put("Price", "159.00");

	TreeMap<String, String> data20 = new TreeMap<String, String>();
	data20.put("Lab Test Name", "Obesity Lipid and Liver Function Panel");
	data20.put("Method", "Walk-In");
	data20.put("Price", "175.00");
	data20.put("Address Line 1", "950 East Washington Street");
	data20.put("Address Line 2", "Suite 330, Metabolic Health Laboratory");
	data20.put("Country", "United States");
	data20.put("State", "Arizona");
	data20.put("City", "Phoenix");
	data20.put("Postal Code / Zip Code", "85034");


return new Object[][] {
	{ data4 }, { data5 }, { data6 },
	{ data7 }, { data8 }, { data9 },
	{ data10 }, { data11 }, { data12 },
	{ data13 }, { data14 },
	{ data18 }, { data19 }, { data20 }
};

}

@DataProvider
public static Object[][] Product_Create_Data(){

	String Image_Path = Paths.get(System.getProperty("user.dir"), "Images").toString();

	TreeMap<String, String> data1 = new TreeMap<String, String>();
	data1.put("Product Name", "AsterVigora ED Response Tablets");
	data1.put("Product Image", Paths.get(Image_Path, "AsterVigora ED Response Tablets.png").toString());
	data1.put("Description", "A synthetic erectile-function care product created for QA automation of prescription product workflows, condition mapping, inventory controls, category selection, intake-form association, visibility configuration, SKU validation, and promotional pricing.");
	data1.put("Product Type", "Prescription");
	data1.put("Category", "Erectile Function Therapeutic Care Products");
	data1.put("Visibility", "Public");
	data1.put("Minimum Buy Quantity", "1");
	data1.put("Maximum Buy Quantity", "3");
	data1.put("Stock Count", "142");
	data1.put("Intake Form", "AsterSleep Ramelteon Sleep Intake");
	data1.put("Default SKU / Identifier", "AST-VED-701");
	data1.put("Condition Treated", "Erectile Dysfunction");
	data1.put("Restrict Multiple Active Prescriptions", "No");
	data1.put("Pricing Type", "Variant Based");
	data1.put("Variant Count", "3");
	data1.put("Variant 1 Name", "30 Tablet Supply");
	data1.put("Variant 1 Description", "Thirty-tablet treatment supply configured as the entry-level AsterVigora product variant for short-duration patient treatment and catalog testing.");
	data1.put("Variant 1 Intro Price", "27.40");
	data1.put("Variant 1 Default Price", "46.90");
	data1.put("Variant 1 Sale Price", "38.25");
	data1.put("Variant 1 Sale Start Date", "09/01/2026");
	data1.put("Variant 1 Sales End Date", "12/31/2026");
	data1.put("Variant 1 SKU / Identifier", "AST-VED-701-V1");
	data1.put("Variant 1 Swappable with", "");
	data1.put("Variant 2 Name", "60 Tablet Supply");
	data1.put("Variant 2 Description", "Sixty-tablet treatment supply intended for patients requiring an extended AsterVigora treatment quantity within the same product configuration.");
	data1.put("Variant 2 Intro Price", "49.90");
	data1.put("Variant 2 Default Price", "84.50");
	data1.put("Variant 2 Sale Price", "69.80");
	data1.put("Variant 2 Sale Start Date", "09/01/2026");
	data1.put("Variant 2 Sales End Date", "12/31/2026");
	data1.put("Variant 2 SKU / Identifier", "AST-VED-701-V2");
	data1.put("Variant 2 Swappable with", "");
	data1.put("Variant 3 Name", "90 Tablet Supply");
	data1.put("Variant 3 Description", "Ninety-tablet extended treatment supply configured for longer-duration AsterVigora product-management and recurring patient-care scenarios.");
	data1.put("Variant 3 Intro Price", "69.75");
	data1.put("Variant 3 Default Price", "119.90");
	data1.put("Variant 3 Sale Price", "98.40");
	data1.put("Variant 3 Sale Start Date", "09/01/2026");
	data1.put("Variant 3 Sales End Date", "12/31/2026");
	data1.put("Variant 3 SKU / Identifier", "AST-VED-701-V3");
	data1.put("Variant 3 Swappable with", "");
	data1.put("Lab Test", "No");

	TreeMap<String, String> data2 = new TreeMap<String, String>();
	data2.put("Product Name", "AsterTempo Control Capsules");
	data2.put("Product Image", Paths.get(Image_Path, "AsterTempo Control Capsules.png").toString());
	data2.put("Description", "A synthetic male intimate-care product designed for automated testing of premature-ejaculation product administration, inventory quantities, patient-facing visibility, category mapping, purchase restrictions, pricing states, and unique identifier handling.");
	data2.put("Product Type", "Prescription");
	data2.put("Category", "Male Ejaculatory Control Care Products");
	data2.put("Visibility", "Hidden");
	data2.put("Minimum Buy Quantity", "1");
	data2.put("Maximum Buy Quantity", "4");
	data2.put("Stock Count", "176");
	data2.put("Intake Form", "AsterSleep Ramelteon Sleep Intake");
	data2.put("Default SKU / Identifier", "AST-TCC-702");
	data2.put("Condition Treated", "Premature Ejaculation");
	data2.put("Restrict Multiple Active Prescriptions", "No");
	data2.put("Pricing Type", "Variant Based");
	data2.put("Variant Count", "3");
	data2.put("Variant 1 Name", "30 Capsule Supply");
	data2.put("Variant 1 Description", "Thirty-capsule starter supply of AsterTempo configured for initial treatment and short-duration catalog workflows.");
	data2.put("Variant 1 Intro Price", "24.65");
	data2.put("Variant 1 Default Price", "42.80");
	data2.put("Variant 1 Sale Price", "34.95");
	data2.put("Variant 1 Sale Start Date", "09/03/2026");
	data2.put("Variant 1 Sales End Date", "12/28/2026");
	data2.put("Variant 1 SKU / Identifier", "AST-TCC-702-V1");
	data2.put("Variant 1 Swappable with", "");
	data2.put("Variant 2 Name", "60 Capsule Supply");
	data2.put("Variant 2 Description", "Sixty-capsule extended supply configured for patients continuing AsterTempo treatment beyond the initial treatment quantity.");
	data2.put("Variant 2 Intro Price", "45.90");
	data2.put("Variant 2 Default Price", "78.50");
	data2.put("Variant 2 Sale Price", "64.25");
	data2.put("Variant 2 Sale Start Date", "09/03/2026");
	data2.put("Variant 2 Sales End Date", "12/28/2026");
	data2.put("Variant 2 SKU / Identifier", "AST-TCC-702-V2");
	data2.put("Variant 2 Swappable with", "");
	data2.put("Variant 3 Name", "90 Capsule Supply");
	data2.put("Variant 3 Description", "Ninety-capsule long-duration supply configured for extended product-management and prescription workflow testing.");
	data2.put("Variant 3 Intro Price", "65.40");
	data2.put("Variant 3 Default Price", "111.90");
	data2.put("Variant 3 Sale Price", "91.80");
	data2.put("Variant 3 Sale Start Date", "09/03/2026");
	data2.put("Variant 3 Sales End Date", "12/28/2026");
	data2.put("Variant 3 SKU / Identifier", "AST-TCC-702-V3");
	data2.put("Variant 3 Swappable with", "");
	data2.put("Lab Test", "No");

	TreeMap<String, String> data3 = new TreeMap<String, String>();
	data3.put("Product Name", "AsterAmora Libido Support Tablets");
	data3.put("Product Image", Paths.get(Image_Path, "AsterAmora Libido Support Tablets.png").toString());
	data3.put("Description", "A synthetic libido-support catalog product prepared for QA validation of wellness workflows, condition association, stock availability, quantity boundaries, product visibility, intake-form linkage, SKU uniqueness, and pricing configuration.");
	data3.put("Product Type", "Standard");
	data3.put("Category", "Male Libido Wellness Support Products");
	data3.put("Visibility", "Public");
	data3.put("Minimum Buy Quantity", "1");
	data3.put("Maximum Buy Quantity", "5");
	data3.put("Stock Count", "213");
	data3.put("Intake Form", "AsterSleep Ramelteon Sleep Intake");
	data3.put("Default SKU / Identifier", "AST-ALS-703");
	data3.put("Condition Treated", "Low Libido");
	data3.put("Restrict Multiple Active Prescriptions", "No");
	data3.put("Pricing Type", "Variant Based");
	data3.put("Variant Count", "3");
	data3.put("Variant 1 Name", "30 Tablet Supply");
	data3.put("Variant 1 Description", "Thirty-tablet AsterAmora wellness supply configured for initial patient-use and short-duration product-management scenarios.");
	data3.put("Variant 1 Intro Price", "22.30");
	data3.put("Variant 1 Default Price", "39.75");
	data3.put("Variant 1 Sale Price", "32.10");
	data3.put("Variant 1 Sale Start Date", "09/05/2026");
	data3.put("Variant 1 Sales End Date", "12/26/2026");
	data3.put("Variant 1 SKU / Identifier", "AST-ALS-703-V1");
	data3.put("Variant 1 Swappable with", "");
	data3.put("Variant 2 Name", "60 Tablet Supply");
	data3.put("Variant 2 Description", "Sixty-tablet AsterAmora supply created for extended wellness-support and longer patient-care product workflows.");
	data3.put("Variant 2 Intro Price", "41.90");
	data3.put("Variant 2 Default Price", "72.50");
	data3.put("Variant 2 Sale Price", "58.90");
	data3.put("Variant 2 Sale Start Date", "09/05/2026");
	data3.put("Variant 2 Sales End Date", "12/26/2026");
	data3.put("Variant 2 SKU / Identifier", "AST-ALS-703-V2");
	data3.put("Variant 2 Swappable with", "");
	data3.put("Variant 3 Name", "90 Tablet Supply");
	data3.put("Variant 3 Description", "Ninety-tablet AsterAmora supply intended for extended-duration wellness support and variant-based catalog validation.");
	data3.put("Variant 3 Intro Price", "59.40");
	data3.put("Variant 3 Default Price", "103.90");
	data3.put("Variant 3 Sale Price", "84.50");
	data3.put("Variant 3 Sale Start Date", "09/05/2026");
	data3.put("Variant 3 Sales End Date", "12/26/2026");
	data3.put("Variant 3 SKU / Identifier", "AST-ALS-703-V3");
	data3.put("Variant 3 Swappable with", "");
	data3.put("Lab Test", "No");

	TreeMap<String, String> data4 = new TreeMap<String, String>();
	data4.put("Product Name", "AsterAndrix Testosterone Support Gel");
	data4.put("Product Image", Paths.get(Image_Path, "AsterAndrix Testosterone Support Gel.png").toString());
	data4.put("Description", "A synthetic androgen-support product generated for low-testosterone prescription workflow automation. The dataset provides unique values for endocrine category mapping, stock management, quantity restrictions, visibility, intake-form configuration, identifier validation, and price-state testing.");
	data4.put("Product Type", "Prescription");
	data4.put("Category", "Testosterone Restoration Clinical Products");
	data4.put("Visibility", "Public");
	data4.put("Minimum Buy Quantity", "1");
	data4.put("Maximum Buy Quantity", "2");
	data4.put("Stock Count", "88");
	data4.put("Intake Form", "AsterSleep Ramelteon Sleep Intake");
	data4.put("Default SKU / Identifier", "AST-ATG-704");
	data4.put("Condition Treated", "Low Testosterone");
	data4.put("Restrict Multiple Active Prescriptions", "No");
	data4.put("Pricing Type", "Variant Based");
	data4.put("Variant Count", "3");
	data4.put("Variant 1 Name", "30 g Tube");
	data4.put("Variant 1 Description", "Single 30 gram AsterAndrix gel tube configured as the base treatment variant for low-testosterone product workflows.");
	data4.put("Variant 1 Intro Price", "52.80");
	data4.put("Variant 1 Default Price", "86.45");
	data4.put("Variant 1 Sale Price", "72.90");
	data4.put("Variant 1 Sale Start Date", "09/07/2026");
	data4.put("Variant 1 Sales End Date", "12/24/2026");
	data4.put("Variant 1 SKU / Identifier", "AST-ATG-704-V1");
	data4.put("Variant 1 Swappable with", "");
	data4.put("Variant 2 Name", "60 g Twin Pack");
	data4.put("Variant 2 Description", "Two-tube AsterAndrix gel configuration providing a combined 60 gram supply for extended treatment-management workflows.");
	data4.put("Variant 2 Intro Price", "96.50");
	data4.put("Variant 2 Default Price", "158.90");
	data4.put("Variant 2 Sale Price", "134.75");
	data4.put("Variant 2 Sale Start Date", "09/07/2026");
	data4.put("Variant 2 Sales End Date", "12/24/2026");
	data4.put("Variant 2 SKU / Identifier", "AST-ATG-704-V2");
	data4.put("Variant 2 Swappable with", "");
	data4.put("Variant 3 Name", "90 g Triple Pack");
	data4.put("Variant 3 Description", "Three-tube AsterAndrix gel configuration providing a 90 gram extended supply for longer treatment-duration scenarios.");
	data4.put("Variant 3 Intro Price", "137.40");
	data4.put("Variant 3 Default Price", "224.60");
	data4.put("Variant 3 Sale Price", "189.90");
	data4.put("Variant 3 Sale Start Date", "09/07/2026");
	data4.put("Variant 3 Sales End Date", "12/24/2026");
	data4.put("Variant 3 SKU / Identifier", "AST-ATG-704-V3");
	data4.put("Variant 3 Swappable with", "");
	data4.put("Lab Test", "Yes");

	TreeMap<String, String> data5 = new TreeMap<String, String>();
	data5.put("Product Name", "AsterFertilux Male Fertility Capsules");
	data5.put("Product Image", Paths.get(Image_Path, "AsterFertilux Male Fertility Capsules.png").toString());
	data5.put("Description", "A synthetic male fertility product prepared for automation coverage of fertility-related catalog creation, condition assignment, clinical product categorization, stock values, buying restrictions, intake-form linkage, pricing, and product identifier validation.");
	data5.put("Product Type", "Prescription");
	data5.put("Category", "Male Fertility Clinical Support Products");
	data5.put("Visibility", "Hidden");
	data5.put("Minimum Buy Quantity", "1");
	data5.put("Maximum Buy Quantity", "3");
	data5.put("Stock Count", "104");
	data5.put("Intake Form", "AsterSleep Ramelteon Sleep Intake");
	data5.put("Default SKU / Identifier", "AST-FMF-705");
	data5.put("Condition Treated", "Male Infertility");
	data5.put("Restrict Multiple Active Prescriptions", "No");
	data5.put("Pricing Type", "Variant Based");
	data5.put("Variant Count", "3");
	data5.put("Variant 1 Name", "30 Capsule Supply");
	data5.put("Variant 1 Description", "Thirty-capsule AsterFertilux supply configured for initial fertility-support treatment and patient-care workflows.");
	data5.put("Variant 1 Intro Price", "44.75");
	data5.put("Variant 1 Default Price", "75.60");
	data5.put("Variant 1 Sale Price", "62.85");
	data5.put("Variant 1 Sale Start Date", "09/09/2026");
	data5.put("Variant 1 Sales End Date", "12/22/2026");
	data5.put("Variant 1 SKU / Identifier", "AST-FMF-705-V1");
	data5.put("Variant 1 Swappable with", "");
	data5.put("Variant 2 Name", "60 Capsule Supply");
	data5.put("Variant 2 Description", "Sixty-capsule AsterFertilux configuration designed for extended fertility-support and treatment-management scenarios.");
	data5.put("Variant 2 Intro Price", "83.50");
	data5.put("Variant 2 Default Price", "139.90");
	data5.put("Variant 2 Sale Price", "116.75");
	data5.put("Variant 2 Sale Start Date", "09/09/2026");
	data5.put("Variant 2 Sales End Date", "12/22/2026");
	data5.put("Variant 2 SKU / Identifier", "AST-FMF-705-V2");
	data5.put("Variant 2 Swappable with", "");
	data5.put("Variant 3 Name", "90 Capsule Supply");
	data5.put("Variant 3 Description", "Ninety-capsule AsterFertilux extended supply intended for longer fertility-care programs and variant-based product testing.");
	data5.put("Variant 3 Intro Price", "119.75");
	data5.put("Variant 3 Default Price", "198.40");
	data5.put("Variant 3 Sale Price", "164.90");
	data5.put("Variant 3 Sale Start Date", "09/09/2026");
	data5.put("Variant 3 Sales End Date", "12/22/2026");
	data5.put("Variant 3 SKU / Identifier", "AST-FMF-705-V3");
	data5.put("Variant 3 Swappable with", "");
	data5.put("Lab Test", "Yes");

	TreeMap<String, String> data6 = new TreeMap<String, String>();
	data6.put("Product Name", "AsterCrest Follicle Defense Foam");
	data6.put("Product Image", Paths.get(Image_Path, "AsterCrest Follicle Defense Foam.png").toString());
	data6.put("Description", "A synthetic follicular-care foam created for QA testing of male-pattern hair-loss product workflows. It supports validation of category association, stock management, quantity controls, visibility, product identifiers, intake-form configuration, and promotional pricing.");
	data6.put("Product Type", "Prescription");
	data6.put("Category", "Male Pattern Hair Restoration Products");
	data6.put("Visibility", "Public");
	data6.put("Minimum Buy Quantity", "1");
	data6.put("Maximum Buy Quantity", "5");
	data6.put("Stock Count", "196");
	data6.put("Intake Form", "AsterSleep Ramelteon Sleep Intake");
	data6.put("Default SKU / Identifier", "AST-CFD-706");
	data6.put("Condition Treated", "Male Pattern Hair Loss");
	data6.put("Restrict Multiple Active Prescriptions", "No");
	data6.put("Pricing Type", "Variant Based");
	data6.put("Variant Count", "3");
	data6.put("Variant 1 Name", "60 g Can");
	data6.put("Variant 1 Description", "Single 60 gram AsterCrest foam can configured as the standard follicular-care treatment variant.");
	data6.put("Variant 1 Intro Price", "19.80");
	data6.put("Variant 1 Default Price", "36.95");
	data6.put("Variant 1 Sale Price", "29.70");
	data6.put("Variant 1 Sale Start Date", "09/11/2026");
	data6.put("Variant 1 Sales End Date", "12/20/2026");
	data6.put("Variant 1 SKU / Identifier", "AST-CFD-706-V1");
	data6.put("Variant 1 Swappable with", "");
	data6.put("Variant 2 Name", "120 g Twin Pack");
	data6.put("Variant 2 Description", "Twin-pack AsterCrest configuration containing two 60 gram foam cans for extended hair-care treatment.");
	data6.put("Variant 2 Intro Price", "36.75");
	data6.put("Variant 2 Default Price", "68.90");
	data6.put("Variant 2 Sale Price", "55.40");
	data6.put("Variant 2 Sale Start Date", "09/11/2026");
	data6.put("Variant 2 Sales End Date", "12/20/2026");
	data6.put("Variant 2 SKU / Identifier", "AST-CFD-706-V2");
	data6.put("Variant 2 Swappable with", "");
	data6.put("Variant 3 Name", "180 g Triple Pack");
	data6.put("Variant 3 Description", "Three-can AsterCrest configuration providing a combined 180 gram supply for longer hair-restoration programs.");
	data6.put("Variant 3 Intro Price", "52.90");
	data6.put("Variant 3 Default Price", "98.50");
	data6.put("Variant 3 Sale Price", "79.25");
	data6.put("Variant 3 Sale Start Date", "09/11/2026");
	data6.put("Variant 3 Sales End Date", "12/20/2026");
	data6.put("Variant 3 SKU / Identifier", "AST-CFD-706-V3");
	data6.put("Variant 3 Swappable with", "");
	data6.put("Lab Test", "No");

	TreeMap<String, String> data7 = new TreeMap<String, String>();
	data7.put("Product Name", "AsterAlovera Scalp Renewal Serum");
	data7.put("Product Image", Paths.get(Image_Path, "AsterAlovera Scalp Renewal Serum.png").toString());
	data7.put("Description", "A synthetic scalp-renewal product intended for alopecia-related catalog automation. This dataset provides fresh descriptive content, inventory values, purchase boundaries, visibility, condition mapping, category selection, SKU information, and multiple product prices.");
	data7.put("Product Type", "Standard");
	data7.put("Category", "Alopecia Scalp Renewal Products");
	data7.put("Visibility", "Hidden");
	data7.put("Minimum Buy Quantity", "1");
	data7.put("Maximum Buy Quantity", "6");
	data7.put("Stock Count", "224");
	data7.put("Intake Form", "AsterSleep Ramelteon Sleep Intake");
	data7.put("Default SKU / Identifier", "AST-ASR-707");
	data7.put("Condition Treated", "Alopecia");
	data7.put("Restrict Multiple Active Prescriptions", "No");
	data7.put("Pricing Type", "Variant Based");
	data7.put("Variant Count", "3");
	data7.put("Variant 1 Name", "30 mL Bottle");
	data7.put("Variant 1 Description", "Single 30 mL AsterAlovera serum bottle configured for short-duration scalp-renewal and alopecia-care workflows.");
	data7.put("Variant 1 Intro Price", "18.55");
	data7.put("Variant 1 Default Price", "34.70");
	data7.put("Variant 1 Sale Price", "27.95");
	data7.put("Variant 1 Sale Start Date", "09/13/2026");
	data7.put("Variant 1 Sales End Date", "12/18/2026");
	data7.put("Variant 1 SKU / Identifier", "AST-ASR-707-V1");
	data7.put("Variant 1 Swappable with", "");
	data7.put("Variant 2 Name", "60 mL Bottle");
	data7.put("Variant 2 Description", "Sixty-milliliter AsterAlovera serum configuration designed for extended scalp-treatment and hair-care use.");
	data7.put("Variant 2 Intro Price", "34.20");
	data7.put("Variant 2 Default Price", "64.50");
	data7.put("Variant 2 Sale Price", "51.80");
	data7.put("Variant 2 Sale Start Date", "09/13/2026");
	data7.put("Variant 2 Sales End Date", "12/18/2026");
	data7.put("Variant 2 SKU / Identifier", "AST-ASR-707-V2");
	data7.put("Variant 2 Swappable with", "");
	data7.put("Variant 3 Name", "90 mL Bottle");
	data7.put("Variant 3 Description", "Ninety-milliliter AsterAlovera serum configuration intended for longer scalp-renewal treatment and catalog scenarios.");
	data7.put("Variant 3 Intro Price", "48.90");
	data7.put("Variant 3 Default Price", "91.75");
	data7.put("Variant 3 Sale Price", "73.60");
	data7.put("Variant 3 Sale Start Date", "09/13/2026");
	data7.put("Variant 3 Sales End Date", "12/18/2026");
	data7.put("Variant 3 SKU / Identifier", "AST-ASR-707-V3");
	data7.put("Variant 3 Swappable with", "");
	data7.put("Lab Test", "No");

	TreeMap<String, String> data8 = new TreeMap<String, String>();
	data8.put("Product Name", "AsterMetrix Weight Care Capsules");
	data8.put("Product Image", Paths.get(Image_Path, "AsterMetrix Weight Care Capsules.png").toString());
	data8.put("Description", "A synthetic metabolic weight-management product generated for obesity-related prescription catalog automation. It provides unique inventory quantities, condition mapping, visibility, category values, purchase limits, intake-form configuration, SKU handling, and price data.");
	data8.put("Product Type", "Prescription");
	data8.put("Category", "Clinical Obesity Management Products");
	data8.put("Visibility", "Public");
	data8.put("Minimum Buy Quantity", "1");
	data8.put("Maximum Buy Quantity", "4");
	data8.put("Stock Count", "133");
	data8.put("Intake Form", "AsterSleep Ramelteon Sleep Intake");
	data8.put("Default SKU / Identifier", "AST-MWC-708");
	data8.put("Condition Treated", "Obesity");
	data8.put("Restrict Multiple Active Prescriptions", "No");
	data8.put("Pricing Type", "Variant Based");
	data8.put("Variant Count", "3");
	data8.put("Variant 1 Name", "30 Capsule Supply");
	data8.put("Variant 1 Description", "Thirty-capsule AsterMetrix supply configured as the introductory weight-management treatment variant.");
	data8.put("Variant 1 Intro Price", "36.40");
	data8.put("Variant 1 Default Price", "61.80");
	data8.put("Variant 1 Sale Price", "50.25");
	data8.put("Variant 1 Sale Start Date", "09/15/2026");
	data8.put("Variant 1 Sales End Date", "12/16/2026");
	data8.put("Variant 1 SKU / Identifier", "AST-MWC-708-V1");
	data8.put("Variant 1 Swappable with", "");
	data8.put("Variant 2 Name", "60 Capsule Supply");
	data8.put("Variant 2 Description", "Sixty-capsule AsterMetrix configuration intended for extended weight-management and metabolic-care programs.");
	data8.put("Variant 2 Intro Price", "68.50");
	data8.put("Variant 2 Default Price", "114.90");
	data8.put("Variant 2 Sale Price", "93.80");
	data8.put("Variant 2 Sale Start Date", "09/15/2026");
	data8.put("Variant 2 Sales End Date", "12/16/2026");
	data8.put("Variant 2 SKU / Identifier", "AST-MWC-708-V2");
	data8.put("Variant 2 Swappable with", "");
	data8.put("Variant 3 Name", "90 Capsule Supply");
	data8.put("Variant 3 Description", "Ninety-capsule AsterMetrix extended treatment supply created for longer-duration weight-management workflows.");
	data8.put("Variant 3 Intro Price", "97.25");
	data8.put("Variant 3 Default Price", "164.50");
	data8.put("Variant 3 Sale Price", "133.90");
	data8.put("Variant 3 Sale Start Date", "09/15/2026");
	data8.put("Variant 3 Sales End Date", "12/16/2026");
	data8.put("Variant 3 SKU / Identifier", "AST-MWC-708-V3");
	data8.put("Variant 3 Swappable with", "");
	data8.put("Lab Test", "Yes");

	TreeMap<String, String> data9 = new TreeMap<String, String>();
	data9.put("Product Name", "AsterTrimora Healthy Weight Tablets");
	data9.put("Product Image", Paths.get(Image_Path, "AsterTrimora Healthy Weight Tablets.png").toString());
	data9.put("Description", "A synthetic weight-support product created for automated testing of overweight-related catalog administration. The dataset supports verification of stock controls, condition mapping, product visibility, category association, purchase boundaries, SKU uniqueness, and pricing states.");
	data9.put("Product Type", "Standard");
	data9.put("Category", "Healthy Weight Optimization Products");
	data9.put("Visibility", "Hidden");
	data9.put("Minimum Buy Quantity", "1");
	data9.put("Maximum Buy Quantity", "5");
	data9.put("Stock Count", "187");
	data9.put("Intake Form", "AsterSleep Ramelteon Sleep Intake");
	data9.put("Default SKU / Identifier", "AST-THW-709");
	data9.put("Condition Treated", "Overweight");
	data9.put("Restrict Multiple Active Prescriptions", "No");
	data9.put("Pricing Type", "Variant Based");
	data9.put("Variant Count", "3");
	data9.put("Variant 1 Name", "30 Tablet Supply");
	data9.put("Variant 1 Description", "Thirty-tablet AsterTrimora supply configured as the standard introductory healthy-weight management variant.");
	data9.put("Variant 1 Intro Price", "29.90");
	data9.put("Variant 1 Default Price", "51.65");
	data9.put("Variant 1 Sale Price", "42.20");
	data9.put("Variant 1 Sale Start Date", "09/17/2026");
	data9.put("Variant 1 Sales End Date", "12/14/2026");
	data9.put("Variant 1 SKU / Identifier", "AST-THW-709-V1");
	data9.put("Variant 1 Swappable with", "");
	data9.put("Variant 2 Name", "60 Tablet Supply");
	data9.put("Variant 2 Description", "Sixty-tablet AsterTrimora configuration created for patients continuing a longer healthy-weight support program.");
	data9.put("Variant 2 Intro Price", "56.50");
	data9.put("Variant 2 Default Price", "96.90");
	data9.put("Variant 2 Sale Price", "79.25");
	data9.put("Variant 2 Sale Start Date", "09/17/2026");
	data9.put("Variant 2 Sales End Date", "12/14/2026");
	data9.put("Variant 2 SKU / Identifier", "AST-THW-709-V2");
	data9.put("Variant 2 Swappable with", "");
	data9.put("Variant 3 Name", "90 Tablet Supply");
	data9.put("Variant 3 Description", "Ninety-tablet AsterTrimora extended supply configured for longer-term weight-management and variant testing.");
	data9.put("Variant 3 Intro Price", "80.40");
	data9.put("Variant 3 Default Price", "139.50");
	data9.put("Variant 3 Sale Price", "113.80");
	data9.put("Variant 3 Sale Start Date", "09/17/2026");
	data9.put("Variant 3 Sales End Date", "12/14/2026");
	data9.put("Variant 3 SKU / Identifier", "AST-THW-709-V3");
	data9.put("Variant 3 Swappable with", "");
	data9.put("Lab Test", "No");

	TreeMap<String, String> data10 = new TreeMap<String, String>();
	data10.put("Product Name", "AsterGlycoGuard Prediabetes Support Capsules");
	data10.put("Product Image", Paths.get(Image_Path, "AsterGlycoGuard Prediabetes Support Capsules.png").toString());
	data10.put("Description", "A synthetic glucose-management support product prepared for QA automation of prediabetes catalog pathways. The entry supports validation of metabolic categorization, condition selection, inventory levels, visibility, purchase limits, intake-form association, identifiers, and configurable pricing.");
	data10.put("Product Type", "Standard");
	data10.put("Category", "Prediabetes Metabolic Support Products");
	data10.put("Visibility", "Public");
	data10.put("Minimum Buy Quantity", "1");
	data10.put("Maximum Buy Quantity", "4");
	data10.put("Stock Count", "157");
	data10.put("Intake Form", "AsterSleep Ramelteon Sleep Intake");
	data10.put("Default SKU / Identifier", "AST-GPS-710");
	data10.put("Condition Treated", "Prediabetes");
	data10.put("Restrict Multiple Active Prescriptions", "No");
	data10.put("Pricing Type", "Single Item");
	data10.put("Intro Price", "31.25");
	data10.put("Default Price", "54.90");
	data10.put("Sale Price", "44.75");
	data10.put("Sale Start Date", "09/19/2026");
	data10.put("Sales End Date", "12/12/2026");
	data10.put("Lab Test", "Yes");

	TreeMap<String, String> data11 = new TreeMap<String, String>();
	data11.put("Product Name", "AsterDiaBalance Metabolic Tablets");
	data11.put("Product Image", Paths.get(Image_Path, "AsterDiaBalance Metabolic Tablets.png").toString());
	data11.put("Description", "A synthetic metabolic care product developed for Type 2 diabetes prescription-product testing. This dataset provides fresh condition, inventory, visibility, category, purchase-limit, intake-form, SKU, lab-test, and pricing values for automation coverage.");
	data11.put("Product Type", "Prescription");
	data11.put("Category", "Type 2 Diabetes Management Products");
	data11.put("Visibility", "Public");
	data11.put("Minimum Buy Quantity", "1");
	data11.put("Maximum Buy Quantity", "3");
	data11.put("Stock Count", "119");
	data11.put("Intake Form", "AsterSleep Ramelteon Sleep Intake");
	data11.put("Default SKU / Identifier", "AST-DMT-711");
	data11.put("Condition Treated", "Type 2 Diabetes");
	data11.put("Restrict Multiple Active Prescriptions", "No");
	data11.put("Pricing Type", "Variant Based");
	data11.put("Variant Count", "3");
	data11.put("Variant 1 Name", "30 Tablet Supply");
	data11.put("Variant 1 Description", "Thirty-tablet AsterDiaBalance treatment supply configured as the initial metabolic-care product variant.");
	data11.put("Variant 1 Intro Price", "42.60");
	data11.put("Variant 1 Default Price", "72.85");
	data11.put("Variant 1 Sale Price", "60.40");
	data11.put("Variant 1 Sale Start Date", "09/21/2026");
	data11.put("Variant 1 Sales End Date", "12/10/2026");
	data11.put("Variant 1 SKU / Identifier", "AST-DMT-711-V1");
	data11.put("Variant 1 Swappable with", "");
	data11.put("Variant 2 Name", "60 Tablet Supply");
	data11.put("Variant 2 Description", "Sixty-tablet AsterDiaBalance treatment supply intended for extended metabolic and glucose-management workflows.");
	data11.put("Variant 2 Intro Price", "79.90");
	data11.put("Variant 2 Default Price", "136.40");
	data11.put("Variant 2 Sale Price", "112.90");
	data11.put("Variant 2 Sale Start Date", "09/21/2026");
	data11.put("Variant 2 Sales End Date", "12/10/2026");
	data11.put("Variant 2 SKU / Identifier", "AST-DMT-711-V2");
	data11.put("Variant 2 Swappable with", "");
	data11.put("Variant 3 Name", "90 Tablet Supply");
	data11.put("Variant 3 Description", "Ninety-tablet AsterDiaBalance extended treatment supply configured for longer metabolic-care programs.");
	data11.put("Variant 3 Intro Price", "114.50");
	data11.put("Variant 3 Default Price", "195.75");
	data11.put("Variant 3 Sale Price", "161.90");
	data11.put("Variant 3 Sale Start Date", "09/21/2026");
	data11.put("Variant 3 Sales End Date", "12/10/2026");
	data11.put("Variant 3 SKU / Identifier", "AST-DMT-711-V3");
	data11.put("Variant 3 Swappable with", "");
	data11.put("Lab Test", "Yes");

	TreeMap<String, String> data12 = new TreeMap<String, String>();
	data12.put("Product Name", "AsterSomnera Sleep Support Tablets");
	data12.put("Product Image", Paths.get(Image_Path, "AsterSomnera Sleep Support Tablets.png").toString());
	data12.put("Description", "A synthetic nighttime care product intended for insomnia-related catalog automation. It provides new values for condition mapping, sleep category selection, inventory controls, product visibility, buying restrictions, intake-form assignment, SKU uniqueness, and promotional pricing.");
	data12.put("Product Type", "Prescription");
	data12.put("Category", "Insomnia Sleep Regulation Products");
	data12.put("Visibility", "Hidden");
	data12.put("Minimum Buy Quantity", "1");
	data12.put("Maximum Buy Quantity", "4");
	data12.put("Stock Count", "148");
	data12.put("Intake Form", "AsterSleep Ramelteon Sleep Intake");
	data12.put("Default SKU / Identifier", "AST-SSS-712");
	data12.put("Condition Treated", "Insomnia");
	data12.put("Restrict Multiple Active Prescriptions", "No");
	data12.put("Pricing Type", "Variant Based");
	data12.put("Variant Count", "3");
	data12.put("Variant 1 Name", "30 Tablet Supply");
	data12.put("Variant 1 Description", "Thirty-tablet AsterSomnera sleep-treatment supply configured for short-duration insomnia-care and initial treatment workflows.");
	data12.put("Variant 1 Intro Price", "21.40");
	data12.put("Variant 1 Default Price", "39.95");
	data12.put("Variant 1 Sale Price", "32.60");
	data12.put("Variant 1 Sale Start Date", "09/23/2026");
	data12.put("Variant 1 Sales End Date", "12/08/2026");
	data12.put("Variant 1 SKU / Identifier", "AST-SSS-712-V1");
	data12.put("Variant 1 Swappable with", "");
	data12.put("Variant 2 Name", "60 Tablet Supply");
	data12.put("Variant 2 Description", "Sixty-tablet AsterSomnera treatment supply intended for extended insomnia-management and continued sleep-care scenarios.");
	data12.put("Variant 2 Intro Price", "39.60");
	data12.put("Variant 2 Default Price", "73.90");
	data12.put("Variant 2 Sale Price", "60.25");
	data12.put("Variant 2 Sale Start Date", "09/23/2026");
	data12.put("Variant 2 Sales End Date", "12/08/2026");
	data12.put("Variant 2 SKU / Identifier", "AST-SSS-712-V2");
	data12.put("Variant 2 Swappable with", "");
	data12.put("Variant 3 Name", "90 Tablet Supply");
	data12.put("Variant 3 Description", "Ninety-tablet AsterSomnera extended treatment supply configured for longer-duration insomnia and sleep-management workflows.");
	data12.put("Variant 3 Intro Price", "56.75");
	data12.put("Variant 3 Default Price", "105.40");
	data12.put("Variant 3 Sale Price", "85.90");
	data12.put("Variant 3 Sale Start Date", "09/23/2026");
	data12.put("Variant 3 Sales End Date", "12/08/2026");
	data12.put("Variant 3 SKU / Identifier", "AST-SSS-712-V3");
	data12.put("Variant 3 Swappable with", "");
	data12.put("Lab Test", "No");


TreeMap<String, String> data13 = new TreeMap<String, String>();
data13.put("Product Name", "AsterMigraNova Migraine Wellness Tablets");
data13.put("Product Image", Paths.get(Image_Path, "AsterMigraNova Migraine Wellness Tablets.png").toString());
data13.put("Description", "A synthetic migraine wellness product created for AsterMD catalog automation. It supports testing of migraine condition mapping, prescription product configuration, category selection, intake-form assignment, inventory management, purchase quantity restrictions, product visibility, variant-based pricing, SKU uniqueness, and promotional sale scheduling.");
data13.put("Product Type", "Prescription");
data13.put("Category", "Migraine Neurological Care Products");
data13.put("Visibility", "Public");
data13.put("Minimum Buy Quantity", "1");
data13.put("Maximum Buy Quantity", "4");
data13.put("Stock Count", "180");
data13.put("Intake Form", "AsterMigraNova Migraine Intake");
data13.put("Default SKU / Identifier", "AST-AMN-813");
data13.put("Condition Treated", "Migraine");
data13.put("Restrict Multiple Active Prescriptions", "No");
data13.put("Pricing Type", "Variant Based");
data13.put("Variant Count", "4");

data13.put("Variant 1 Name", "AsterMigraNova - 15 Tablets");
data13.put("Variant 1 Description", "Starter pack containing 15 AsterMigraNova Migraine Wellness Tablets, configured for migraine-related product ordering and initial treatment workflow testing.");
data13.put("Variant 1 Intro Price", "13");
data13.put("Variant 1 Default Price", "18");
data13.put("Variant 1 Sale Price", "11");
data13.put("Variant 1 Sale Start Date", "11/12/2026");
data13.put("Variant 1 Sales End Date", "11/30/2026");
data13.put("Variant 1 SKU / Identifier", "AST-AMN-813-V1");
data13.put("Variant 1 Swappable with", "");

data13.put("Variant 2 Name", "AsterMigraNova - 30 Tablets");
data13.put("Variant 2 Description", "Standard pack containing 30 AsterMigraNova Migraine Wellness Tablets, configured for migraine wellness product management and recurring order scenarios.");
data13.put("Variant 2 Intro Price", "22.99");
data13.put("Variant 2 Default Price", "29.99");
data13.put("Variant 2 Sale Price", "19.99");
data13.put("Variant 2 Sale Start Date", "11/12/2026");
data13.put("Variant 2 Sales End Date", "11/30/2026");
data13.put("Variant 2 SKU / Identifier", "AST-AMN-813-V2");
data13.put("Variant 2 Swappable with", "");

data13.put("Variant 3 Name", "AsterMigraNova - 60 Tablets");
data13.put("Variant 3 Description", "Value pack containing 60 AsterMigraNova Migraine Wellness Tablets, intended for extended product supply and variant-based prescription catalog testing.");
data13.put("Variant 3 Intro Price", "39.99");
data13.put("Variant 3 Default Price", "49.99");
data13.put("Variant 3 Sale Price", "35.99");
data13.put("Variant 3 Sale Start Date", "11/12/2026");
data13.put("Variant 3 Sales End Date", "11/30/2026");
data13.put("Variant 3 SKU / Identifier", "AST-AMN-813-V3");
data13.put("Variant 3 Swappable with", "");

data13.put("Variant 4 Name", "AsterMigraNova - 90 Tablets");
data13.put("Variant 4 Description", "Extended supply pack containing 90 AsterMigraNova Migraine Wellness Tablets, configured for bulk quantity ordering, promotional pricing validation, and long-term catalog workflow testing.");
data13.put("Variant 4 Intro Price", "54.99");
data13.put("Variant 4 Default Price", "69.99");
data13.put("Variant 4 Sale Price", "49.99");
data13.put("Variant 4 Sale Start Date", "11/12/2026");
data13.put("Variant 4 Sales End Date", "11/30/2026");
data13.put("Variant 4 SKU / Identifier", "AST-AMN-813-V4");
data13.put("Variant 4 Swappable with", "");

data13.put("Lab Test", "No");


	TreeMap<String, String> data14 = new TreeMap<String, String>();
	data14.put("Product Name", "AsterCalmora Anxiety Support Capsules");
	data14.put("Product Image", Paths.get(Image_Path, "AsterCalmora Anxiety Support Capsules.png").toString());
	data14.put("Description", "A synthetic emotional wellness product generated for automated anxiety-related catalog testing. This entry supports verification of condition selection, mental-health category mapping, stock levels, visibility, purchasing limits, intake-form configuration, identifiers, and pricing.");
	data14.put("Product Type", "Prescription");
	data14.put("Category", "Anxiety Management Care Products");
	data14.put("Visibility", "Hidden");
	data14.put("Minimum Buy Quantity", "1");
	data14.put("Maximum Buy Quantity", "4");
	data14.put("Stock Count", "172");
	data14.put("Intake Form", "AsterSleep Ramelteon Sleep Intake");
	data14.put("Default SKU / Identifier", "AST-CAS-714");
	data14.put("Condition Treated", "Anxiety");
	data14.put("Restrict Multiple Active Prescriptions", "No");
	data14.put("Pricing Type", "Single Item");
	data14.put("Intro Price", "25.85");
	data14.put("Default Price", "45.30");
	data14.put("Sale Price", "37.15");
	data14.put("Sale Start Date", "09/27/2026");
	data14.put("Sales End Date", "12/04/2026");
	data14.put("Lab Test", "No");

	TreeMap<String, String> data15 = new TreeMap<String, String>();
	data15.put("Product Name", "AsterMoodRise Depression Support Tablets");
	data15.put("Product Image", Paths.get(Image_Path, "AsterMoodRise Depression Support Tablets.png").toString());
	data15.put("Description", "A synthetic mood-care product prepared for prescription catalog automation involving depression-related workflows. The dataset supports validation of inventory, condition mapping, category association, visibility, purchase limits, intake-form linkage, identifiers, and product pricing.");
	data15.put("Product Type", "Prescription");
	data15.put("Category", "Depression Care Management Products");
	data15.put("Visibility", "Public");
	data15.put("Minimum Buy Quantity", "1");
	data15.put("Maximum Buy Quantity", "3");
	data15.put("Stock Count", "126");
	data15.put("Intake Form", "AsterSleep Ramelteon Sleep Intake");
	data15.put("Default SKU / Identifier", "AST-MDS-715");
	data15.put("Condition Treated", "Depression");
	data15.put("Restrict Multiple Active Prescriptions", "No");
	data15.put("Pricing Type", "Single Item");
	data15.put("Intro Price", "28.40");
	data15.put("Default Price", "49.85");
	data15.put("Sale Price", "40.75");
	data15.put("Sale Start Date", "09/29/2026");
	data15.put("Sales End Date", "12/02/2026");
	data15.put("Lab Test", "No");

	TreeMap<String, String> data16 = new TreeMap<String, String>();
	data16.put("Product Name", "AsterAttentra Focus Capsules");
	data16.put("Product Image", Paths.get(Image_Path, "AsterAttentra Focus Capsules.png").toString());
	data16.put("Description", "A synthetic attention-support product created for ADHD-related catalog automation. This dataset supplies unique condition, category, inventory, visibility, quantity-limit, intake-form, identifier, and pricing values for end-to-end product administration testing.");
	data16.put("Product Type", "Prescription");
	data16.put("Category", "ADHD Attention Management Products");
	data16.put("Visibility", "Public");
	data16.put("Minimum Buy Quantity", "1");
	data16.put("Maximum Buy Quantity", "3");
	data16.put("Stock Count", "109");
	data16.put("Intake Form", "AsterSleep Ramelteon Sleep Intake");
	data16.put("Default SKU / Identifier", "AST-AFC-716");
	data16.put("Condition Treated", "ADHD");
	data16.put("Restrict Multiple Active Prescriptions", "No");
	data16.put("Pricing Type", "Single Item");
	data16.put("Intro Price", "32.70");
	data16.put("Default Price", "56.90");
	data16.put("Sale Price", "46.25");
	data16.put("Sale Start Date", "10/01/2026");
	data16.put("Sales End Date", "12/30/2026");
	data16.put("Lab Test", "No");

	TreeMap<String, String> data17 = new TreeMap<String, String>();
	data17.put("Product Name", "AsterEaseMood Daily Support Tablets");
	data17.put("Product Image", Paths.get(Image_Path, "AsterEaseMood Daily Support Tablets.png").toString());
	data17.put("Description", "A synthetic daily emotional-wellness product intended for low-mood catalog testing. The entry provides distinct stock values, purchasing boundaries, visibility, category, condition, intake-form association, SKU information, and product prices.");
	data17.put("Product Type", "Standard");
	data17.put("Category", "Low Mood Wellness Support Products");
	data17.put("Visibility", "Hidden");
	data17.put("Minimum Buy Quantity", "1");
	data17.put("Maximum Buy Quantity", "5");
	data17.put("Stock Count", "201");
	data17.put("Intake Form", "AsterSleep Ramelteon Sleep Intake");
	data17.put("Default SKU / Identifier", "AST-EDS-717");
	data17.put("Condition Treated", "Low Mood");
	data17.put("Restrict Multiple Active Prescriptions", "No");
	data17.put("Pricing Type", "Single Item");
	data17.put("Intro Price", "20.90");
	data17.put("Default Price", "37.80");
	data17.put("Sale Price", "30.65");
	data17.put("Sale Start Date", "10/03/2026");
	data17.put("Sales End Date", "12/28/2026");
	data17.put("Lab Test", "No");

	TreeMap<String, String> data18 = new TreeMap<String, String>();
	data18.put("Product Name", "AsterConcentra Cognitive Support Capsules");
	data18.put("Product Image", Paths.get(Image_Path, "AsterConcentra Cognitive Support Capsules.png").toString());
	data18.put("Description", "A synthetic cognitive-support product developed for automated focus and concentration catalog scenarios. This dataset supports testing of condition selection, category organization, inventory management, visibility, quantity limits, intake forms, identifiers, and pricing.");
	data18.put("Product Type", "Standard");
	data18.put("Category", "Focus and Concentration Support Products");
	data18.put("Visibility", "Public");
	data18.put("Minimum Buy Quantity", "1");
	data18.put("Maximum Buy Quantity", "4");
	data18.put("Stock Count", "167");
	data18.put("Intake Form", "AsterSleep Ramelteon Sleep Intake");
	data18.put("Default SKU / Identifier", "AST-CCS-718");
	data18.put("Condition Treated", "Focus / Concentration");
	data18.put("Restrict Multiple Active Prescriptions", "No");
	data18.put("Pricing Type", "Single Item");
	data18.put("Intro Price", "23.45");
	data18.put("Default Price", "41.60");
	data18.put("Sale Price", "33.95");
	data18.put("Sale Start Date", "10/05/2026");
	data18.put("Sales End Date", "12/26/2026");
	data18.put("Lab Test", "No");

	TreeMap<String, String> data19 = new TreeMap<String, String>();
	data19.put("Product Name", "AsterClearDerm Acne Control Gel");
	data19.put("Product Image", Paths.get(Image_Path, "AsterClearDerm Acne Control Gel.png").toString());
	data19.put("Description", "A synthetic dermatology product prepared for automated acne-care catalog workflows. The entry supplies fresh condition, category, stock, purchase-limit, visibility, intake-form, identifier, and promotional-pricing values.");
	data19.put("Product Type", "Prescription");
	data19.put("Category", "Clinical Acne Management Products");
	data19.put("Visibility", "Public");
	data19.put("Minimum Buy Quantity", "1");
	data19.put("Maximum Buy Quantity", "4");
	data19.put("Stock Count", "183");
	data19.put("Intake Form", "AsterSleep Ramelteon Sleep Intake");
	data19.put("Default SKU / Identifier", "AST-CAC-719");
	data19.put("Condition Treated", "Acne");
	data19.put("Restrict Multiple Active Prescriptions", "No");
	data19.put("Pricing Type", "Single Item");
	data19.put("Intro Price", "17.80");
	data19.put("Default Price", "32.95");
	data19.put("Sale Price", "26.40");
	data19.put("Sale Start Date", "10/07/2026");
	data19.put("Sales End Date", "12/24/2026");
	data19.put("Lab Test", "No");

	TreeMap<String, String> data20 = new TreeMap<String, String>();
	data20.put("Product Name", "AsterEczena Barrier Relief Cream");
	data20.put("Product Image", Paths.get(Image_Path, "AsterEczena Barrier Relief Cream.png").toString());
	data20.put("Description", "A synthetic skin-barrier product created for eczema-related product automation. The dataset supports testing of dermatology condition mapping, product categories, inventory quantities, visibility, buying limitations, intake-form linkage, SKU uniqueness, and prices.");
	data20.put("Product Type", "Standard");
	data20.put("Category", "Eczema Barrier Care Products");
	data20.put("Visibility", "Hidden");
	data20.put("Minimum Buy Quantity", "1");
	data20.put("Maximum Buy Quantity", "5");
	data20.put("Stock Count", "218");
	data20.put("Intake Form", "AsterSleep Ramelteon Sleep Intake");
	data20.put("Default SKU / Identifier", "AST-EBR-720");
	data20.put("Condition Treated", "Eczema");
	data20.put("Restrict Multiple Active Prescriptions", "No");
	data20.put("Pricing Type", "Single Item");
	data20.put("Intro Price", "16.60");
	data20.put("Default Price", "30.75");
	data20.put("Sale Price", "24.90");
	data20.put("Sale Start Date", "10/09/2026");
	data20.put("Sales End Date", "12/22/2026");
	data20.put("Lab Test", "No");

	TreeMap<String, String> data21 = new TreeMap<String, String>();
	data21.put("Product Name", "AsterRosaCalm Facial Serum");
	data21.put("Product Image", Paths.get(Image_Path, "AsterRosaCalm Facial Serum.png").toString());
	data21.put("Description", "A synthetic facial-care product generated for rosacea catalog automation. It provides unique values for condition association, dermatology category mapping, stock, quantity restrictions, product visibility, intake-form selection, identifier storage, and pricing.");
	data21.put("Product Type", "Standard");
	data21.put("Category", "Rosacea Facial Care Products");
	data21.put("Visibility", "Public");
	data21.put("Minimum Buy Quantity", "1");
	data21.put("Maximum Buy Quantity", "4");
	data21.put("Stock Count", "174");
	data21.put("Intake Form", "AsterSleep Ramelteon Sleep Intake");
	data21.put("Default SKU / Identifier", "AST-RFS-721");
	data21.put("Condition Treated", "Rosacea");
	data21.put("Restrict Multiple Active Prescriptions", "No");
	data21.put("Pricing Type", "Single Item");
	data21.put("Intro Price", "19.95");
	data21.put("Default Price", "36.50");
	data21.put("Sale Price", "29.45");
	data21.put("Sale Start Date", "10/11/2026");
	data21.put("Sales End Date", "12/20/2026");
	data21.put("Lab Test", "No");

	TreeMap<String, String> data22 = new TreeMap<String, String>();
	data22.put("Product Name", "AsterMigraEase Headache Support Tablets");
	data22.put("Product Image", Paths.get(Image_Path, "AsterMigraEase Headache Support Tablets.png").toString());
	data22.put("Description", "A synthetic neurological care product intended for migraine-related prescription catalog automation. This entry provides fresh inventory, buying-limit, category, condition, visibility, intake-form, SKU, and pricing information.");
	data22.put("Product Type", "Prescription");
	data22.put("Category", "Migraine Neurological Care Products");
	data22.put("Visibility", "Public");
	data22.put("Minimum Buy Quantity", "1");
	data22.put("Maximum Buy Quantity", "3");
	data22.put("Stock Count", "121");
	data22.put("Intake Form", "AsterSleep Ramelteon Sleep Intake");
	data22.put("Default SKU / Identifier", "AST-MHS-722");
	data22.put("Condition Treated", "Migraine");
	data22.put("Restrict Multiple Active Prescriptions", "No");
	data22.put("Pricing Type", "Single Item");
	data22.put("Intro Price", "26.75");
	data22.put("Default Price", "47.90");
	data22.put("Sale Price", "39.10");
	data22.put("Sale Start Date", "10/13/2026");
	data22.put("Sales End Date", "12/18/2026");
	data22.put("Lab Test", "No");

	TreeMap<String, String> data23 = new TreeMap<String, String>();
	data23.put("Product Name", "AsterRefluxa Digestive Relief Capsules");
	data23.put("Product Image", Paths.get(Image_Path, "AsterRefluxa Digestive Relief Capsules.png").toString());
	data23.put("Description", "A synthetic digestive-care product prepared for GERD-related catalog workflows. The dataset supports testing of condition mapping, digestive category selection, stock management, visibility, quantity limits, intake-form linkage, identifiers, and promotional pricing.");
	data23.put("Product Type", "Standard");
	data23.put("Category", "GERD Digestive Care Products");
	data23.put("Visibility", "Public");
	data23.put("Minimum Buy Quantity", "1");
	data23.put("Maximum Buy Quantity", "5");
	data23.put("Stock Count", "205");
	data23.put("Intake Form", "AsterSleep Ramelteon Sleep Intake");
	data23.put("Default SKU / Identifier", "AST-RDR-723");
	data23.put("Condition Treated", "GERD");
	data23.put("Restrict Multiple Active Prescriptions", "No");
	data23.put("Pricing Type", "Single Item");
	data23.put("Intro Price", "18.25");
	data23.put("Default Price", "33.40");
	data23.put("Sale Price", "27.15");
	data23.put("Sale Start Date", "10/15/2026");
	data23.put("Sales End Date", "12/16/2026");
	data23.put("Lab Test", "No");

	TreeMap<String, String> data24 = new TreeMap<String, String>();
	data24.put("Product Name", "AsterUroCare UTI Support Tablets");
	data24.put("Product Image", Paths.get(Image_Path, "AsterUroCare UTI Support Tablets.png").toString());
	data24.put("Description", "A synthetic urinary-care product developed for UTI-related prescription product automation. This dataset provides unique condition mapping, category information, stock values, visibility, purchasing boundaries, intake-form association, SKU values, and prices.");
	data24.put("Product Type", "Prescription");
	data24.put("Category", "Urinary Tract Infection Care Products");
	data24.put("Visibility", "Public");
	data24.put("Minimum Buy Quantity", "1");
	data24.put("Maximum Buy Quantity", "3");
	data24.put("Stock Count", "137");
	data24.put("Intake Form", "AsterSleep Ramelteon Sleep Intake");
	data24.put("Default SKU / Identifier", "AST-UUS-724");
	data24.put("Condition Treated", "UTI");
	data24.put("Restrict Multiple Active Prescriptions", "No");
	data24.put("Pricing Type", "Single Item");
	data24.put("Intro Price", "21.80");
	data24.put("Default Price", "39.60");
	data24.put("Sale Price", "32.25");
	data24.put("Sale Start Date", "10/17/2026");
	data24.put("Sales End Date", "12/14/2026");
	data24.put("Lab Test", "Yes");

	TreeMap<String, String> data25 = new TreeMap<String, String>();
	data25.put("Product Name", "AsterSafeGuard STI Care Pack");
	data25.put("Product Image", Paths.get(Image_Path, "AsterSafeGuard STI Care Pack.png").toString());
	data25.put("Description", "A synthetic care product created for automated STI-related catalog scenarios. The dataset supports condition selection, category mapping, inventory controls, visibility, purchase restrictions, intake-form assignment, product identifier testing, pricing, and lab-test workflow coverage.");
	data25.put("Product Type", "Prescription");
	data25.put("Category", "Sexually Transmitted Infection Care Products");
	data25.put("Visibility", "Hidden");
	data25.put("Minimum Buy Quantity", "1");
	data25.put("Maximum Buy Quantity", "2");
	data25.put("Stock Count", "94");
	data25.put("Intake Form", "AsterSleep Ramelteon Sleep Intake");
	data25.put("Default SKU / Identifier", "AST-SCP-725");
	data25.put("Condition Treated", "STIs");
	data25.put("Restrict Multiple Active Prescriptions", "No");
	data25.put("Pricing Type", "Single Item");
	data25.put("Intro Price", "48.90");
	data25.put("Default Price", "82.75");
	data25.put("Sale Price", "69.40");
	data25.put("Sale Start Date", "10/19/2026");
	data25.put("Sales End Date", "12/12/2026");
	data25.put("Lab Test", "Yes");

	TreeMap<String, String> data26 = new TreeMap<String, String>();
	data26.put("Product Name", "AsterLipoRestore Metabolic Support Kit");
	data26.put("Product Image", Paths.get(Image_Path, "AsterLipoRestore Metabolic Support Kit.png").toString());
	data26.put("Description", "A synthetic metabolic-care product prepared specifically for QA automation of HIV-associated lipodystrophy product workflows. The entry provides fresh condition, category, inventory, quantity, visibility, intake-form, SKU, pricing, and lab-test values.");
	data26.put("Product Type", "Prescription");
	data26.put("Category", "HIV Metabolic Body Composition Products");
	data26.put("Visibility", "Public");
	data26.put("Minimum Buy Quantity", "1");
	data26.put("Maximum Buy Quantity", "2");
	data26.put("Stock Count", "76");
	data26.put("Intake Form", "AsterSleep Ramelteon Sleep Intake");
	data26.put("Default SKU / Identifier", "AST-LMS-726");
	data26.put("Condition Treated", "HIV-Associated Lipodystrophy");
	data26.put("Restrict Multiple Active Prescriptions", "No");
	data26.put("Pricing Type", "Single Item");
	data26.put("Intro Price", "96.50");
	data26.put("Default Price", "158.90");
	data26.put("Sale Price", "134.75");
	data26.put("Sale Start Date", "10/21/2026");
	data26.put("Sales End Date", "12/10/2026");
	data26.put("Lab Test", "Yes");


	TreeMap<String, String> data27 = new TreeMap<String, String>();
	data27.put("Product Name", "AsterChill Reusable Cooling Wrap");
	data27.put("Product Image", Paths.get(Image_Path, "AsterChill Reusable Cooling Wrap.png").toString());
	data27.put("Description", "A fictional reusable cooling wrap for testing optional add-on purchases with AsterMigraNova Migraine Wellness Tablets, including quantity limits, stock tracking, and checkout totals.");
	data27.put("Product Type", "Add-On");
	data27.put("Category", "Migraine Neurological Care Products");
	data27.put("Visibility", "Public");
	data27.put("Minimum Buy Quantity", "1");
	data27.put("Maximum Buy Quantity", "3");
	data27.put("Stock Count", "120");
	data27.put("Intake Form", "");
	data27.put("Default SKU / Identifier", "AST-AMN-ADD-903");
	data27.put("Condition Treated", "");
	data27.put("Restrict Multiple Active Prescriptions", "No");
	data27.put("Pricing Type", "Single Item");
	data27.put("Intro Price", "");
	data27.put("Default Price", "12.99");
	data27.put("Sale Price", "");
	data27.put("Sale Start Date", "");
	data27.put("Sales End Date", "");
	data27.put("Lab Test", "No");

	TreeMap<String, String> data28 = new TreeMap<String, String>();
	data28.put("Product Name", "AsterShade Light-Blocking Eye Mask");
	data28.put("Product Image", Paths.get(Image_Path, "AsterShade Light-Blocking Eye Mask.png").toString());
	data28.put("Description", "A fictional light-blocking eye mask for testing optional add-on purchases with AsterMigraNova Migraine Wellness Tablets, including add-on selection, inventory tracking, and checkout totals.");
	data28.put("Product Type", "Add-On");
	data28.put("Category", "Migraine Neurological Care Products");
	data28.put("Visibility", "Public");
	data28.put("Minimum Buy Quantity", "1");
	data28.put("Maximum Buy Quantity", "3");
	data28.put("Stock Count", "150");
	data28.put("Intake Form", "");
	data28.put("Default SKU / Identifier", "AST-AMN-ADD-904");
	data28.put("Condition Treated", "");
	data28.put("Restrict Multiple Active Prescriptions", "No");
	data28.put("Pricing Type", "Single Item");
	data28.put("Intro Price", "");
	data28.put("Default Price", "9.49");
	data28.put("Sale Price", "");
	data28.put("Sale Start Date", "");
	data28.put("Sales End Date", "");
	data28.put("Lab Test", "No");

	TreeMap<String, String> data29 = new TreeMap<String, String>();
	data29.put("Product Name", "AsterTrace Headache Tracking Journal");
	data29.put("Product Image", Paths.get(Image_Path, "AsterTrace Headache Tracking Journal.png").toString());
	data29.put("Description", "A fictional headache tracking journal for testing optional add-on purchases with AsterMigraNova Migraine Wellness Tablets, including quantity limits, inventory tracking, and checkout totals.");
	data29.put("Product Type", "Add-On");
	data29.put("Category", "Migraine Neurological Care Products");
	data29.put("Visibility", "Public");
	data29.put("Minimum Buy Quantity", "1");
	data29.put("Maximum Buy Quantity", "3");
	data29.put("Stock Count", "160");
	data29.put("Intake Form", "");
	data29.put("Default SKU / Identifier", "AST-AMN-ADD-905");
	data29.put("Condition Treated", "");
	data29.put("Restrict Multiple Active Prescriptions", "No");
	data29.put("Pricing Type", "Single Item");
	data29.put("Intro Price", "");
	data29.put("Default Price", "6.99");
	data29.put("Sale Price", "");
	data29.put("Sale Start Date", "");
	data29.put("Sales End Date", "");
	data29.put("Lab Test", "No");

	TreeMap<String, String> data30 = new TreeMap<String, String>();
	data30.put("Product Name", "AsterHush Noise-Reducing Ear Plugs");
	data30.put("Product Image", Paths.get(Image_Path, "AsterHush Noise-Reducing Ear Plugs.png").toString());
	data30.put("Description", "A fictional noise-reducing ear plug set for testing optional add-on purchases with AsterMigraNova Migraine Wellness Tablets, including quantity limits, stock tracking, and checkout totals.");
	data30.put("Product Type", "Add-On");
	data30.put("Category", "Migraine Neurological Care Products");
	data30.put("Visibility", "Public");
	data30.put("Minimum Buy Quantity", "1");
	data30.put("Maximum Buy Quantity", "3");
	data30.put("Stock Count", "200");
	data30.put("Intake Form", "");
	data30.put("Default SKU / Identifier", "AST-AMN-ADD-906");
	data30.put("Condition Treated", "");
	data30.put("Restrict Multiple Active Prescriptions", "No");
	data30.put("Pricing Type", "Single Item");
	data30.put("Intro Price", "");
	data30.put("Default Price", "5.99");
	data30.put("Sale Price", "");
	data30.put("Sale Start Date", "");
	data30.put("Sales End Date", "");
	data30.put("Lab Test", "No");

	TreeMap<String, String> data31 = new TreeMap<String, String>();
	data31.put("Product Name", "AsterMint Cooling Temple Roll-On");
	data31.put("Product Image", Paths.get(Image_Path, "AsterMint Cooling Temple Roll-On.png").toString());
	data31.put("Description", "A fictional cooling temple roll-on for testing optional add-on purchases with AsterMigraNova Migraine Wellness Tablets, including add-on selection, inventory tracking, and checkout totals.");
	data31.put("Product Type", "Add-On");
	data31.put("Category", "Migraine Neurological Care Products");
	data31.put("Visibility", "Public");
	data31.put("Minimum Buy Quantity", "1");
	data31.put("Maximum Buy Quantity", "3");
	data31.put("Stock Count", "140");
	data31.put("Intake Form", "");
	data31.put("Default SKU / Identifier", "AST-AMN-ADD-907");
	data31.put("Condition Treated", "");
	data31.put("Restrict Multiple Active Prescriptions", "No");
	data31.put("Pricing Type", "Single Item");
	data31.put("Intro Price", "");
	data31.put("Default Price", "8.49");
	data31.put("Sale Price", "");
	data31.put("Sale Start Date", "");
	data31.put("Sales End Date", "");
	data31.put("Lab Test", "No");

	TreeMap<String, String> data32 = new TreeMap<String, String>();
	data32.put("Product Name", "AsterGrip Acupressure Wristband");
	data32.put("Product Image", Paths.get(Image_Path, "AsterGrip Acupressure Wristband.png").toString());
	data32.put("Description", "A fictional acupressure wristband pair for testing optional add-on purchases with AsterMigraNova Migraine Wellness Tablets, including quantity limits, inventory tracking, and checkout totals.");
	data32.put("Product Type", "Add-On");
	data32.put("Category", "Migraine Neurological Care Products");
	data32.put("Visibility", "Public");
	data32.put("Minimum Buy Quantity", "1");
	data32.put("Maximum Buy Quantity", "3");
	data32.put("Stock Count", "110");
	data32.put("Intake Form", "");
	data32.put("Default SKU / Identifier", "AST-AMN-ADD-908");
	data32.put("Condition Treated", "");
	data32.put("Restrict Multiple Active Prescriptions", "No");
	data32.put("Pricing Type", "Single Item");
	data32.put("Intro Price", "");
	data32.put("Default Price", "10.99");
	data32.put("Sale Price", "");
	data32.put("Sale Start Date", "");
	data32.put("Sales End Date", "");
	data32.put("Lab Test", "No");


return new Object[][] {/*
	{ data6 },
	{ data7 },
	{ data8 },
	{ data9 },
	{ data10 },
	{ data11 },
	{ data12 }, 
	{ data13 }, 
	{ data14 },
	{ data15 },
	{ data16 },
	{ data17 },
	{ data18 },
	{ data19 },
	{ data20 },
	{ data21 },
	{ data22 },
	{ data23 },
	{ data24 }  
	{ data27 },    
	{ data28 },   
	{ data29 },
	{ data30 },
	{ data31 },  */
	{ data32 }
};

}




@DataProvider
public Object[][] combined_data_provider(){

	Object[][] Products = Product_Create_Data();
	Object[][] Categories = Category_Create_Data();
	Object[][] Labs = Lab_Test_Create_Data();

	ArrayList<Object[]> Combined_Data = new ArrayList<>();

	TreeMap<String,String> Lab_Mapping = new TreeMap<>();
	Lab_Mapping.put("Obesity", "Obesity Comprehensive Metabolic Panel");
	Lab_Mapping.put("Prediabetes", "Obesity HbA1c and Insulin Resistance Panel");
	Lab_Mapping.put("Type 2 Diabetes", "Obesity HbA1c and Insulin Resistance Panel");

	for(Object[] Product_Row : Products){

		@SuppressWarnings("unchecked")
		TreeMap<String,String> Product = (TreeMap<String,String>)Product_Row[0];

		TreeMap<String,String> Matched_Category = null;
		TreeMap<String,String> Matched_Lab = new TreeMap<>();

		String Product_Category = Product.get("Category");
		String Condition_Treated = Product.get("Condition Treated");
		String Required_Lab = Lab_Mapping.get(Condition_Treated);

		Category_Loop:{

			for(Object[] Category_Row : Categories){

				@SuppressWarnings("unchecked")
				TreeMap<String,String> Category = (TreeMap<String,String>)Category_Row[0];

				String Category_Name = Category.get("Category Name");

				if(Product_Category.equals(Category_Name)){
					Matched_Category = Category;
					break Category_Loop;
				}
			}

			throw new IllegalStateException("Category DataProvider not found for: " + Product_Category);

		}

		Lab_Loop:{

			for(Object[] Lab_Row : Labs){

				@SuppressWarnings("unchecked")
				TreeMap<String,String> Lab = (TreeMap<String,String>)Lab_Row[0];

				String Lab_Test_Name = Lab.get("Lab Test Name");

				if(Lab_Test_Name.equals(Required_Lab)){
					Matched_Lab = Lab;
					break Lab_Loop;
				}
			}

			String Product_Lab_Test = Product.get("Lab Test");

			if("Yes".equalsIgnoreCase(Product_Lab_Test)){
				String Product_Name = Product.get("Product Name");
				System.out.println("No matching Lab Test dataset configured for: " + Product_Name);
			}

		}

		Combined_Data.add(new Object[]{Matched_Category, Matched_Lab, Product});
	}

	int Combined_Data_Count = Combined_Data.size();
	return Combined_Data.toArray(new Object[Combined_Data_Count][3]);
}



@Test(dataProvider = "Lab_Test_Create_Data")
public void Lab_Test_ADD(TreeMap<String, String> data) throws Exception {

	Product_Module_Locaters p = new Product_Module_Locaters(d);

	String Lab_Test_Name = data.get("Lab Test Name");
	String Method = data.get("Method");
	String Price = data.get("Price");

	int step = 1;

	try {

		Report_Listen.log_print_in_report().info("──────────────────── 🧪 LAB TEST CREATION ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Scenario:</b> Create a new Lab Test in the Product Module.");
		Report_Listen.log_print_in_report().info("<b>Input:</b> Lab Test Name = " + Lab_Test_Name + " | Method = " + Method + " | Price = " + Price);
		Report_Listen.log_print_in_report().info("<b>Expected:</b> Lab Test should be created successfully with the selected method and configured details.");

		System.out.println("🧪 LAB TEST CREATION");
		System.out.println();
		System.out.println("🔹 Lab Test Name: " + Lab_Test_Name);
		System.out.println();
		System.out.println("🔹 Method: " + Method);
		System.out.println();
		System.out.println("🔹 Price: " + Price);
		System.out.println();

		Report_Listen.log_print_in_report().info("──────────────────── 🧭 LAB TEST TAB NAVIGATION ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Action:</b> Navigate to the Lab Tests tab.");

		System.out.println("🧭 LAB TEST TAB NAVIGATION");
		System.out.println();
		System.out.println("🔹 Step " + step + ": Navigating to the Lab Tests tab.");
		System.out.println();

		Product_Module_Tab_Navigator("Lab Tests");

		Report_Listen.log_print_in_report().pass("✅ Lab Tests tab opened successfully.");
		System.out.println("✅ Lab Tests tab opened successfully.");
		System.out.println();

		step++;

		Report_Listen.log_print_in_report().info("──────────────────── 📝 LAB TEST FORM ACCESS ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Action:</b> Open the Lab Test Add form and retrieve its primary fields.");

		System.out.println("📝 LAB TEST FORM ACCESS");
		System.out.println();
		System.out.println("🔹 Step " + step + ": Opening the Lab Test Add form.");
		System.out.println();

		WebElement Lab_Test_Add = p.Lab_Test_Add_Button();
		Lab_Test_Add.click();

		WebElement Popup_Form = p.Popup_Form();
		List<WebElement> Form_Fields = Popup_Form.findElements(By.xpath(".//input[@id='name' or @id='method' or @id='price']"));
		WebElement Name_Field = Form_Fields.get(0);
		WebElement Method_Field = Form_Fields.get(1);
		WebElement Price_Field = Form_Fields.get(2);

		Report_Listen.log_print_in_report().pass("✅ Lab Test Add form and primary input fields retrieved successfully.");
		System.out.println("✅ Lab Test Add form and primary input fields retrieved successfully.");
		System.out.println();

		step++;

		Report_Listen.log_print_in_report().info("──────────────────── ✏️ LAB TEST BASIC DETAILS ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Action:</b> Enter the Lab Test name.");

		System.out.println("✏️ LAB TEST BASIC DETAILS");
		System.out.println();
		System.out.println("🔹 Step " + step + ": Entering Lab Test Name: " + Lab_Test_Name);
		System.out.println();

		Name_Field.sendKeys(Lab_Test_Name);

		Report_Listen.log_print_in_report().pass("✅ Lab Test Name entered successfully.");
		System.out.println("✅ Lab Test Name entered successfully.");
		System.out.println();

		step++;

		Report_Listen.log_print_in_report().info("──────────────────── ⚙️ LAB TEST METHOD SELECTION ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Action:</b> Select Lab Test Method = " + Method);

		System.out.println("⚙️ LAB TEST METHOD SELECTION");
		System.out.println();
		System.out.println("🔹 Step " + step + ": Selecting Lab Test Method: " + Method);
		System.out.println();

		Method_Field.sendKeys(Method);

		WebElement Method_type_list = p.First_Virtual_List_holder();
		List<WebElement> Method_type_list_options = Method_type_list.findElements(By.xpath(".//*[contains(@class,'ant-select-item ant-select-item-option ant-select-item-option')]"));

		for(WebElement Method_option : Method_type_list_options) {

			String Method_option_text = Method_option.getText();

			if(Method_option_text.equals(Method)) {

				Method_option.click();

				Report_Listen.log_print_in_report().pass("✅ Lab Test Method selected successfully: " + Method);
				System.out.println("✅ Lab Test Method selected successfully: " + Method);
				System.out.println();

				break;
			}
		}

		if(Method.equals("Walk-In")) {

			String Address_Line_1 = data.get("Address Line 1");
			String Address_Line_2 = data.get("Address Line 2");
			String Country = data.get("Country");
			String State = data.get("State");
			String City = data.get("City");
			String Postal_Code = data.get("Postal Code / Zip Code");

			step++;

			Report_Listen.log_print_in_report().info("──────────────────── 📍 WALK-IN LOCATION DETAILS ────────────────────");
			Report_Listen.log_print_in_report().info("<b>Action:</b> Configure Walk-In laboratory address and location details.");
			Report_Listen.log_print_in_report().info("<b>Input:</b> Country = " + Country + " | State = " + State + " | City = " + City + " | Postal Code = " + Postal_Code);

			System.out.println("📍 WALK-IN LOCATION DETAILS");
			System.out.println();
			System.out.println("🔹 Step " + step + ": Entering Walk-In laboratory address details.");
			System.out.println();

			List<WebElement> Address_info_Fields = Popup_Form.findElements(By.xpath(".//input[@id='address1' or @id='address2' or @id='country' or @id='city' or @id='zip']"));
			WebElement Address_Line_1_Field = Address_info_Fields.get(0);
			WebElement Address_Line_2_Field = Address_info_Fields.get(1);
			WebElement Country_Field = Address_info_Fields.get(2);
			WebElement City_Field = Address_info_Fields.get(3);
			WebElement Postal_Code_Field = Address_info_Fields.get(4);

			Address_Line_1_Field.sendKeys(Address_Line_1);
			Address_Line_2_Field.sendKeys(Address_Line_2);

			Report_Listen.log_print_in_report().info("<b>Action:</b> Select Country = " + Country);
			System.out.println("🔹 Selecting Country: " + Country);
			System.out.println();

			Country_Field.click();
			Country_Field.clear();
			Country_Field.sendKeys(Country);

			WebElement Country_type_list = p.Second_Virtual_List_holder();
			List<WebElement> Country_type_list_options = Country_type_list.findElements(By.xpath(".//*[contains(@class,'ant-select-item ant-select-item-option ant-select-item-option')]"));

			for(WebElement Country_option : Country_type_list_options) {

				String Country_option_text = Country_option.getText();

				if(Country_option_text.equals(Country)) {

					Country_option.click();

					Report_Listen.log_print_in_report().pass("✅ Country selected successfully: " + Country);
					System.out.println("✅ Country selected successfully: " + Country);
					System.out.println();

					break;
				}
			}

			Thread.sleep(880);

			Report_Listen.log_print_in_report().info("<b>Action:</b> Select State = " + State);
			System.out.println("🔹 Selecting State: " + State);
			System.out.println();

			WebElement State_Field = Popup_Form.findElement(By.xpath(".//input[@id='state']"));
			State_Field.click();
			State_Field.clear();
			State_Field.sendKeys(State);

			WebElement State_type_list = p.Thrid_Virtual_List_holder();
			List<WebElement> State_type_list_options = State_type_list.findElements(By.xpath(".//*[contains(@class,'ant-select-item ant-select-item-option ant-select-item-option')]"));

			for(WebElement State_option : State_type_list_options) {

				String State_option_text = State_option.getText();

				if(State_option_text.equals(State)) {

					State_option.click();

					Report_Listen.log_print_in_report().pass("✅ State selected successfully: " + State);
					System.out.println("✅ State selected successfully: " + State);
					System.out.println();

					break;
				}
			}

			City_Field.clear();
			City_Field.sendKeys(City);
			Postal_Code_Field.sendKeys(Postal_Code);

			Report_Listen.log_print_in_report().pass("✅ Walk-In laboratory location details entered successfully.");
			System.out.println("✅ Walk-In laboratory location details entered successfully.");
			System.out.println();
		}

		if(Method.equals("Test Kit")) {

			String Kit_Provided_By = data.get("Kit Provided By");

			step++;

			Report_Listen.log_print_in_report().info("──────────────────── 📦 TEST KIT CONFIGURATION ────────────────────");
			Report_Listen.log_print_in_report().info("<b>Action:</b> Configure Test Kit provider.");
			Report_Listen.log_print_in_report().info("<b>Input:</b> Kit Provided By = " + Kit_Provided_By);

			System.out.println("📦 TEST KIT CONFIGURATION");
			System.out.println();
			System.out.println("🔹 Step " + step + ": Selecting Kit Provided By: " + Kit_Provided_By);
			System.out.println();

			WebElement Kit_Provided_By_Field = Popup_Form.findElement(By.xpath(".//input[@id='kit_provided_by']"));
			Kit_Provided_By_Field.sendKeys(Kit_Provided_By);

			WebElement Kit_type_list = p.Second_Virtual_List_holder();
			List<WebElement> Kit_type_list_options = Kit_type_list.findElements(By.xpath(".//*[contains(@class,'ant-select-item ant-select-item-option ant-select-item-option')]"));

			for(WebElement Kit_option : Kit_type_list_options) {

				String Kit_option_text = Kit_option.getText();

				if(Kit_option_text.equals(Kit_Provided_By)) {

					Kit_option.click();

					Report_Listen.log_print_in_report().pass("✅ Kit provider selected successfully: " + Kit_Provided_By);
					System.out.println("✅ Kit provider selected successfully: " + Kit_Provided_By);
					System.out.println();

					break;
				}
			}
		}

		step++;

		Report_Listen.log_print_in_report().info("──────────────────── 💲 LAB TEST PRICING ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Action:</b> Enter Lab Test Price = " + Price);

		System.out.println("💲 LAB TEST PRICING");
		System.out.println();
		System.out.println("🔹 Step " + step + ": Entering Lab Test Price: " + Price);
		System.out.println();

		Price_Field.sendKeys(Price);

		Report_Listen.log_print_in_report().pass("✅ Lab Test Price entered successfully.");
		System.out.println("✅ Lab Test Price entered successfully.");
		System.out.println();

		step++;

		Report_Listen.log_print_in_report().info("──────────────────── 💾 LAB TEST SAVE & VERIFICATION ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Action:</b> Save the Lab Test and verify that the creation flow completes.");

		System.out.println("💾 LAB TEST SAVE & VERIFICATION");
		System.out.println();
		System.out.println("🔹 Step " + step + ": Saving the Lab Test.");
		System.out.println();

		WebElement Save_Button = p.Save_Button();
		Save_Button.click();

		Thread.sleep(800);

		p.Lab_Test_Add_Button();

		Report_Listen.log_print_in_report().pass("✅ Lab Test created successfully: " + Lab_Test_Name);
		System.out.println("✅ Lab Test created successfully: " + Lab_Test_Name);
		System.out.println();

	} catch(Exception e) {

		if(Report_Listen.log_print_in_report() != null) Report_Listen.log_print_in_report().fail("❌ Lab Test creation failed for '" + Lab_Test_Name + "'. Failure reason: " + e.getMessage());

		System.out.println("❌ Lab Test creation failed for: " + Lab_Test_Name);
		System.out.println();

		String Failure_Reason = e.getMessage();
		System.out.println("❌ Failure reason: " + Failure_Reason);
		System.out.println();

		throw e;
	}
}



@Test(dataProvider = "Category_Create_Data")
public void Category_Add(TreeMap<String, String> data) throws Exception {

	String Category_Name_Data = data.get("Category Name");
	String Drug_Class_Code_Data = data.get("Drug Class / Code");
	String Category_Description_Data = data.get("Description");

	Product_Module_Locaters p = new Product_Module_Locaters(d);

	int step = 1;

	try {

		Report_Listen.log_print_in_report().info("──────────────────── 🗂️ CATEGORY CREATION ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Scenario:</b> Create a new Product Category.");
		Report_Listen.log_print_in_report().info("<b>Input:</b> Category Name = " + Category_Name_Data + " | Drug Class / Code = " + Drug_Class_Code_Data);
		Report_Listen.log_print_in_report().info("<b>Expected:</b> Category should be created successfully and become available in the Product Module.");

		System.out.println("🗂️ CATEGORY CREATION");
		System.out.println();
		System.out.println("🔹 Category Name: " + Category_Name_Data);
		System.out.println();
		System.out.println("🔹 Drug Class / Code: " + Drug_Class_Code_Data);
		System.out.println();

		Report_Listen.log_print_in_report().info("──────────────────── 🧭 CATEGORY TAB NAVIGATION ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Action:</b> Navigate to the Categories tab of the Product Module.");

		System.out.println("🧭 CATEGORY TAB NAVIGATION");
		System.out.println();
		System.out.println("🔹 Step " + step + ": Navigating to the Categories tab.");
		System.out.println();

		Product_Module_Tab_Navigator("Categories");

		Report_Listen.log_print_in_report().pass("✅ Categories tab opened successfully.");
		System.out.println("✅ Categories tab opened successfully.");
		System.out.println();

		step++;

		Report_Listen.log_print_in_report().info("──────────────────── 📝 CATEGORY FORM ACCESS ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Action:</b> Open the Category Add form.");

		System.out.println("📝 CATEGORY FORM ACCESS");
		System.out.println();
		System.out.println("🔹 Step " + step + ": Opening the Category Add form.");
		System.out.println();

		WebElement Category_Add = p.Category_Add_Button();
		Category_Add.click();

		WebElement Popup_Form = p.Popup_Form();

		Report_Listen.log_print_in_report().pass("✅ Category Add form displayed successfully.");
		System.out.println("✅ Category Add form displayed successfully.");
		System.out.println();

		step++;

		Report_Listen.log_print_in_report().info("──────────────────── ✏️ CATEGORY DETAILS ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Action:</b> Enter Category Name, Drug Class / Code and Description.");

		System.out.println("✏️ CATEGORY DETAILS");
		System.out.println();
		System.out.println("🔹 Step " + step + ": Entering Category details.");
		System.out.println();

		List<WebElement> Form_Fields = Popup_Form.findElements(By.xpath(".//input"));
		WebElement Category_Name = Form_Fields.get(0);
		WebElement Drug_Class_Field = Form_Fields.get(1);
		WebElement Category_Description = Popup_Form.findElement(By.xpath(".//textarea"));

		Category_Name.clear();
		Category_Name.sendKeys(Category_Name_Data);

		Report_Listen.log_print_in_report().info("<b>Category Name:</b> " + Category_Name_Data);
		System.out.println("✅ Category Name entered: " + Category_Name_Data);
		System.out.println();

		Drug_Class_Field.clear();
		Drug_Class_Field.sendKeys(Drug_Class_Code_Data);

		Report_Listen.log_print_in_report().info("<b>Drug Class / Code:</b> " + Drug_Class_Code_Data);
		System.out.println("✅ Drug Class / Code entered: " + Drug_Class_Code_Data);
		System.out.println();

		Category_Description.clear();
		Category_Description.sendKeys(Category_Description_Data);

		Report_Listen.log_print_in_report().info("<b>Description:</b> " + Category_Description_Data);
		System.out.println("✅ Category Description entered successfully.");
		System.out.println();

		step++;

		Report_Listen.log_print_in_report().info("──────────────────── 💾 CATEGORY SAVE & VERIFICATION ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Action:</b> Save the Category and verify that the Category creation flow completes.");

		System.out.println("💾 CATEGORY SAVE & VERIFICATION");
		System.out.println();
		System.out.println("🔹 Step " + step + ": Saving the Category.");
		System.out.println();

		WebElement Save_Button = p.Save_Button();
		Save_Button.click();
		WebElement Confirmation_Message = p.Success_Toast();
		String Confirmation_Message_Text = Confirmation_Message.getText().trim();

		Report_Listen.log_print_in_report().pass("✅ Confirmation Message: " + Confirmation_Message_Text);
		System.out.println("✅ Confirmation message displayed: " + Confirmation_Message_Text);
		System.out.println();
		p.Category_Add_Button();

		Report_Listen.log_print_in_report().pass("✅ Category created successfully with Category Name: " + Category_Name_Data);
		System.out.println("✅ Category created successfully with Category Name: " + Category_Name_Data);
		System.out.println();

	} catch(Exception e) {

		if(Report_Listen.log_print_in_report() != null) Report_Listen.log_print_in_report().fail("❌ Category creation failed for Category Name '" + Category_Name_Data + "'. Failure reason: " + e.getMessage());

		System.out.println("❌ Category creation failed for Category Name: " + Category_Name_Data);
		System.out.println();

		String Failure_Reason = e.getMessage();
		System.out.println("❌ Failure reason: " + Failure_Reason);
		System.out.println();

		throw e;
	}
}
	
   
 public void Product_Module_Tab_Navigator(String Tab_Option) throws Exception {

	Product_Module_Locaters p = new Product_Module_Locaters(d);

	try {

		Report_Listen.log_print_in_report().info("──────────────────── 🧭 PRODUCT MODULE TAB NAVIGATION ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Action:</b> Access the Product Module and navigate to the '" + Tab_Option + "' tab.");

		System.out.println("🧭 PRODUCT MODULE TAB NAVIGATION");
		System.out.println();
		System.out.println("🔹 Navigating to Product Module tab: " + Tab_Option);
		System.out.println();

		Product_Module_Accessor();

		Report_Listen.log_print_in_report().info("<b>Action:</b> Retrieve the Product Module top navigation bar.");
		System.out.println("🔹 Retrieving the Product Module top navigation bar.");
		System.out.println();

		WebElement Nav_Bar = p.Top_Navigation_bar();

		List<WebElement> Tabs = Nav_Bar.findElements(By.xpath(".//div[@class='ant-tabs-tab']"));

		Report_Listen.log_print_in_report().info("<b>Action:</b> Search the available tabs for '" + Tab_Option + "'.");
		System.out.println("🔹 Searching available tabs for: " + Tab_Option);
		System.out.println();

		for(WebElement tab : Tabs) {

			String Tab_Name = tab.getText().trim();

			if(Tab_Name.equalsIgnoreCase(Tab_Option)) {

				tab.click();

				Report_Listen.log_print_in_report().pass("✅ Navigated to the '" + Tab_Option + "' tab successfully.");
				System.out.println("✅ Navigated to the " + Tab_Option + " tab successfully.");
				System.out.println();

				break;
			}
		}

	} catch(Exception e) {

		if(Report_Listen.log_print_in_report() != null) Report_Listen.log_print_in_report().fail("❌ Failed to navigate to the '" + Tab_Option + "' tab. Failure reason: " + e.getMessage());

		System.out.println("❌ Failed to navigate to the " + Tab_Option + " tab.");
		System.out.println();

		String Failure_Reason = e.getMessage();
		System.out.println("❌ Failure reason: " + Failure_Reason);
		System.out.println();

		throw e;
	}
}
	   
   
@Test(dataProvider="combined_data_provider")
public void Product_Add(TreeMap<String, String> Category_Create_Data, TreeMap<String, String> Lab_Test_Create_Data, TreeMap<String, String> Product_data) throws Exception{

	Product_Module_Locaters p = new Product_Module_Locaters(d);
	Repeat rp = new Repeat(d);

	String Product_Name = Product_data.get("Product Name");
	String Description = Product_data.get("Description");
	String Product_Image = Product_data.get("Product Image");
	String Product_Type = Product_data.get("Product Type");
	String Category = Category_Create_Data.get("Category Name");
	String Visibility = Product_data.get("Visibility");
	String Minimum_Buy_Quantity = Product_data.get("Minimum Buy Quantity");
	String Maximum_Buy_Quantity = Product_data.get("Maximum Buy Quantity");
	String Stock_Count = Product_data.get("Stock Count");
	String Intake_Form = Product_data.get("Intake Form");
	String Default_SKU_Identifier = Product_data.get("Default SKU / Identifier");
	String Condition_Treated = Product_data.get("Condition Treated");
	String Restrict_Multiple_Active_Prescriptions = Product_data.get("Restrict Multiple Active Prescriptions");
	String Pricing_Type = Product_data.get("Pricing Type");
	String Intro_Price = Product_data.get("Intro Price");
	String Default_Price = Product_data.get("Default Price");
	String Sale_Price = Product_data.get("Sale Price");
	String Sale_Start_Date = Product_data.get("Sale Start Date");
	String Sales_End_Date = Product_data.get("Sales End Date");
	String Lab_Test = Lab_Test_Create_Data.get("Lab Test Name");
	Boolean Add_On_Product = Product_Type.equalsIgnoreCase("Add-On");

	int step = 1;

	try{

		Report_Listen.log_print_in_report().info("──────────────────── 📦 PRODUCT CREATION ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Scenario:</b> Create a new Product in the Product Module.");
		Report_Listen.log_print_in_report().info("<b>Input:</b> Product Name = " + Product_Name + " | Product Type = " + Product_Type + " | Category = " + Category);
		Report_Listen.log_print_in_report().info("<b>Expected:</b> Product should be created successfully with the configured catalog, inventory and pricing information.");

		System.out.println();
		System.out.println("📦 PRODUCT CREATION");
		System.out.println("Product Name : " + Product_Name);
		System.out.println("Product Type : " + Product_Type);
		System.out.println("Category     : " + Category);
		System.out.println("Pricing Type : " + Pricing_Type);

		// Product Form Access
		Report_Listen.log_print_in_report().info("──────────────────── 📝 PRODUCT FORM ACCESS ────────────────────");

		System.out.println();
		System.out.println("📝 PRODUCT FORM ACCESS");
		System.out.println("Step " + step + ": Opening Product Add form.");

		WebElement Product_Add = Product_Module_Accessor();
		rp.movetoelement(Product_Add);
		Product_Add.click();

		p.Description_form();

		WebElement Product_form = p.Form();

		Report_Listen.log_print_in_report().pass("Product Add form opened successfully.");
		System.out.println("✅ Product Add form opened successfully.");

		step++;

		// Product Form Field Retrieval
		Report_Listen.log_print_in_report().info("──────────────────── 🔎 PRODUCT FORM FIELD RETRIEVAL ────────────────────");

		System.out.println();
		System.out.println("🔎 PRODUCT FORM FIELD RETRIEVAL");
		System.out.println("Step " + step + ": Retrieving Product Add form fields.");

		List<WebElement> Inputs;

		try{
			Inputs = p.Product_Add_Form_Inputs(Product_form);
		}
		catch(Exception e){
			Thread.sleep(1300);
			System.out.println("⚠️ Retrying Product form field retrieval.");
			Report_Listen.log_print_in_report().warning("Retrying Product form input retrieval.");
			Inputs = p.Product_Add_Form_Inputs(Product_form);
		}

		if(Add_On_Product == false){

			int Inputs_Count = Inputs.size();

			if(Inputs_Count<14){
				throw new IllegalStateException("Expected 14 Product form inputs but found: " + Inputs_Count);
			}

			// Existing Negative Validation
			Negative_Validation_Check_for_Product_Add(Inputs, Category_Create_Data, Lab_Test_Create_Data, Product_data);

			// Retrieve Fields After Negative Validation Reset
			WebElement Product_Form_After_Reset = p.Form();
			Inputs = p.Product_Add_Form_Inputs(Product_Form_After_Reset);
		}
		else{

			System.out.println("ℹ️ Add-On Product will use the positive creation flow.");
			Report_Listen.log_print_in_report().info("Add-On Product will use the positive creation flow.");
		}

		WebElement Product_Name_Input = Inputs.get(0);
		WebElement Description_Input = p.Textarea_Description_Field();
		WebElement Product_Type_Input = Inputs.get(1);

		System.out.println("✅ Product Name, Description and Product Type fields retrieved successfully.");
		Report_Listen.log_print_in_report().pass("Product Name, Description and Product Type fields retrieved successfully.");

		step++;

		// Product Basic Information
		Report_Listen.log_print_in_report().info("──────────────────── ✏️ PRODUCT BASIC DETAILS ────────────────────");

		System.out.println();
		System.out.println("✏️ PRODUCT BASIC DETAILS");
		System.out.println("Step " + step + ": Entering Product Name and Description.");

		Product_Name_Input.clear();
		Product_Name_Input.sendKeys(Product_Name);

		Description_Input.clear();
		Description_Input.sendKeys(Description);

		System.out.println("Product Name : " + Product_Name);
		System.out.println("Description  : Entered successfully");

		WebElement Image_Upload = p.Product_Image_Upload_Input();
		Image_Upload.sendKeys(Product_Image);

		System.out.println("Product Image : Uploaded");

		Report_Listen.log_print_in_report().pass("Product Name, Description and Image entered successfully.");

		step++;

		// Product Type Selection
		Report_Listen.log_print_in_report().info("──────────────────── 🏷️ PRODUCT TYPE & CATEGORY ────────────────────");

		System.out.println();
		System.out.println("🏷️ PRODUCT TYPE & CATEGORY");
		System.out.println("Selecting Product Type : " + Product_Type);

		String Add_On_Popup_XPath = "/ancestor::div[contains(@class,'ant-select-dropdown') and not(contains(@class,'ant-select-dropdown-hidden'))][1]//div[@class='rc-virtual-list-holder']";
		String Add_On_Option_XPath = "//*[contains(concat(' ', normalize-space(@class), ' '), ' ant-select-item-option ') and not(contains(@class,'ant-select-item-option-disabled'))]";
		String Add_On_Select_Content_XPath = "/ancestor::div[contains(concat(' ', normalize-space(@class), ' '), ' ant-select-content ')][1]";
		String Add_On_Selected_Value_XPath = Add_On_Select_Content_XPath + "[normalize-space(.)!='' and not(.//*[contains(concat(' ', normalize-space(@class), ' '), ' ant-select-placeholder ')])]";

		if(Add_On_Product == true){

			Product_form = p.Form();
			WebElement Product_Type_Dropdown = Product_form.findElement(By.xpath(".//input[@id='type']" + Add_On_Select_Content_XPath));
			rp.movetoelement(Product_Type_Dropdown);
			Product_Type_Dropdown.click();

			WebElement Add_On_Option = rp.wait_for_presence_of_theElement(By.xpath("//*[@id='type_list']" + Add_On_Popup_XPath + Add_On_Option_XPath + "[normalize-space(.)='Add-On']"));
			rp.wait_for_theElement_to_be_clickable(Add_On_Option);
			rp.movetoelement(Add_On_Option);
			Add_On_Option.click();

		}
		else{

			Product_Type_Input.sendKeys(Product_Type);

			WebElement Prod_type_list = p.First_Virtual_List_holder();
			List<WebElement> Prod_type_list_options = Prod_type_list.findElements(By.xpath(".//*[contains(@class,'ant-select-item-option')]"));

			for(WebElement option : Prod_type_list_options){

				String Product_Type_Option_Text = option.getText().trim();

				if(Product_Type_Option_Text.equalsIgnoreCase(Product_Type)){

					rp.movetoelement(option);
					option.click();

					System.out.println("✅ Product Type selected: " + Product_Type);
					Report_Listen.log_print_in_report().pass("Product Type selected successfully: " + Product_Type);

					break;
				}
			}

		}

		WebElement Product_Category_Input;
		WebElement Product_Visibility_Input;
		WebElement Min_Quantity_Input;
		WebElement Max_Quantity_Input;
		WebElement Stock_Input;
		WebElement Default_SKU;

		if(Add_On_Product == true){

			Product_form = p.Form();

			WebElement Selected_Product_Type = Product_form.findElement(By.xpath(".//input[@id='type' and @aria-expanded='false']" + Add_On_Selected_Value_XPath));
			rp.wait_for_theElement(Selected_Product_Type);

			String Actual_Product_Type = Selected_Product_Type.getText().trim();

			if(Product_Type.equalsIgnoreCase(Actual_Product_Type) == false){
				throw new IllegalStateException("Product Type mismatch. Expected: " + Product_Type + " | Actual: " + Actual_Product_Type);
			}

			System.out.println("✅ Product Type selected: " + Actual_Product_Type);
			Report_Listen.log_print_in_report().pass("Product Type selected successfully: " + Actual_Product_Type);

			Product_form = p.Form();
			Product_Category_Input = Product_form.findElement(By.id("categories"));
			Product_Visibility_Input = Product_form.findElement(By.id("visibility"));
			Min_Quantity_Input = Product_form.findElement(By.id("min_buy_qty"));
			Max_Quantity_Input = Product_form.findElement(By.id("max_buy_qty"));
			Stock_Input = Product_form.findElement(By.id("stock"));
			Default_SKU = Product_form.findElement(By.id("sku"));
		}
		else{

			Product_Category_Input = Inputs.get(2);
			Product_Visibility_Input = Inputs.get(3);
			Min_Quantity_Input = Inputs.get(4);
			Max_Quantity_Input = Inputs.get(5);
			Stock_Input = Inputs.get(6);
			Default_SKU = Inputs.get(7);
		}

		// Product Category Selection
		System.out.println("Selecting Product Category : " + Category);

		Product_Category_Input.sendKeys(Category);

		if(Add_On_Product == true){

			String Category_Option_Text = org.openqa.selenium.support.ui.Quotes.escape(Category);
			WebElement Category_Option = rp.wait_for_presence_of_theElement(By.xpath("//*[@id='categories_list']" + Add_On_Popup_XPath + Add_On_Option_XPath + "[normalize-space(.)=" + Category_Option_Text + "]"));
			rp.wait_for_theElement_to_be_clickable(Category_Option);
			rp.movetoelement(Category_Option);
			Category_Option.click();

			System.out.println("✅ Product Category selected: " + Category);
			Report_Listen.log_print_in_report().pass("Product Category selected successfully: " + Category);

		}
		else{

			WebElement Categories_type_list = p.Thrid_Virtual_List_holder();
			List<WebElement> Categories_type_list_options = Categories_type_list.findElements(By.xpath(".//*[contains(@class,'ant-select-item-option')]"));

			for(WebElement option : Categories_type_list_options){

				String Categories_Option_Text = option.getText().trim();

				if(Categories_Option_Text.equalsIgnoreCase(Category)){

					rp.movetoelement(option);
					option.click();

					System.out.println("✅ Product Category selected: " + Category);
					Report_Listen.log_print_in_report().pass("Product Category selected successfully: " + Category);

					break;
				}
			}

		}

		step++;

		// Product Visibility
		Report_Listen.log_print_in_report().info("──────────────────── 👁️ PRODUCT VISIBILITY ────────────────────");

		System.out.println();
		System.out.println("👁️ PRODUCT VISIBILITY");
		System.out.println("Selecting Product Visibility : " + Visibility);

		if(Add_On_Product == true){

			WebElement Visibility_Product_Form = p.Form();
			WebElement Visibility_Dropdown = Visibility_Product_Form.findElement(By.xpath(".//input[@id='visibility']" + Add_On_Select_Content_XPath));
			rp.movetoelement(Visibility_Dropdown);
			Visibility_Dropdown.click();

			String Visibility_Option_Text = org.openqa.selenium.support.ui.Quotes.escape(Visibility);
			WebElement Visibility_Option = rp.wait_for_presence_of_theElement(By.xpath("//*[@id='visibility_list']" + Add_On_Popup_XPath + Add_On_Option_XPath + "[normalize-space(.)=" + Visibility_Option_Text + "]"));
			rp.wait_for_theElement_to_be_clickable(Visibility_Option);
			rp.movetoelement(Visibility_Option);
			Visibility_Option.click();

			System.out.println("✅ Product Visibility selected: " + Visibility);
			Report_Listen.log_print_in_report().pass("Product Visibility selected successfully: " + Visibility);

		}
		else{

			Product_Visibility_Input.sendKeys(Visibility);

			WebElement Product_Visibility_list = p.Second_Virtual_List_holder();
			List<WebElement> Product_Visibility_list_options = Product_Visibility_list.findElements(By.xpath(".//*[contains(@class,'ant-select-item-option')]"));

			for(WebElement option : Product_Visibility_list_options){

				String Product_Visibility_Option_Text = option.getText().trim();

				if(Product_Visibility_Option_Text.contains(Visibility)){

					rp.movetoelement(option);
					option.click();

					System.out.println("✅ Product Visibility selected: " + Visibility);
					Report_Listen.log_print_in_report().pass("Product Visibility selected successfully: " + Visibility);

					break;
				}
			}

		}

		step++;

		if(Add_On_Product == true){

			WebElement Selected_Category = rp.wait_for_presence_of_theElement(By.xpath("//form//input[@id='categories' and @aria-expanded='false']" + Add_On_Selected_Value_XPath));
			rp.wait_for_theElement(Selected_Category);
			String Actual_Category = Selected_Category.getText().trim();

			WebElement Selected_Visibility = rp.wait_for_presence_of_theElement(By.xpath("//form//input[@id='visibility' and @aria-expanded='false']" + Add_On_Selected_Value_XPath));
			rp.wait_for_theElement(Selected_Visibility);
			String Actual_Visibility = Selected_Visibility.getText().trim();

			if(Category.equalsIgnoreCase(Actual_Category) == false || Visibility.equalsIgnoreCase(Actual_Visibility) == false){
				throw new IllegalStateException("Add-On Category or Visibility mismatch. Expected: " + Category + " / " + Visibility + " | Actual: " + Actual_Category + " / " + Actual_Visibility);
			}
		}

		// Product Inventory
		Report_Listen.log_print_in_report().info("──────────────────── 📦 PRODUCT INVENTORY ────────────────────");

		System.out.println();
		System.out.println("📦 PRODUCT INVENTORY");
		System.out.println("Step " + step + ": Configuring inventory details.");

		Min_Quantity_Input.sendKeys(Minimum_Buy_Quantity);
		Max_Quantity_Input.sendKeys(Maximum_Buy_Quantity);
		Stock_Input.sendKeys(Stock_Count);

		System.out.println("Minimum Buy Quantity : " + Minimum_Buy_Quantity);
		System.out.println("Maximum Buy Quantity : " + Maximum_Buy_Quantity);
		System.out.println("Stock Count          : " + Stock_Count);

		Report_Listen.log_print_in_report().pass("Product inventory configuration entered successfully.");

		// Prescription Configuration
		if(Product_Type.equalsIgnoreCase("Prescription")){

			Report_Listen.log_print_in_report().info("──────────────────── 🩺 PRESCRIPTION CONFIGURATION ────────────────────");

			System.out.println();
			System.out.println("🩺 PRESCRIPTION CONFIGURATION");
			System.out.println("Intake Form : " + Intake_Form);

			WebElement Intake_Form_Input = p.Intake_form_field();
			Intake_Form_Input.sendKeys(Intake_Form);

			WebElement Intake_Form_list = p.Fourth_Virtual_List_holder();
			List<WebElement> Intake_Form_list_options = Intake_Form_list.findElements(By.xpath(".//*[contains(@class,'ant-select-item-option')]"));

			for(WebElement option : Intake_Form_list_options){

				String Intake_Form_Option_Text = option.getText().trim();

				if(Intake_Form_Option_Text.contains(Intake_Form)){

					rp.movetoelement(option);
					option.click();

					System.out.println("✅ Intake Form selected: " + Intake_Form);
					Report_Listen.log_print_in_report().pass("Prescription Intake Form selected: " + Intake_Form);

					break;
				}
			}

			// Renewal Form
			WebElement Renewal_Form_Input = p.renewal_teleforms();
			Renewal_Form_Input.sendKeys(Intake_Form);

			WebElement Renewal_Form_list = p.Sixth_Virtual_List_holder();
			List<WebElement> Renewal_Form_list_options = Renewal_Form_list.findElements(By.xpath(".//*[contains(@class,'ant-select-item-option')]"));

			for(WebElement option : Renewal_Form_list_options){

				String Renewal_Form_Option_Text = option.getText().trim();

				if(Renewal_Form_Option_Text.contains(Intake_Form)){

					rp.movetoelement(option);
					option.click();

					System.out.println("✅ Renewal Form selected: " + Intake_Form);
					Report_Listen.log_print_in_report().pass("Prescription Renewal Form selected: " + Intake_Form);

					break;
				}
			}

			System.out.println("✅ Prescription configuration completed successfully.");
		}

		step++;

		// Product Identifier and Condition
		Report_Listen.log_print_in_report().info("──────────────────── 🆔 PRODUCT IDENTIFICATION ────────────────────");

		System.out.println();
		System.out.println("🆔 PRODUCT IDENTIFICATION");
		System.out.println("Step " + step + ": Entering SKU and Condition Treated.");

		Default_SKU.sendKeys(Default_SKU_Identifier);

		if(Add_On_Product == false || Condition_Treated.isBlank() == false){

			WebElement Condition_treated_Input;

			if(Add_On_Product == true){
				WebElement Condition_Treated_Form = p.Form();
				Condition_treated_Input = Condition_Treated_Form.findElement(By.id("condition_treated"));
			}
			else{
				Condition_treated_Input = Inputs.get(8);
			}

			Condition_treated_Input.sendKeys(Condition_Treated);

			WebElement Condition_treated_list;

			if(Product_Type.equalsIgnoreCase("Prescription")){
				Condition_treated_list = p.Fifth_Virtual_List_holder();
			}
			else if(Add_On_Product == true){
				Condition_treated_list = rp.wait_for_presence_of_theElement(By.xpath("//*[@id='condition_treated_list']" + Add_On_Popup_XPath));
			}
			else{
				Condition_treated_list = p.Fourth_Virtual_List_holder();
			}

			List<WebElement> Condition_treated_list_options = Condition_treated_list.findElements(By.xpath(".//*[contains(@class,'ant-select-item-option')]"));

			for(WebElement option : Condition_treated_list_options){

				String Condition_Treated_Option_Text = option.getText().trim();

				if(Condition_Treated_Option_Text.contains(Condition_Treated)){

					rp.movetoelement(option);
					option.click();

					System.out.println("✅ Condition Treated selected: " + Condition_Treated);
					Report_Listen.log_print_in_report().pass("Condition Treated selected successfully: " + Condition_Treated);

					break;
				}
			}

			Report_Listen.log_print_in_report().pass("Product SKU and Condition Treated entered successfully.");
		}
		else{

			System.out.println("Condition Treated : Left blank for Add-On");
			Report_Listen.log_print_in_report().info("Condition Treated left blank for Add-On Product.");
		}

		System.out.println("Default SKU : " + Default_SKU_Identifier);

		step++;

		// Product Pricing Type
		Report_Listen.log_print_in_report().info("──────────────────── 💰 PRODUCT PRICING ────────────────────");

		System.out.println();
		System.out.println("💰 PRODUCT PRICING");
		System.out.println("Step " + step + ": Configuring Product Pricing.");
		System.out.println("Pricing Type : " + Pricing_Type);

		if(Add_On_Product == true && Pricing_Type.equalsIgnoreCase("Single Item")){

			WebElement Single_Item_Pricing_Section = p.Pricing_Section();
			List<WebElement> Single_Item_Options = Single_Item_Pricing_Section.findElements(By.xpath(".//label[.//input[@type='radio' and @value='single']]"));
			int Single_Item_Options_Count = Single_Item_Options.size();

			if(Single_Item_Options_Count>0){

				WebElement Single_Item_Option = Single_Item_Options.get(0);
				Boolean Single_Item_Option_Displayed = Single_Item_Option.isDisplayed();

				if(Single_Item_Option_Displayed == true){
					Product_Pricing_Type_Selector(Pricing_Type);
				}
			}
		}
		else{
			Product_Pricing_Type_Selector(Pricing_Type);
		}

		// Variant Based Pricing
		if(Pricing_Type.equalsIgnoreCase("Variant Based")){

			System.out.println();
			System.out.println("──────────────────── VARIANT BASED PRICING ────────────────────");

			Product_Variant_Pricing_Adder(Product_data);

			System.out.println("✅ Variant Based pricing configuration completed.");
		}
		else{

			// Single Item Pricing
			System.out.println();
			System.out.println("──────────────────── SINGLE ITEM PRICING ────────────────────");

			if(Default_Price==null || Default_Price.isEmpty()){
				throw new IllegalStateException("Default Price missing for Single Item Product: " + Product_Name);
			}

			WebElement Pricing_Section = p.Pricing_Section();

			WebElement Intro_Input = Pricing_Section.findElement(By.id("intro_price"));
			WebElement Default_Price_Input = Pricing_Section.findElement(By.id("default_price"));
			WebElement Sales_Price_Input = Pricing_Section.findElement(By.id("sale_price"));

			Intro_Input.clear();

			if(Intro_Price!=null && !Intro_Price.isEmpty()){
				Intro_Input.sendKeys(Intro_Price);
			}

			Default_Price_Input.clear();
			Default_Price_Input.sendKeys(Default_Price);

			Sales_Price_Input.clear();

			if(Sale_Price!=null && !Sale_Price.isEmpty()){
				Sales_Price_Input.sendKeys(Sale_Price);
			}

			System.out.println("Intro Price   : " + Intro_Price);
			System.out.println("Default Price : " + Default_Price);
			System.out.println("Sale Price    : " + Sale_Price);

			Report_Listen.log_print_in_report().pass("Single Item pricing details entered successfully.");

			if(Add_On_Product == false || (Sale_Price!=null && Sale_Price.isBlank() == false)){

				// Preserve Existing Sale Date Picker Flow
				Report_Listen.log_print_in_report().info("──────────────────── 📅 SALE DATE CONFIGURATION ────────────────────");

				System.out.println();
				System.out.println("📅 SALE DATE CONFIGURATION");
				System.out.println("DataProvider Start Date : " + Sale_Start_Date);
				System.out.println("DataProvider End Date   : " + Sales_End_Date);

				WebElement Sales_Start_Date_Input = Pricing_Section.findElement(By.id("sale_start_date"));

				rp.movetoelement(Sales_Start_Date_Input);
				Sales_Start_Date_Input.click();

				WebElement Today_Button = p.Today_Button_Calender("First");

				rp.movetoelement(Today_Button);
				Thread.sleep(800);
				Today_Button.click();

				WebElement Sales_End_Date_Input = Pricing_Section.findElement(By.id("sale_end_date"));

				rp.movetoelement(Sales_End_Date_Input);
				Sales_End_Date_Input.click();

				WebElement Second_Today_Button = p.Today_Button_Calender("second");

				rp.movetoelement(Second_Today_Button);
				Thread.sleep(800);
				Second_Today_Button.click();

				String Selected_Start_Date = Sales_Start_Date_Input.getAttribute("value");
				System.out.println("Selected Start Date : " + Selected_Start_Date);
				String Selected_End_Date = Sales_End_Date_Input.getAttribute("value");
				System.out.println("Selected End Date   : " + Selected_End_Date);

				Report_Listen.log_print_in_report().pass("Single Item sale dates configured using existing calendar selection.");
			}
			else{

				System.out.println("Sale Dates : Left blank for Add-On");
				Report_Listen.log_print_in_report().info("Sale dates left blank for Add-On Product.");
			}
		}

		step++;

		// Product Save
		Report_Listen.log_print_in_report().info("──────────────────── 💾 PRODUCT SAVE ────────────────────");

		System.out.println();
		System.out.println("💾 PRODUCT SAVE");
		System.out.println("Step " + step + ": Saving Product.");

		WebElement Submit_Button = p.Product_Save_Button();

		rp.movetoelement(Submit_Button);
		Submit_Button.click();

		WebElement Confirmation_Message = p.Success_Toast();
		String Confirmation_Message_Text = Confirmation_Message.getText().trim();

		System.out.println("Confirmation : " + Confirmation_Message_Text);

		Report_Listen.log_print_in_report().pass("Product saved successfully. Confirmation: " + Confirmation_Message_Text);

		rp.wait_for_invisibilty_of_theElement(Confirmation_Message);

		step++;

		// Post Save Redirection
		Report_Listen.log_print_in_report().info("──────────────────── 🔄 POST-SAVE REDIRECTION VALIDATION ────────────────────");

		System.out.println();
		System.out.println("🔄 POST-SAVE REDIRECTION VALIDATION");
		System.out.println("Step " + step + ": Verifying Product List redirection.");

		WebElement Prd_Add_Button = p.Product_Add_Button;
		Boolean Visibility_Status = rp.check_element_visibility(Prd_Add_Button, 5);

		if(Visibility_Status){

			System.out.println("✅ Product List page displayed.");
			String Landed_URL = d.getCurrentUrl();
			System.out.println("Landed URL : " + Landed_URL);

			Report_Listen.log_print_in_report().pass("Post-save redirection validation passed.");
		}
		else{

			System.out.println("⚠️ Product List redirection not detected.");
			String Landed_URL = d.getCurrentUrl();
			System.out.println("Landed URL : " + Landed_URL);
			System.out.println("Performing fallback Catalog navigation.");

			Report_Listen.log_print_in_report().warning("Post-save redirection not detected. Performing fallback Catalog navigation.");

			Side_Menu_Navigation("Catalog");
			Thread.sleep(800);
			p.Product_Add_Button();

			System.out.println("✅ Fallback Catalog navigation completed.");
		}

		// Created Product Verification
		Report_Listen.log_print_in_report().info("──────────────────── 🔍 CREATED PRODUCT LIST VERIFICATION ────────────────────");

		System.out.println();
		System.out.println("🔍 CREATED PRODUCT LIST VERIFICATION");
		System.out.println("Expected Product : " + Product_Name);

		ArrayList<WebElement> Product_Cell = search_a_product_in_list(Product_data);

		if(Product_Cell.isEmpty()){
			throw new IllegalStateException("Created Product not found in Product List: " + Product_Name);
		}

		if(Add_On_Product == true){

			WebElement First_Product_Cell = Product_Cell.get(0);
			WebElement Edit_Button = First_Product_Cell.findElement(By.xpath("./..//td[7]//a"));
			rp.movetoelement(Edit_Button);
			Edit_Button.click();

			p.Form();
			WebElement Saved_Product_Type = rp.wait_for_presence_of_theElement(By.xpath("//form//input[@id='type' and @aria-expanded='false']" + Add_On_Selected_Value_XPath));
			rp.wait_for_theElement(Saved_Product_Type);
			String Actual_Product_Type = Saved_Product_Type.getText().trim();

			System.out.println("Expected Product Type : " + Product_Type);
			System.out.println("Actual Product Type   : " + Actual_Product_Type);

			if(Product_Type.equalsIgnoreCase(Actual_Product_Type) == false){
				throw new IllegalStateException("Saved Product Type mismatch. Expected: " + Product_Type + " | Actual: " + Actual_Product_Type);
			}

			Report_Listen.log_print_in_report().pass("Saved Product Type verified successfully: " + Actual_Product_Type);

			d.navigate().to(Target_url);
			Side_Menu_Navigation("Catalog");
			p.Product_Add_Button();
		}

		System.out.println("Actual : Matching Product found");
		System.out.println("Result : PASS");

		Report_Listen.log_print_in_report().pass("Created Product verified successfully: " + Product_Name);

		System.out.println();
		System.out.println("============================================================");
		System.out.println("                  PRODUCT CREATION COMPLETED");
		System.out.println("============================================================");

		Report_Listen.log_print_in_report().pass("Product creation flow completed successfully for: " + Product_Name);
	}
	catch(Exception e){

		if(Report_Listen.log_print_in_report()!=null){
			String Report_Failure_Reason = e.getMessage();
			Report_Listen.log_print_in_report().fail("Product creation failed for '" + Product_Name + "'. Reason: " + Report_Failure_Reason);
		}

		System.out.println();
		System.out.println("❌ PRODUCT CREATION FAILED");
		System.out.println("Product : " + Product_Name);
		String Failure_Reason = e.getMessage();
		System.out.println("Reason  : " + Failure_Reason);

		throw e;
	}
}

public void Product_Pricing_Type_Selector(String Pricing_Type){

	Product_Module_Locaters p = new Product_Module_Locaters(d);
	Repeat rp = new Repeat(d);

	WebElement Pricing_Option;

	if(Pricing_Type.equalsIgnoreCase("Variant Based")){
		Pricing_Option = p.Variant_Based_Pricing();
	}
	else if(Pricing_Type.equalsIgnoreCase("Single Item")){
		Pricing_Option = p.Single_Item_Pricing();
	}
	else{
		throw new IllegalArgumentException("Unsupported Pricing Type: " + Pricing_Type);
	}

	System.out.println();
	System.out.println("---------------- PRICING TYPE SELECTION ----------------");
	System.out.println("Expected : " + Pricing_Type);

	rp.movetoelement(Pricing_Option);
	Pricing_Option.click();

	WebElement Pricing_Radio = Pricing_Option.findElement(By.xpath(".//input[@type='radio']"));

	Boolean Pricing_Radio_Selected = Pricing_Radio.isSelected();
	System.out.println("Selected : " + Pricing_Radio_Selected);

	Boolean Pricing_Radio_Selection_Check = Pricing_Radio.isSelected();

	if(Pricing_Radio_Selection_Check == false){

		System.out.println("Result : FAIL");

		Report_Listen.log_print_in_report().fail("Product Pricing Type selection failed: " + Pricing_Type);

		throw new IllegalStateException("Unable to select Product Pricing Type: " + Pricing_Type);
	}

	System.out.println("Result : PASS");

	Report_Listen.log_print_in_report().pass("Product Pricing Type selected successfully: " + Pricing_Type);
}





public void Product_Variant_Pricing_Adder(TreeMap<String,String> Product_data){

	Product_Module_Locaters p = new Product_Module_Locaters(d);
	Repeat rp = new Repeat(d);

	String Product_Name = Product_data.get("Product Name");
	String Variant_Count_Value = Product_data.get("Variant Count");
	int Variant_Count = Integer.parseInt(Variant_Count_Value);

	System.out.println("========== VARIANT BASED PRICING ==========");
	System.out.println("Product : " + Product_Name);
	System.out.println("Total Variants : " + Variant_Count);

	Report_Listen.log_print_in_report().info("Configuring " + Variant_Count + " variants for: " + Product_Name);

	String[][] Fields = {
		{"label", "Name"},
		{"description", "Description"},
		{"intro_price", "Intro Price"},
		{"default_price", "Default Price"},
		{"sale_price", "Sale Price"},
		{"sku", "SKU / Identifier"}
	};

	String[][] Dates = {
		{"sale_start_date", "Sale Start Date"},
		{"sale_end_date", "Sales End Date"}
	};

	// Variant Creation and Data Entry
	for(int n=1;n<=Variant_Count;n++){

		int Variant_Index = n-1;
		String Prefix = "Variant " + n + " ";

		if(n>1){
			List<WebElement> Add_Variant_Buttons = p.Product_Add_Variant_Buttons();
			WebElement Add_Variant = Add_Variant_Buttons.get(0);
			rp.movetoelement(Add_Variant);
			Add_Variant.click();
		}

		System.out.println();
		System.out.println("---------- VARIANT " + n + " ----------");

		// Variant Name, Description, Prices and SKU
		for(String[] Field : Fields){

			String Value = Product_data.getOrDefault(Prefix + Field[1], "");

			if(!Value.isBlank()){
				WebElement Input = p.Product_Variant_Field(Variant_Index, Field[0]);
				rp.movetoelement(Input);
				Input.clear();
				Input.sendKeys(Value);

				String Entered_Field_Value = Input.getDomProperty("value");
				System.out.println(Field[1] + " : " + Entered_Field_Value);
			}
		}

		// Variant Sale Dates
		for(String[] Date : Dates){

			String Value = Product_data.getOrDefault(Prefix + Date[1], "");

			if(!Value.isBlank()){
				WebElement Date_Field = p.Product_Variant_Field(Variant_Index, Date[0]);
				rp.movetoelement(Date_Field);
				Date_Field.click();
				Date_Field.sendKeys(Keys.chord(Keys.CONTROL, "a"));
				Date_Field.sendKeys(Value);
				Date_Field.sendKeys(Keys.ENTER);

				String Entered_Date_Value = Date_Field.getDomProperty("value");
				System.out.println(Date[1] + " : " + Entered_Date_Value);
			}
		}

		Report_Listen.log_print_in_report().info("Variant " + n + " details entered.");
	}

	// Final Variant Verification
	System.out.println();
	System.out.println("========== VARIANT VERIFICATION ==========");

	for(int n=1;n<=Variant_Count;n++){

		String Expected_Name = Product_data.get("Variant " + n + " Name");
		String Expected_Price = Product_data.get("Variant " + n + " Default Price");

		WebElement Variant_Name_Field = p.Product_Variant_Field(n-1, "label");
		String Actual_Name = Variant_Name_Field.getDomProperty("value");
		WebElement Variant_Default_Price_Field = p.Product_Variant_Field(n-1, "default_price");
		String Actual_Price = Variant_Default_Price_Field.getDomProperty("value");

		BigDecimal Expected_Price_Value = new BigDecimal(Expected_Price);
		BigDecimal Actual_Price_Value = new BigDecimal(Actual_Price.replace(",", ""));

		System.out.println("Variant " + n + " | Name: " + Actual_Name + " | Price: " + Actual_Price);

		if(!Expected_Name.equals(Actual_Name) || Expected_Price_Value.compareTo(Actual_Price_Value)!=0){
			System.out.println("Result : FAIL | Variant " + n);
			Report_Listen.log_print_in_report().fail("Variant " + n + " mismatch. Expected: " + Expected_Name + " / " + Expected_Price + " | Actual: " + Actual_Name + " / " + Actual_Price);
			throw new IllegalStateException("Variant " + n + " verification failed.");
		}

		System.out.println("Result : PASS");
		Report_Listen.log_print_in_report().pass("Variant " + n + " verified successfully.");
	}

	System.out.println("All " + Variant_Count + " variants configured successfully.");
	Report_Listen.log_print_in_report().pass("Variant Based pricing completed for: " + Product_Name);
}





@Test(dataProvider="Product_Create_Data")
public void Variant_Adder(TreeMap<String, String> Prod_name) throws Exception{
	
	
	Product_Module_Locaters p = new Product_Module_Locaters(d);
	Repeat rp = new Repeat(d);
	
	Product_Module_Accessor();
    ArrayList<WebElement> Cell= search_a_product_in_list(Prod_name);
    WebElement First_Product_Cell = Cell.get(0);
    WebElement Edit_Button= First_Product_Cell.findElement(By.xpath("./..//td[7]//button"));
    Edit_Button.click();
    WebElement Product_form = p.Form();
    WebElement price_section= p.Pricing_Section();
    rp.Scroll_to_element(price_section);
    
}



public ArrayList<WebElement> search_a_product_in_list(TreeMap<String, String> Prod_name) throws InterruptedException{

	
	
	
	String Product_Name = Prod_name.get("Product Name");
	Product_Module_Locaters p = new Product_Module_Locaters(d);
	
	Repeat rp = new Repeat(d);
    
	ArrayList<WebElement> Product_Cell= new ArrayList<WebElement>();
	
	Report_Listen.log_print_in_report().info("──────────────────── 🔍 PRODUCT SEARCH VALIDATION ────────────────────");
	Report_Listen.log_print_in_report().info("<b>Expected Product:</b> " + Product_Name);
	System.out.println("🔍 PRODUCT SEARCH VALIDATION");
	System.out.println();
	System.out.println("🔹 Expected Product: " + Product_Name);
	System.out.println();

	Report_Listen.log_print_in_report().info("<b>Action:</b> Searching for Product: " + Product_Name);
	System.out.println("🔹 Searching for Product: " + Product_Name);
	System.out.println();

	WebElement Product_Search = p.Search();
	Product_Search.clear();
	Product_Search.sendKeys(Product_Name);
	Thread.sleep(1900);

	Report_Listen.log_print_in_report().pass("✅ Product Name entered successfully in the search field: " + Product_Name);
	System.out.println("✅ Product Name entered successfully in the search field: " + Product_Name);
	System.out.println();

	List<WebElement> names = p.List_first_column_values();

	int Product_Records_Report_Count = names.size();
	Report_Listen.log_print_in_report().info("🔹 Total Product records returned after search: " + Product_Records_Report_Count);
	int Product_Records_Count = names.size();
	System.out.println("🔹 Total Product records returned after search: " + Product_Records_Count);
	System.out.println();
    
	
	for(WebElement name : names){

		String name_text = name.getText().trim();

		if(name_text.endsWith("...")) {

			rp.movetoelement(name);
			Thread.sleep(650);

			WebElement Tooltip = p.tooltip();
			name_text = Tooltip.getText().trim();
		}

		Report_Listen.log_print_in_report().info("🔹 Searched Product: " + Product_Name + " | Fetched Product: " + name_text);
		System.out.println("🔹 Searched Product: " + Product_Name);
		System.out.println("🔹 Fetched Product: " + name_text);
		System.out.println();

		if(name_text.contains(Product_Name)){

			Report_Listen.log_print_in_report().pass("✅ Product search validation passed. Searched Product: " + Product_Name + " | Fetched Product: " + name_text);
			System.out.println("✅ Product search validation passed.");
			System.out.println("✅ Searched Product: " + Product_Name);
			System.out.println("✅ Fetched Product: " + name_text);
			System.out.println();
			Product_Cell.add(name);
			break;
		}
		else{

			Report_Listen.log_print_in_report().fail("❌ Product search validation failed. Searched Product: " + Product_Name + " | Fetched Product: " + name_text);
			System.out.println("❌ Product search validation failed.");
			System.out.println("❌ Searched Product: " + Product_Name);
			System.out.println("❌ Fetched Product: " + name_text);
			System.out.println();
		}
	}
	return Product_Cell;
}



public void Negative_Validation_Check_for_Product_Add(List<WebElement> inputs, TreeMap<String,String> Category_Create_Data, TreeMap<String,String> Lab_Test_Create_Data, TreeMap<String,String> Product_data) throws InterruptedException{

	Product_Module_Locaters p = new Product_Module_Locaters(d);
	Repeat rp = new Repeat(d);

	String Product_Name = Product_data.get("Product Name");
	String Product_Type = Product_data.get("Product Type");
	String Category = Category_Create_Data.get("Category Name");
	String Visibility = Product_data.get("Visibility");
	String Intake_Form = Product_data.get("Intake Form");
	String Default_SKU_Identifier = Product_data.get("Default SKU / Identifier");
	String Condition_Treated = Product_data.get("Condition Treated");
	String Pricing_Type = Product_data.get("Pricing Type");

	// Initial Mandatory Field Validation
	System.out.println();
	System.out.println("──────────────────── NEGATIVE PRODUCT FORM VALIDATION ────────────────────");
	System.out.println("Product Name : " + Product_Name);
	System.out.println("Pricing Type : " + Pricing_Type);
	System.out.println("Action       : Submit empty Product Add form");

	Report_Listen.log_print_in_report().info("Starting negative Product Add validation for: " + Product_Name);

	WebElement Submit_Button = p.Product_Save_Button();

	rp.Scroll_to_element(Submit_Button);
	Thread.sleep(550);
	rp.movetoelement(Submit_Button);
	Submit_Button.click();
	Thread.sleep(1050);

	Inline_Error_Checker();

	System.out.println("Initial mandatory field validation completed.");
	Report_Listen.log_print_in_report().info("Initial mandatory field validation completed.");

	// Retrieve Existing Product Form Fields
	List<WebElement> Field_Inputs = inputs;

	if(Field_Inputs.isEmpty()){
		WebElement Product_Add_Form = p.Form();
		Field_Inputs = p.Product_Add_Form_Inputs(Product_Add_Form);
	}

	WebElement Product_Name_Input = Field_Inputs.get(0);
	WebElement Description_Input = p.Textarea_Description_Field();
	WebElement Product_Type_Input = Field_Inputs.get(1);
	WebElement Product_Category_Input = Field_Inputs.get(2);
	WebElement Product_Visibility_Input = Field_Inputs.get(3);
	WebElement Min_Quantity_Input = Field_Inputs.get(4);
	WebElement Max_Quantity_Input = Field_Inputs.get(5);
	WebElement Stock_Input = Field_Inputs.get(6);
	WebElement Default_SKU = Field_Inputs.get(7);
	WebElement Condition_treated_Input = Field_Inputs.get(8);
	WebElement Intro_Input = Field_Inputs.get(9);
	WebElement Sales_Price_Input = Field_Inputs.get(10);
	WebElement Default_Price_Input = Field_Inputs.get(11);
	WebElement Sales_Start_Date_Input = Field_Inputs.get(12);
	WebElement Sales_End_Date_Input = Field_Inputs.get(13);

	// Basic Product Information
	System.out.println();
	System.out.println("──────────────────── PRODUCT BASIC INFORMATION ────────────────────");

	Product_Name_Input.sendKeys(Product_Name);

	for(int n=0;n<10;n++){
		Description_Input.sendKeys(Keys.SPACE);
	}

	System.out.println("Product Name : " + Product_Name);
	System.out.println("Description  : 10 whitespace characters");

	Report_Listen.log_print_in_report().warning("Invalid Description entered: 10 whitespace characters.");

	// Product Type Selection
	Product_Type_Input.sendKeys(Product_Type);

	WebElement Product_Type_List = p.First_Virtual_List_holder();
	List<WebElement> Product_Type_Options = Product_Type_List.findElements(By.xpath(".//div[contains(@class,'ant-select-item-option')]"));

	for(WebElement Product_Type_Option : Product_Type_Options){

		String Product_Type_Option_Text = Product_Type_Option.getText().trim();

		if(Product_Type_Option_Text.equalsIgnoreCase(Product_Type)){

			rp.movetoelement(Product_Type_Option);
			Product_Type_Option.click();

			System.out.println("Product Type : " + Product_Type);
			Report_Listen.log_print_in_report().pass("Product Type selected: " + Product_Type);

			break;
		}
	}

	// Product Category Selection
	Product_Category_Input.sendKeys(Category);

	WebElement Category_List = p.Second_Virtual_List_holder();
	List<WebElement> Category_Options = Category_List.findElements(By.xpath(".//div[contains(@class,'ant-select-item-option')]"));

	for(WebElement Category_Option : Category_Options){

		String Category_Option_Text = Category_Option.getText().trim();

		if(Category_Option_Text.equalsIgnoreCase(Category)){

			rp.movetoelement(Category_Option);
			Category_Option.click();

			System.out.println("Product Category : " + Category);
			Report_Listen.log_print_in_report().pass("Product Category selected: " + Category);

			break;
		}
	}

	// Product Visibility Selection
	Product_Visibility_Input.sendKeys(Visibility);

	WebElement Visibility_List = p.Thrid_Virtual_List_holder();
	List<WebElement> Visibility_Options = Visibility_List.findElements(By.xpath(".//div[contains(@class,'ant-select-item-option')]"));

	for(WebElement Visibility_Option : Visibility_Options){

		String Visibility_Option_Text = Visibility_Option.getText().trim();

		if(Visibility_Option_Text.contains(Visibility)){

			rp.movetoelement(Visibility_Option);
			Visibility_Option.click();

			System.out.println("Product Visibility : " + Visibility);
			Report_Listen.log_print_in_report().pass("Product Visibility selected: " + Visibility);

			break;
		}
	}

	// Invalid Inventory Values
	System.out.println();
	System.out.println("──────────────────── INVALID INVENTORY VALIDATION ────────────────────");

	Min_Quantity_Input.sendKeys(Product_Name);
	Max_Quantity_Input.sendKeys(Category);
	Stock_Input.sendKeys(Visibility);

	System.out.println("Minimum Buy Quantity : " + Product_Name);
	System.out.println("Maximum Buy Quantity : " + Category);
	System.out.println("Stock Count          : " + Visibility);

	Report_Listen.log_print_in_report().warning("Invalid inventory values entered for negative validation.");

	// Prescription Intake Form
	if(Product_Type.equalsIgnoreCase("Prescription")){

		System.out.println();
		System.out.println("──────────────────── PRESCRIPTION CONFIGURATION ────────────────────");

		WebElement Intake_Form_Input = p.Intake_form_field();
		Intake_Form_Input.sendKeys(Intake_Form);

		System.out.println("Intake Form Input : " + Intake_Form);
		Report_Listen.log_print_in_report().info("Prescription Intake Form text entered: " + Intake_Form);
	}

	// SKU and Condition Treated
	System.out.println();
	System.out.println("──────────────────── PRODUCT IDENTIFIER & CONDITION ────────────────────");

	Default_SKU.sendKeys(Default_SKU_Identifier);
	Condition_treated_Input.sendKeys(Condition_Treated);

	WebElement Condition_List = p.Fourth_Virtual_List_holder();
	List<WebElement> Condition_Options = Condition_List.findElements(By.xpath(".//div[contains(@class,'ant-select-item-option')]"));

	for(WebElement Condition_Option : Condition_Options){

		String Condition_Option_Text = Condition_Option.getText().trim();

		if(Condition_Option_Text.equalsIgnoreCase(Condition_Treated)){

			rp.movetoelement(Condition_Option);
			Condition_Option.click();

			System.out.println("Condition Treated : " + Condition_Treated);
			Report_Listen.log_print_in_report().pass("Condition Treated selected: " + Condition_Treated);

			break;
		}
	}

	System.out.println("Default SKU : " + Default_SKU_Identifier);

	// Invalid Pricing Values
	System.out.println();
	System.out.println("──────────────────── INVALID PRICING VALIDATION ────────────────────");

	Intro_Input.sendKeys(Condition_Treated);
	Default_Price_Input.sendKeys(Condition_Treated);
	Sales_Price_Input.sendKeys(Condition_Treated);

	System.out.println("Intro Price   : " + Condition_Treated);
	System.out.println("Default Price : " + Condition_Treated);
	System.out.println("Sale Price    : " + Condition_Treated);

	Report_Listen.log_print_in_report().warning("Invalid pricing values entered for negative validation.");

	// Submit Invalid Form
	System.out.println();
	System.out.println("──────────────────── INVALID FORM SUBMISSION ────────────────────");

	rp.Scroll_to_element(Submit_Button);
	Thread.sleep(550);
	rp.movetoelement(Submit_Button);
	Submit_Button.click();

	WebElement Confirmation_Message = p.Success_Toast;
	Boolean Success_Displayed = rp.check_element_visibility(Confirmation_Message, 3);

	TreeMap<String,String> Inline_Error_Data = Inline_Error_Checker();

	System.out.println("Success Message Displayed : " + Success_Displayed);
	int Inline_Errors_Count = Inline_Error_Data.size();
	System.out.println("Inline Errors Found       : " + Inline_Errors_Count);

	if(!Success_Displayed && !Inline_Error_Data.isEmpty()){

		System.out.println("Expected : Invalid Product data rejected");
		System.out.println("Actual   : Product form remained open with inline errors");
		System.out.println("Result   : PASS");

		Report_Listen.log_print_in_report().pass("Negative Product Add validation passed for: " + Product_Name);

		for(Map.Entry<String,String> Error_Data : Inline_Error_Data.entrySet()){

			String Field_Name = Error_Data.getKey();
			String Error_Message = Error_Data.getValue();

			System.out.println("Field : " + Field_Name + " | Error : " + Error_Message);
			Report_Listen.log_print_in_report().info("Field: " + Field_Name + " | Inline Error: " + Error_Message);
		}

		// Reset Form Fields Before Normal Product Creation
		System.out.println();
		System.out.println("──────────────────── RESET PRODUCT FORM ────────────────────");

		WebElement Top_Of_Product_Form = p.Top_of_Product_form();
		rp.Scroll_to_element(Top_Of_Product_Form);
		Thread.sleep(800);

		// Product Name Reset - Keyboard Events for React Controlled Input
		WebElement Product_Name_Reset = d.findElement(By.id("name"));

		rp.movetoelement(Product_Name_Reset);
		Product_Name_Reset.click();
		Product_Name_Reset.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		Product_Name_Reset.sendKeys(Keys.BACK_SPACE);
		Product_Name_Reset.sendKeys(Keys.TAB);

		// Reset Remaining Product Fields
		Description_Input.clear();
		Product_Type_Input.clear();
		Product_Category_Input.clear();
		Product_Visibility_Input.clear();
		Min_Quantity_Input.clear();
		Max_Quantity_Input.clear();
		Stock_Input.clear();
		Default_SKU.clear();
		Condition_treated_Input.clear();

		rp.Scroll_to_element(Intro_Input);
		Thread.sleep(800);

		Intro_Input.clear();
		Default_Price_Input.clear();
		Sales_Price_Input.clear();
		Sales_Start_Date_Input.clear();
		Sales_End_Date_Input.clear();

		// Verify Name Remains Empty After Other Fields Are Reset
		WebElement Product_Name_Field_After_Reset = d.findElement(By.id("name"));
		String Actual_Name_After_Reset = Product_Name_Field_After_Reset.getDomProperty("value");

		System.out.println();
		System.out.println("---------------- PRODUCT NAME RESET VERIFICATION ----------------");
		System.out.println("Expected : Empty Product Name");
		System.out.println("Actual   : " + Actual_Name_After_Reset);

		if(!Actual_Name_After_Reset.isEmpty()){

			System.out.println("Result : FAIL");
			System.out.println("Reason : Previous Product Name was restored after form reset");

			Report_Listen.log_print_in_report().fail("Product Name reset failed. Existing value: " + Actual_Name_After_Reset);

			throw new IllegalStateException("Product Name was not cleared before positive Product creation.");
		}

		System.out.println("Result : PASS");
		System.out.println("Product form input reset completed.");

		Report_Listen.log_print_in_report().pass("Negative validation completed and Product Name reset verified successfully.");
	}
	else{

		System.out.println("Result : FAIL");
		System.out.println("Reason : Invalid form submission was not rejected with visible validation errors");

		Report_Listen.log_print_in_report().fail("Negative validation failed for: " + Product_Name);

		throw new IllegalStateException("Negative Product Add validation failed for: " + Product_Name);
	}
}




public TreeMap<String,String> Inline_Error_Checker(){

	Product_Module_Locaters p = new Product_Module_Locaters(d);
	TreeMap<String,String> Inline_Error_Data = new TreeMap<String,String>();

	List<WebElement> Required_Fields = p.Required_fields();
	List<WebElement> Inline_Errors = p.InLine_Error_Messages();

	System.out.println();
	System.out.println("========== INLINE ERROR VALIDATION STARTED ==========");
	int Required_Fields_Count = Required_Fields.size();
	System.out.println("Required Fields Found : " + Required_Fields_Count);
	int Inline_Errors_Count = Inline_Errors.size();
	System.out.println("Inline Errors Found   : " + Inline_Errors_Count);

	int Required_Fields_Report_Count = Required_Fields.size();
	int Inline_Errors_Report_Count = Inline_Errors.size();
	Report_Listen.log_print_in_report().info("Required Fields: " + Required_Fields_Report_Count + " | Inline Errors: " + Inline_Errors_Report_Count);

	int Error_Number = 0;

	for(WebElement Inline_Error : Inline_Errors){

		Boolean Inline_Error_Displayed = Inline_Error.isDisplayed();

		if(Inline_Error_Displayed == true){

			String Error_Message = Inline_Error.getText().trim();

			if(!Error_Message.isEmpty()){

				Error_Number++;

				String Field_Name = Error_Message.replaceFirst("(?i)\\s+is required\\.?$", "").trim();

				if(Field_Name.equals(Error_Message)){
					Field_Name = "Inline Error " + Error_Number;
				}

				Inline_Error_Data.put(Field_Name, Error_Message);

				System.out.println("Error " + Error_Number + " | Field: " + Field_Name + " | Message: " + Error_Message);

				Report_Listen.log_print_in_report().info("Field: " + Field_Name + " | Inline Error: " + Error_Message);
			}
		}
	}

	System.out.println("Total Visible Errors : " + Error_Number);
	System.out.println("========== INLINE ERROR VALIDATION COMPLETED ==========");

	return Inline_Error_Data;
}




@Test(dataProvider="Product_Create_Data")
public void Product_Delete(TreeMap<String, String> Product_data) throws Exception {

	String Product_Name = Product_data.get("Product Name");

	Product_Module_Locaters p = new Product_Module_Locaters(d);

	try {

		Report_Listen.log_print_in_report().info("──────────────────── 🗑️ PRODUCT DELETION ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Scenario:</b> Search and delete a Product from the Product Module.");
		Report_Listen.log_print_in_report().info("<b>Input:</b> Product Name = " + Product_Name);
		Report_Listen.log_print_in_report().info("<b>Expected:</b> Matching Product should be located and deleted successfully.");

		System.out.println("🗑️ PRODUCT DELETION");
		System.out.println();
		System.out.println("🔹 Product Name: " + Product_Name);
		System.out.println();

		Report_Listen.log_print_in_report().info("──────────────────── 📦 PRODUCT MODULE ACCESS ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Action:</b> Access the Product Module before searching for the Product.");

		System.out.println("📦 PRODUCT MODULE ACCESS");
		System.out.println();
		System.out.println("🔹 Accessing Product Module.");
		System.out.println();

		Product_Module_Accessor();

		Report_Listen.log_print_in_report().pass("✅ Product Module accessed successfully.");
		System.out.println("✅ Product Module accessed successfully.");
		System.out.println();

		Report_Listen.log_print_in_report().info("──────────────────── 🔎 PRODUCT SEARCH ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Action:</b> Search for Product = " + Product_Name);

		System.out.println("🔎 PRODUCT SEARCH");
		System.out.println();
		System.out.println("🔹 Searching for Product: " + Product_Name);
		System.out.println();

		WebElement Product_Search = p.Search();
		Product_Search.sendKeys(Product_Name);

		Thread.sleep(1800);

		Report_Listen.log_print_in_report().pass("✅ Product search completed successfully.");
		System.out.println("✅ Product search completed successfully.");
		System.out.println();

		Report_Listen.log_print_in_report().info("──────────────────── 🗑️ DELETE PRODUCT ACTION ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Action:</b> Open the Product action menu and select Delete.");

		System.out.println("🗑️ DELETE PRODUCT ACTION");
		System.out.println();
		System.out.println("🔹 Selecting Delete from the Product action menu.");
		System.out.println();
		
		List<WebElement> ThreeDot_Buttons = p.Threedot_Button_in_list();

		Three_Dot_Menu_Option_Selector(ThreeDot_Buttons,"Delete");

		Report_Listen.log_print_in_report().pass("✅ Product deletion flow completed successfully for: " + Product_Name);
		System.out.println("✅ Product deletion flow completed successfully for: " + Product_Name);
		System.out.println();

	} catch(Exception e) {

		if(Report_Listen.log_print_in_report() != null) Report_Listen.log_print_in_report().fail("❌ Product deletion failed for '" + Product_Name + "'. Failure reason: " + e.getMessage());

		System.out.println("❌ Product deletion failed for: " + Product_Name);
		System.out.println();

		String Failure_Reason = e.getMessage();
		System.out.println("❌ Failure reason: " + Failure_Reason);
		System.out.println();

		throw e;
	}
}


public void Three_Dot_Menu_Option_Selector(List<WebElement> Number_of_Button,String Option) throws Exception {

	Product_Module_Locaters p = new Product_Module_Locaters(d);

	String Option_to_be_selected = Option.trim();

	try {

		Report_Listen.log_print_in_report().info("──────────────────── ⋮ ACTION MENU SELECTION ────────────────────");
		Report_Listen.log_print_in_report().info("<b>Action:</b> Open the three-dot action menu and select '" + Option_to_be_selected + "'.");

		System.out.println("⋮ ACTION MENU SELECTION");
		System.out.println();
		System.out.println("🔹 Opening three-dot menu and searching for option: " + Option_to_be_selected);
		System.out.println();

		List<WebElement> ThreeDot_Buttons = Number_of_Button;
        Main_loop:
		for(WebElement ThreeDot_Button : ThreeDot_Buttons) {

			WebElement Button = ThreeDot_Button;
			Button.click();

			WebElement Option_List = p.List_Dropdown_Menu();
			List<WebElement> Options = Option_List.findElements(By.xpath(".//li"));

			for(WebElement Option_Element : Options) {

				String Option_Text = Option_Element.getText().trim();

				if(Option_Text.equalsIgnoreCase(Option_to_be_selected)) {

					Report_Listen.log_print_in_report().info("<b>Action:</b> Select menu option = " + Option_to_be_selected);
					System.out.println("🔹 Selecting menu option: " + Option_to_be_selected);
					System.out.println();

					Option_Element.click();

					Report_Listen.log_print_in_report().pass("✅ " + Option_to_be_selected + " option selected successfully.");
					System.out.println("✅ " + Option_to_be_selected + " option selected successfully.");
					System.out.println();

					Report_Listen.log_print_in_report().info("──────────────────── ⚠️ ACTION CONFIRMATION ────────────────────");
					Report_Listen.log_print_in_report().info("<b>Action:</b> Confirm the '" + Option_to_be_selected + "' operation from the confirmation popup.");

					System.out.println("⚠️ ACTION CONFIRMATION");
					System.out.println();
					System.out.println("🔹 Confirming " + Option_to_be_selected + " operation.");
					System.out.println();

					WebElement Popup_Delete_button = p.Red_color_Button();
					Popup_Delete_button.click();

					Thread.sleep(800);

					Report_Listen.log_print_in_report().info("──────────────────── ✅ ACTION RESULT VERIFICATION ────────────────────");
					Report_Listen.log_print_in_report().info("<b>Action:</b> Capture and verify the success confirmation message.");

					System.out.println("✅ ACTION RESULT VERIFICATION");
					System.out.println();
					System.out.println("🔹 Verifying success confirmation message.");
					System.out.println();

					WebElement Confirmation_Message = p.Success_Toast();
					String Confirmation_Message_Text = Confirmation_Message.getText().trim();

					Report_Listen.log_print_in_report().pass("✅ Confirmation Message: " + Confirmation_Message_Text);
					System.out.println("✅ Confirmation message displayed: " + Confirmation_Message_Text);
					System.out.println();

					break Main_loop;
				}
			}
		}

	} catch(Exception e) {

		if(Report_Listen.log_print_in_report() != null) Report_Listen.log_print_in_report().fail("❌ Three-dot menu option selection failed for '" + Option_to_be_selected + "'. Failure reason: " + e.getMessage());

		System.out.println("❌ Three-dot menu option selection failed for: " + Option_to_be_selected);
		System.out.println();

		String Failure_Reason = e.getMessage();
		System.out.println("❌ Failure reason: " + Failure_Reason);
		System.out.println();

		throw e;
	}
}






	
}

package Store;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import AsterMD.Project.AsterMD.Channels_Module;
import AsterMD.Project.AsterMD.Data_Reader;
import AsterMD.Project.AsterMD.Patient_Module;
import AsterMD.Project.AsterMD.Treatment_Module;
import Listerners.Report_Listen;
import Locaters.Side_menu_locaters;
import Locaters.StoreFront_Locaters;
import Patient_Portal.Pateint_Portal;
import Repeatative_codes.Repeat;

public class Frontend_Store_Front extends Patient_Module {

	public void Store_Front_lander() throws IOException {

		StoreFront_Locaters p = new StoreFront_Locaters(d);
		Data_Reader f = new Data_Reader();

		String url = f.Data_Fetcher("Store_Front_URL");

		d.navigate().to(url);

		p.Landed_in_Store_Front_page();

		System.out.println();
		System.out.println("Store Front");}

	
	
	
    
    @DataProvider
    public Object[][] Storefront_Patient_Details_Data(){

	TreeMap<String,String> Shared_Patient_Data = new TreeMap<String,String>();
	Shared_Patient_Data.put("Delivery Country", "United States");
	Shared_Patient_Data.put("Card Number", "1444444444444440");
	Shared_Patient_Data.put("Expiry Date", "12/29");
	Shared_Patient_Data.put("Security Code", "123");
	Shared_Patient_Data.put("Patient Password", "Password@123");
	Shared_Patient_Data.put("Weight Loss Goal", "21-50 lbs");
	Shared_Patient_Data.put("Biological Sex at Birth", "Female");
	Shared_Patient_Data.put("ID Verification Type", "SSN and Image");

	TreeMap<String,String> Boston_Patient_Data = new TreeMap<String,String>(Shared_Patient_Data);
	Boston_Patient_Data.put("State", "Massachusetts");
	Boston_Patient_Data.put("Residential State", "MA");
	Boston_Patient_Data.put("Current Location State", "MA");
	Boston_Patient_Data.put("Unit System", "Imperial (lbs/inches)");
	Boston_Patient_Data.put("City", "Boston");
	Boston_Patient_Data.put("Delivery State", "Massachusetts");
	Boston_Patient_Data.put("Zipcode", "02108");
	Boston_Patient_Data.put("ZIP Code", "02108");
	Boston_Patient_Data.put("SSN", "1234");

	TreeMap<String,String> Patient_1 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_1.put("First Name", "Brigitte");
	Patient_1.put("Last Name", "Ashdown");
	Patient_1.put("Email", "brigitte.ayan01@yopmail.com");
	Patient_1.put("Phone", "2065550311");
	Patient_1.put("Date of Birth", "06/12/1992");
	Patient_1.put("Biological Sex at Birth", "Female");
	Patient_1.put("State", "Washington");
	Patient_1.put("Residential State", "WA");
	Patient_1.put("Current Location State", "WA");
	Patient_1.put("Unit System", "Imperial (lbs/inches)");
	Patient_1.put("Height", "65");
	Patient_1.put("Weight", "143");
	Patient_1.put("Address", "1401 QA Stewart Street");
	Patient_1.put("City", "Seattle");
	Patient_1.put("Delivery State", "Washington");
	Patient_1.put("Zipcode", "98101");
	Patient_1.put("ZIP Code", "98101");
	Patient_1.put("Cardholder Name", "Brigitte Ashdown");
	Patient_1.put("Doctor Name", "Dr. Jennifer Alvarez");
	Patient_1.put("SSN", "1234");
	Patient_1.put("ID Verification Image", "ID_Verification_data01.png");

	TreeMap<String,String> Patient_2 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_2.put("First Name", "Ambrose");
	Patient_2.put("Last Name", "Beckwith");
	Patient_2.put("Email", "ambrose.ayan02@yopmail.com");
	Patient_2.put("Phone", "3125550312");
	Patient_2.put("Date of Birth", "04/19/1995");
	Patient_2.put("Biological Sex at Birth", "Male");
	Patient_2.put("State", "Illinois");
	Patient_2.put("Residential State", "IL");
	Patient_2.put("Current Location State", "IL");
	Patient_2.put("Unit System", "Imperial (lbs/inches)");
	Patient_2.put("Height", "66");
	Patient_2.put("Weight", "151");
	Patient_2.put("Address", "1402 QA State Street");
	Patient_2.put("City", "Chicago");
	Patient_2.put("Delivery State", "Illinois");
	Patient_2.put("Zipcode", "60601");
	Patient_2.put("ZIP Code", "60601");
	Patient_2.put("Cardholder Name", "Ambrose Beckwith");
	Patient_2.put("Doctor Name", "Dr. Craig Campbell");
	Patient_2.put("SSN", "1234");
	Patient_2.put("ID Verification Image", "ID_Verification_data16.png");

	TreeMap<String,String> Patient_3 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_3.put("First Name", "Sabrina");
	Patient_3.put("Last Name", "Burrows");
	Patient_3.put("Email", "sabrina.ayan03@yopmail.com");
	Patient_3.put("Phone", "3035550313");
	Patient_3.put("Date of Birth", "10/22/1988");
	Patient_3.put("Biological Sex at Birth", "Female");
	Patient_3.put("State", "Colorado");
	Patient_3.put("Residential State", "CO");
	Patient_3.put("Current Location State", "CO");
	Patient_3.put("Unit System", "Imperial (lbs/inches)");
	Patient_3.put("Height", "67");
	Patient_3.put("Weight", "149");
	Patient_3.put("Address", "1403 QA Champa Street");
	Patient_3.put("City", "Denver");
	Patient_3.put("Delivery State", "Colorado");
	Patient_3.put("Zipcode", "80202");
	Patient_3.put("ZIP Code", "80202");
	Patient_3.put("Cardholder Name", "Sabrina Burrows");
	Patient_3.put("Doctor Name", "Dr. Geneva Carroll");
	Patient_3.put("SSN", "1234");
	Patient_3.put("ID Verification Image", "ID_Verification_data02.png");

	TreeMap<String,String> Patient_4 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_4.put("First Name", "Anselm");
	Patient_4.put("Last Name", "Carlisle");
	Patient_4.put("Email", "anselm.ayan04@yopmail.com");
	Patient_4.put("Phone", "6025550314");
	Patient_4.put("Date of Birth", "03/17/1991");
	Patient_4.put("Biological Sex at Birth", "Male");
	Patient_4.put("State", "Arizona");
	Patient_4.put("Residential State", "AZ");
	Patient_4.put("Current Location State", "AZ");
	Patient_4.put("Unit System", "Imperial (lbs/inches)");
	Patient_4.put("Height", "64");
	Patient_4.put("Weight", "139");
	Patient_4.put("Address", "1404 QA Van Buren Street");
	Patient_4.put("City", "Phoenix");
	Patient_4.put("Delivery State", "Arizona");
	Patient_4.put("Zipcode", "85004");
	Patient_4.put("ZIP Code", "85004");
	Patient_4.put("Cardholder Name", "Anselm Carlisle");
	Patient_4.put("Doctor Name", "Dr. Gary Cunningham");
	Patient_4.put("SSN", "1234");
	Patient_4.put("ID Verification Image", "ID_Verification_data18.png");

	TreeMap<String,String> Patient_5 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_5.put("First Name", "Orla");
	Patient_5.put("Last Name", "Caulfield");
	Patient_5.put("Email", "orla.ayan05@yopmail.com");
	Patient_5.put("Phone", "5035550315");
	Patient_5.put("Date of Birth", "12/08/1993");
	Patient_5.put("Biological Sex at Birth", "Female");
	Patient_5.put("State", "Oregon");
	Patient_5.put("Residential State", "OR");
	Patient_5.put("Current Location State", "OR");
	Patient_5.put("Unit System", "Imperial (lbs/inches)");
	Patient_5.put("Height", "65");
	Patient_5.put("Weight", "146");
	Patient_5.put("Address", "1405 QA Alder Street");
	Patient_5.put("City", "Portland");
	Patient_5.put("Delivery State", "Oregon");
	Patient_5.put("Zipcode", "97204");
	Patient_5.put("ZIP Code", "97204");
	Patient_5.put("Cardholder Name", "Orla Caulfield");
	Patient_5.put("Doctor Name", "Dr. Homer Diaz");
	Patient_5.put("SSN", "1234");
	Patient_5.put("ID Verification Image", "ID_Verification_data03.png");

	TreeMap<String,String> Patient_6 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_6.put("First Name", "Bartholomew");
	Patient_6.put("Last Name", "Chalmers");
	Patient_6.put("Email", "bartholomew.ayan06@yopmail.com");
	Patient_6.put("Phone", "6195550316");
	Patient_6.put("Date of Birth", "07/24/1990");
	Patient_6.put("Biological Sex at Birth", "Male");
	Patient_6.put("State", "California");
	Patient_6.put("Residential State", "CA");
	Patient_6.put("Current Location State", "CA");
	Patient_6.put("Unit System", "Imperial (lbs/inches)");
	Patient_6.put("Height", "66");
	Patient_6.put("Weight", "155");
	Patient_6.put("Address", "1406 QA India Street");
	Patient_6.put("City", "San Diego");
	Patient_6.put("Delivery State", "California");
	Patient_6.put("Zipcode", "92101");
	Patient_6.put("ZIP Code", "92101");
	Patient_6.put("Cardholder Name", "Bartholomew Chalmers");
	Patient_6.put("Doctor Name", "Dr. Jessica Garcia");
	Patient_6.put("SSN", "1234");
	Patient_6.put("ID Verification Image", "ID_Verification_data19.png");

	TreeMap<String,String> Patient_7 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_7.put("First Name", "Allegra");
	Patient_7.put("Last Name", "Copeland");
	Patient_7.put("Email", "allegra.ayan07@yopmail.com");
	Patient_7.put("Phone", "8135550317");
	Patient_7.put("Date of Birth", "02/11/1996");
	Patient_7.put("Biological Sex at Birth", "Female");
	Patient_7.put("State", "Florida");
	Patient_7.put("Residential State", "FL");
	Patient_7.put("Current Location State", "FL");
	Patient_7.put("Unit System", "Imperial (lbs/inches)");
	Patient_7.put("Height", "68");
	Patient_7.put("Weight", "158");
	Patient_7.put("Address", "1407 QA Tampa Street");
	Patient_7.put("City", "Tampa");
	Patient_7.put("Delivery State", "Florida");
	Patient_7.put("Zipcode", "33602");
	Patient_7.put("ZIP Code", "33602");
	Patient_7.put("Cardholder Name", "Allegra Copeland");
	Patient_7.put("Doctor Name", "Dr. Mildred Gonzalez");
	Patient_7.put("SSN", "1234");
	Patient_7.put("ID Verification Image", "ID_Verification_data04.png");

	TreeMap<String,String> Patient_8 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_8.put("First Name", "Rubensz");
	Patient_8.put("Last Name", "Cotterill");
	Patient_8.put("Email", "cyril.ayan08@yopmail.com");
	Patient_8.put("Phone", "2125550318");
	Patient_8.put("Date of Birth", "01/19/1990");
	Patient_8.put("Biological Sex at Birth", "Male");
	Patient_8.put("State", "New York");
	Patient_8.put("Residential State", "NY");
	Patient_8.put("Current Location State", "NY");
	Patient_8.put("Unit System", "Imperial (lbs/inches)");
	Patient_8.put("Height", "65");
	Patient_8.put("Weight", "144");
	Patient_8.put("Address", "1408 QA Lafayette Street");
	Patient_8.put("City", "New York");
	Patient_8.put("Delivery State", "New York");
	Patient_8.put("Zipcode", "10001");
	Patient_8.put("ZIP Code", "10001");
	Patient_8.put("Cardholder Name", "Cyril Cotterill");
	Patient_8.put("Doctor Name", "Dr. Rufus Jenkins");
	Patient_8.put("SSN", "1234");
	Patient_8.put("ID Verification Image", "ID_Verification_data16.png");

	TreeMap<String,String> Patient_9 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_9.put("First Name", "Alma");
	Patient_9.put("Last Name", "Danvers");
	Patient_9.put("Email", "alma.ayan09@yopmail.com");
	Patient_9.put("Phone", "5125550319");
	Patient_9.put("Date of Birth", "11/14/1994");
	Patient_9.put("Biological Sex at Birth", "Female");
	Patient_9.put("State", "Texas");
	Patient_9.put("Residential State", "TX");
	Patient_9.put("Current Location State", "TX");
	Patient_9.put("Unit System", "Imperial (lbs/inches)");
	Patient_9.put("Height", "67");
	Patient_9.put("Weight", "152");
	Patient_9.put("Address", "1409 QA Lavaca Street");
	Patient_9.put("City", "Austin");
	Patient_9.put("Delivery State", "Texas");
	Patient_9.put("Zipcode", "78701");
	Patient_9.put("ZIP Code", "78701");
	Patient_9.put("Cardholder Name", "Alma Danvers");
	Patient_9.put("Doctor Name", "Dr. Sherman Jordan");
	Patient_9.put("SSN", "1234");
	Patient_9.put("ID Verification Image", "ID_Verification_data05.png");

	TreeMap<String,String> Patient_10 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_10.put("First Name", "Dexter");
	Patient_10.put("Last Name", "Dowling");
	Patient_10.put("Email", "dexter.ayan10@yopmail.com");
	Patient_10.put("Phone", "6175550320");
	Patient_10.put("Date of Birth", "05/05/1989");
	Patient_10.put("Biological Sex at Birth", "Male");
	Patient_10.put("State", "Massachusetts");
	Patient_10.put("Residential State", "MA");
	Patient_10.put("Current Location State", "MA");
	Patient_10.put("Unit System", "Imperial (lbs/inches)");
	Patient_10.put("Height", "66");
	Patient_10.put("Weight", "148");
	Patient_10.put("Address", "1410 QA Hanover Street");
	Patient_10.put("City", "Boston");
	Patient_10.put("Delivery State", "Massachusetts");
	Patient_10.put("Zipcode", "02108");
	Patient_10.put("ZIP Code", "02108");
	Patient_10.put("Cardholder Name", "Dexter Dowling");
	Patient_10.put("Doctor Name", "Dr. Linda Kelly");
	Patient_10.put("SSN", "1234");
	Patient_10.put("ID Verification Image", "ID_Verification_data18.png");

	TreeMap<String,String> Patient_11 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_11.put("First Name", "Heidi");
	Patient_11.put("Last Name", "Eversley");
	Patient_11.put("Email", "heidi.ayan11@yopmail.com");
	Patient_11.put("Phone", "6125550321");
	Patient_11.put("Date of Birth", "09/02/1995");
	Patient_11.put("Biological Sex at Birth", "Female");
	Patient_11.put("State", "Minnesota");
	Patient_11.put("Residential State", "MN");
	Patient_11.put("Current Location State", "MN");
	Patient_11.put("Unit System", "Imperial (lbs/inches)");
	Patient_11.put("Height", "64");
	Patient_11.put("Weight", "137");
	Patient_11.put("Address", "1411 QA Washington Avenue");
	Patient_11.put("City", "Minneapolis");
	Patient_11.put("Delivery State", "Minnesota");
	Patient_11.put("Zipcode", "55401");
	Patient_11.put("ZIP Code", "55401");
	Patient_11.put("Cardholder Name", "Heidi Eversley");
	Patient_11.put("Doctor Name", "Dr. Sylvester Mason");
	Patient_11.put("SSN", "1234");
	Patient_11.put("ID Verification Image", "ID_Verification_data06.png");

	TreeMap<String,String> Patient_12 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_12.put("First Name", "Edmund");
	Patient_12.put("Last Name", "Faraday");
	Patient_12.put("Email", "edmund.ayan12@yopmail.com");
	Patient_12.put("Phone", "4045550322");
	Patient_12.put("Date of Birth", "08/18/1992");
	Patient_12.put("Biological Sex at Birth", "Male");
	Patient_12.put("State", "Georgia");
	Patient_12.put("Residential State", "GA");
	Patient_12.put("Current Location State", "GA");
	Patient_12.put("Unit System", "Imperial (lbs/inches)");
	Patient_12.put("Height", "68");
	Patient_12.put("Weight", "161");
	Patient_12.put("Address", "1412 QA Marietta Street");
	Patient_12.put("City", "Atlanta");
	Patient_12.put("Delivery State", "Georgia");
	Patient_12.put("Zipcode", "30303");
	Patient_12.put("ZIP Code", "30303");
	Patient_12.put("Cardholder Name", "Edmund Faraday");
	Patient_12.put("Doctor Name", "Dr. Thelma Mendoza");
	Patient_12.put("SSN", "1234");
	Patient_12.put("ID Verification Image", "ID_Verification_data19.png");

	TreeMap<String,String> Patient_13 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_13.put("First Name", "Judith");
	Patient_13.put("Last Name", "Fenimore");
	Patient_13.put("Email", "judith.ayan13@yopmail.com");
	Patient_13.put("Phone", "7045550323");
	Patient_13.put("Date of Birth", "04/29/1987");
	Patient_13.put("Biological Sex at Birth", "Female");
	Patient_13.put("State", "North Carolina");
	Patient_13.put("Residential State", "NC");
	Patient_13.put("Current Location State", "NC");
	Patient_13.put("Unit System", "Imperial (lbs/inches)");
	Patient_13.put("Height", "65");
	Patient_13.put("Weight", "150");
	Patient_13.put("Address", "1413 QA College Street");
	Patient_13.put("City", "Charlotte");
	Patient_13.put("Delivery State", "North Carolina");
	Patient_13.put("Zipcode", "28202");
	Patient_13.put("ZIP Code", "28202");
	Patient_13.put("Cardholder Name", "Judith Fenimore");
	Patient_13.put("Doctor Name", "Dr. Winston Morgan");
	Patient_13.put("SSN", "1234");
	Patient_13.put("ID Verification Image", "ID_Verification_data07.png");

	TreeMap<String,String> Patient_14 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_14.put("First Name", "Ferdinand");
	Patient_14.put("Last Name", "Gascoigne");
	Patient_14.put("Email", "ferdinand.ayan14@yopmail.com");
	Patient_14.put("Phone", "6145550324");
	Patient_14.put("Date of Birth", "12/03/1996");
	Patient_14.put("Biological Sex at Birth", "Male");
	Patient_14.put("State", "Ohio");
	Patient_14.put("Residential State", "OH");
	Patient_14.put("Current Location State", "OH");
	Patient_14.put("Unit System", "Imperial (lbs/inches)");
	Patient_14.put("Height", "66");
	Patient_14.put("Weight", "142");
	Patient_14.put("Address", "1414 QA Long Street");
	Patient_14.put("City", "Columbus");
	Patient_14.put("Delivery State", "Ohio");
	Patient_14.put("Zipcode", "43215");
	Patient_14.put("ZIP Code", "43215");
	Patient_14.put("Cardholder Name", "Ferdinand Gascoigne");
	Patient_14.put("Doctor Name", "Dr. Abner Ortiz");
	Patient_14.put("SSN", "1234");
	Patient_14.put("ID Verification Image", "ID_Verification_data16.png");

	TreeMap<String,String> Patient_15 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_15.put("First Name", "Lorna");
	Patient_15.put("Last Name", "Goldsworthy");
	Patient_15.put("Email", "lorna.ayan15@yopmail.com");
	Patient_15.put("Phone", "2155550325");
	Patient_15.put("Date of Birth", "07/09/1991");
	Patient_15.put("Biological Sex at Birth", "Female");
	Patient_15.put("State", "Pennsylvania");
	Patient_15.put("Residential State", "PA");
	Patient_15.put("Current Location State", "PA");
	Patient_15.put("Unit System", "Imperial (lbs/inches)");
	Patient_15.put("Height", "65");
	Patient_15.put("Weight", "147");
	Patient_15.put("Address", "1415 QA Arch Street");
	Patient_15.put("City", "Philadelphia");
	Patient_15.put("Delivery State", "Pennsylvania");
	Patient_15.put("Zipcode", "19103");
	Patient_15.put("ZIP Code", "19103");
	Patient_15.put("Cardholder Name", "Lorna Goldsworthy");
	Patient_15.put("Doctor Name", "Dr. Barbara Perry");
	Patient_15.put("SSN", "1234");
	Patient_15.put("ID Verification Image", "ID_Verification_data08.png");

	TreeMap<String,String> Patient_16 = new TreeMap<String,String>(Boston_Patient_Data);
	Patient_16.put("First Name", "Gideon");
	Patient_16.put("Last Name", "Greenhalgh");
	Patient_16.put("Email", "gideon.ayan16@yopmail.com");
	Patient_16.put("Phone", "6175550326");
	Patient_16.put("Date of Birth", "02/24/1993");
	Patient_16.put("Biological Sex at Birth", "Male");
	Patient_16.put("Height", "65");
	Patient_16.put("Weight", "143");
	Patient_16.put("Address", "1416 QA Arlington Street");
	Patient_16.put("Cardholder Name", "Gideon Greenhalgh");
	Patient_16.put("Doctor Name", "Dr. Clarence Ramirez");
	Patient_16.put("ID Verification Image", "ID_Verification_data18.png");

	TreeMap<String,String> Patient_17 = new TreeMap<String,String>(Boston_Patient_Data);
	Patient_17.put("First Name", "Magdalena");
	Patient_17.put("Last Name", "Hackett");
	Patient_17.put("Email", "magdalena.ayan17@yopmail.com");
	Patient_17.put("Phone", "6175550327");
	Patient_17.put("Date of Birth", "09/16/1990");
	Patient_17.put("Biological Sex at Birth", "Female");
	Patient_17.put("Height", "66");
	Patient_17.put("Weight", "151");
	Patient_17.put("Address", "1417 QA Cambridge Street");
	Patient_17.put("Cardholder Name", "Magdalena Hackett");
	Patient_17.put("Doctor Name", "Dr. Robert Reyes");
	Patient_17.put("ID Verification Image", "ID_Verification_data09.png");

	TreeMap<String,String> Patient_18 = new TreeMap<String,String>(Boston_Patient_Data);
	Patient_18.put("First Name", "Godfrey");
	Patient_18.put("Last Name", "Halloran");
	Patient_18.put("Email", "godfrey.ayan18@yopmail.com");
	Patient_18.put("Phone", "6175550328");
	Patient_18.put("Date of Birth", "07/08/1995");
	Patient_18.put("Biological Sex at Birth", "Male");
	Patient_18.put("Height", "67");
	Patient_18.put("Weight", "149");
	Patient_18.put("Address", "1418 QA Dartmouth Street");
	Patient_18.put("Cardholder Name", "Godfrey Halloran");
	Patient_18.put("Doctor Name", "Dr. Ronald Reynolds");
	Patient_18.put("ID Verification Image", "ID_Verification_data19.png");

	TreeMap<String,String> Patient_19 = new TreeMap<String,String>(Boston_Patient_Data);
	Patient_19.put("First Name", "Amber");
	Patient_19.put("Last Name", "Hastings");
	Patient_19.put("Email", "amber.ayan19@yopmail.com");
	Patient_19.put("Phone", "6175550329");
	Patient_19.put("Date of Birth", "11/19/1991");
	Patient_19.put("Biological Sex at Birth", "Female");
	Patient_19.put("Height", "64");
	Patient_19.put("Weight", "157");
	Patient_19.put("Address", "1419 QA Exeter Street");
	Patient_19.put("Cardholder Name", "Amber Hastings");
	Patient_19.put("Doctor Name", "Dr. Richard Simpson");
	Patient_19.put("ID Verification Image", "ID_Verification_data10.png");

	TreeMap<String,String> Patient_20 = new TreeMap<String,String>(Boston_Patient_Data);
	Patient_20.put("First Name", "Hamish");
	Patient_20.put("Last Name", "Hurst");
	Patient_20.put("Email", "hamish.ayan20@yopmail.com");
	Patient_20.put("Phone", "6175550330");
	Patient_20.put("Date of Birth", "03/26/1994");
	Patient_20.put("Biological Sex at Birth", "Male");
	Patient_20.put("State", "West Virginia");
	Patient_20.put("Residential State", "WV");
	Patient_20.put("Current Location State", "WV");
	Patient_20.put("Height", "65");
	Patient_20.put("Weight", "150");
	Patient_20.put("Address", "1420 QA Marlborough Street");
	Patient_20.put("City", "Charleston");
	Patient_20.put("Delivery State", "West Virginia");
	Patient_20.put("Zipcode", "25301");
	Patient_20.put("ZIP Code", "25301");
	Patient_20.put("Cardholder Name", "Hamish Hurst");
	Patient_20.put("Doctor Name", "Dr. Cynthia Collins");
	Patient_20.put("ID Verification Image", "ID_Verification_data16.png");

	TreeMap<String,String> Patient_21 = new TreeMap<String,String>(Boston_Patient_Data);
	Patient_21.put("First Name", "Paloma");
	Patient_21.put("Last Name", "Applegate");
	Patient_21.put("Email", "paloma.ayan21@yopmail.com");
	Patient_21.put("Phone", "6175550331");
	Patient_21.put("Date of Birth", "08/14/1992");
	Patient_21.put("Biological Sex at Birth", "Female");
	Patient_21.put("Height", "65");
	Patient_21.put("Weight", "146");
	Patient_21.put("Address", "1421 QA Huntington Avenue");
	Patient_21.put("Cardholder Name", "Paloma Applegate");
	Patient_21.put("Doctor Name", "Dr. Deborah Williamson");
	Patient_21.put("ID Verification Image", "ID_Verification_data11.png");
	Patient_21.put("ID Verification Type", "SSN Only");

	TreeMap<String,String> Patient_22 = new TreeMap<String,String>(Boston_Patient_Data);
	Patient_22.put("First Name", "Horace");
	Patient_22.put("Last Name", "Birchall");
	Patient_22.put("Email", "horace.ayan22@yopmail.com");
	Patient_22.put("Phone", "6175550332");
	Patient_22.put("Date of Birth", "01/27/1989");
	Patient_22.put("Biological Sex at Birth", "Male");
	Patient_22.put("Height", "67");
	Patient_22.put("Weight", "153");
	Patient_22.put("Address", "1422 QA Summer Street");
	Patient_22.put("Cardholder Name", "Horace Birchall");
	Patient_22.put("Doctor Name", "Dr. Gloria Wood");
	Patient_22.put("ID Verification Image", "ID_Verification_data18.png");
	Patient_22.put("ID Verification Type", "Image Only");

	TreeMap<String,String> Patient_23 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_23.put("First Name", "Portia");
	Patient_23.put("Last Name", "Lambourne");
	Patient_23.put("Email", "portia.ayan23@yopmail.com");
	Patient_23.put("Phone", "2065550333");
	Patient_23.put("Date of Birth", "08/27/1994");
	Patient_23.put("Biological Sex at Birth", "Female");
	Patient_23.put("State", "Washington");
	Patient_23.put("Residential State", "WA");
	Patient_23.put("Current Location State", "WA");
	Patient_23.put("Unit System", "Imperial (lbs/inches)");
	Patient_23.put("Height", "68");
	Patient_23.put("Weight", "149");
	Patient_23.put("Address", "1423 QA Olive Way");
	Patient_23.put("City", "Seattle");
	Patient_23.put("Delivery State", "Washington");
	Patient_23.put("Zipcode", "98101");
	Patient_23.put("ZIP Code", "98101");
	Patient_23.put("Cardholder Name", "Portia Lambourne");
	Patient_23.put("Doctor Name", "Dr. Kimberly Osborne");
	Patient_23.put("SSN", "1234");
	Patient_23.put("ID Verification Image", "ID_Verification_data12.png");

	TreeMap<String,String> Patient_24 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_24.put("First Name", "Humphrey");
	Patient_24.put("Last Name", "Lattimore");
	Patient_24.put("Email", "humphrey.ayan24@yopmail.com");
	Patient_24.put("Phone", "3125550334");
	Patient_24.put("Date of Birth", "01/07/1997");
	Patient_24.put("Biological Sex at Birth", "Male");
	Patient_24.put("State", "Illinois");
	Patient_24.put("Residential State", "IL");
	Patient_24.put("Current Location State", "IL");
	Patient_24.put("Unit System", "Imperial (lbs/inches)");
	Patient_24.put("Height", "63");
	Patient_24.put("Weight", "156");
	Patient_24.put("Address", "1424 QA Dearborn Street");
	Patient_24.put("City", "Chicago");
	Patient_24.put("Delivery State", "Illinois");
	Patient_24.put("Zipcode", "60601");
	Patient_24.put("ZIP Code", "60601");
	Patient_24.put("Cardholder Name", "Humphrey Lattimore");
	Patient_24.put("Doctor Name", "Dr. Leslie Pratt");
	Patient_24.put("SSN", "1234");
	Patient_24.put("ID Verification Image", "ID_Verification_data19.png");

	TreeMap<String,String> Patient_25 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_25.put("First Name", "Araceli");
	Patient_25.put("Last Name", "Milbourne");
	Patient_25.put("Email", "araceli.ayan25@yopmail.com");
	Patient_25.put("Phone", "3035550335");
	Patient_25.put("Date of Birth", "06/14/1985");
	Patient_25.put("Biological Sex at Birth", "Female");
	Patient_25.put("State", "Colorado");
	Patient_25.put("Residential State", "CO");
	Patient_25.put("Current Location State", "CO");
	Patient_25.put("Unit System", "Imperial (lbs/inches)");
	Patient_25.put("Height", "64");
	Patient_25.put("Weight", "138");
	Patient_25.put("Address", "1425 QA Blake Street");
	Patient_25.put("City", "Denver");
	Patient_25.put("Delivery State", "Colorado");
	Patient_25.put("Zipcode", "80202");
	Patient_25.put("ZIP Code", "80202");
	Patient_25.put("Cardholder Name", "Araceli Milbourne");
	Patient_25.put("Doctor Name", "Dr. Shannon Allen");
	Patient_25.put("SSN", "1234");
	Patient_25.put("ID Verification Image", "ID_Verification_data13.png");

	TreeMap<String,String> Patient_26 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_26.put("First Name", "Ignatius");
	Patient_26.put("Last Name", "Mortlake");
	Patient_26.put("Email", "ignatius.ayan26@yopmail.com");
	Patient_26.put("Phone", "5035550336");
	Patient_26.put("Date of Birth", "11/21/1988");
	Patient_26.put("Biological Sex at Birth", "Male");
	Patient_26.put("State", "Oregon");
	Patient_26.put("Residential State", "OR");
	Patient_26.put("Current Location State", "OR");
	Patient_26.put("Unit System", "Imperial (lbs/inches)");
	Patient_26.put("Height", "65");
	Patient_26.put("Weight", "145");
	Patient_26.put("Address", "1426 QA Yamhill Street");
	Patient_26.put("City", "Portland");
	Patient_26.put("Delivery State", "Oregon");
	Patient_26.put("Zipcode", "97204");
	Patient_26.put("ZIP Code", "97204");
	Patient_26.put("Cardholder Name", "Ignatius Mortlake");
	Patient_26.put("Doctor Name", "Dr. Agnetha Atkins");
	Patient_26.put("SSN", "1234");
	Patient_26.put("ID Verification Image", "ID_Verification_data16.png");

	TreeMap<String,String> Patient_27 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_27.put("First Name", "Trudy");
	Patient_27.put("Last Name", "Oakshott");
	Patient_27.put("Email", "trudy.ayan27@yopmail.com");
	Patient_27.put("Phone", "6195550337");
	Patient_27.put("Date of Birth", "04/01/1991");
	Patient_27.put("Biological Sex at Birth", "Female");
	Patient_27.put("State", "California");
	Patient_27.put("Residential State", "CA");
	Patient_27.put("Current Location State", "CA");
	Patient_27.put("Unit System", "Imperial (lbs/inches)");
	Patient_27.put("Height", "66");
	Patient_27.put("Weight", "152");
	Patient_27.put("Address", "1427 QA Ash Street");
	Patient_27.put("City", "San Diego");
	Patient_27.put("Delivery State", "California");
	Patient_27.put("Zipcode", "92101");
	Patient_27.put("ZIP Code", "92101");
	Patient_27.put("Cardholder Name", "Trudy Oakshott");
	Patient_27.put("Doctor Name", "Dr. Elmer Barnes");
	Patient_27.put("SSN", "1234");
	Patient_27.put("ID Verification Image", "ID_Verification_data14.png");

	TreeMap<String,String> Patient_28 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_28.put("First Name", "Jethro");
	Patient_28.put("Last Name", "Prendergast");
	Patient_28.put("Email", "jethro.ayan28@yopmail.com");
	Patient_28.put("Phone", "8135550338");
	Patient_28.put("Date of Birth", "09/08/1994");
	Patient_28.put("Biological Sex at Birth", "Male");
	Patient_28.put("State", "Florida");
	Patient_28.put("Residential State", "FL");
	Patient_28.put("Current Location State", "FL");
	Patient_28.put("Unit System", "Imperial (lbs/inches)");
	Patient_28.put("Height", "67");
	Patient_28.put("Weight", "159");
	Patient_28.put("Address", "1428 QA Morgan Street");
	Patient_28.put("City", "Tampa");
	Patient_28.put("Delivery State", "Florida");
	Patient_28.put("Zipcode", "33602");
	Patient_28.put("ZIP Code", "33602");
	Patient_28.put("Cardholder Name", "Jethro Prendergast");
	Patient_28.put("Doctor Name", "Dr. Hilary Bates");
	Patient_28.put("SSN", "1234");
	Patient_28.put("ID Verification Image", "ID_Verification_data18.png");

	TreeMap<String,String> Patient_29 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_29.put("First Name", "Belen");
	Patient_29.put("Last Name", "Blackburn");
	Patient_29.put("Email", "belen.ayan29@yopmail.com");
	Patient_29.put("Phone", "2125550339");
	Patient_29.put("Date of Birth", "02/15/1997");
	Patient_29.put("Biological Sex at Birth", "Female");
	Patient_29.put("State", "New York");
	Patient_29.put("Residential State", "NY");
	Patient_29.put("Current Location State", "NY");
	Patient_29.put("Unit System", "Imperial (lbs/inches)");
	Patient_29.put("Height", "68");
	Patient_29.put("Weight", "141");
	Patient_29.put("Address", "1429 QA Hudson Street");
	Patient_29.put("City", "New York");
	Patient_29.put("Delivery State", "New York");
	Patient_29.put("Zipcode", "10001");
	Patient_29.put("ZIP Code", "10001");
	Patient_29.put("Cardholder Name", "Belen Blackburn");
	Patient_29.put("Doctor Name", "Dr. Ariel Booth");
	Patient_29.put("SSN", "1234");
	Patient_29.put("ID Verification Image", "ID_Verification_data15.png");

	TreeMap<String,String> Patient_30 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_30.put("First Name", "Leopold");
	Patient_30.put("Last Name", "Redgrave");
	Patient_30.put("Email", "leopold.ayan30@yopmail.com");
	Patient_30.put("Phone", "5125550340");
	Patient_30.put("Date of Birth", "07/22/1985");
	Patient_30.put("Biological Sex at Birth", "Male");
	Patient_30.put("State", "Texas");
	Patient_30.put("Residential State", "TX");
	Patient_30.put("Current Location State", "TX");
	Patient_30.put("Unit System", "Imperial (lbs/inches)");
	Patient_30.put("Height", "63");
	Patient_30.put("Weight", "148");
	Patient_30.put("Address", "1430 QA Colorado Street");
	Patient_30.put("City", "Austin");
	Patient_30.put("Delivery State", "Texas");
	Patient_30.put("Zipcode", "78701");
	Patient_30.put("ZIP Code", "78701");
	Patient_30.put("Cardholder Name", "Leopold Redgrave");
	Patient_30.put("Doctor Name", "Dr. Beverly Briggs");
	Patient_30.put("SSN", "1234");
	Patient_30.put("ID Verification Image", "ID_Verification_data19.png");

	TreeMap<String,String> Patient_31 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_31.put("First Name", "Beryl");
	Patient_31.put("Last Name", "Saltonstall");
	Patient_31.put("Email", "beryl.ayan31@yopmail.com");
	Patient_31.put("Phone", "6175550341");
	Patient_31.put("Date of Birth", "12/02/1988");
	Patient_31.put("Biological Sex at Birth", "Female");
	Patient_31.put("State", "Massachusetts");
	Patient_31.put("Residential State", "MA");
	Patient_31.put("Current Location State", "MA");
	Patient_31.put("Unit System", "Imperial (lbs/inches)");
	Patient_31.put("Height", "64");
	Patient_31.put("Weight", "155");
	Patient_31.put("Address", "1431 QA Federal Street");
	Patient_31.put("City", "Boston");
	Patient_31.put("Delivery State", "Massachusetts");
	Patient_31.put("Zipcode", "02108");
	Patient_31.put("ZIP Code", "02108");
	Patient_31.put("Cardholder Name", "Beryl Saltonstall");
	Patient_31.put("Doctor Name", "Dr. Carmen Brown");
	Patient_31.put("SSN", "1234");
	Patient_31.put("ID Verification Image", "ID_Verification_data17.png");

	TreeMap<String,String> Patient_32 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_32.put("First Name", "Fergus");
	Patient_32.put("Last Name", "Scarborough");
	Patient_32.put("Email", "fergus.ayan32@yopmail.com");
	Patient_32.put("Phone", "6125550342");
	Patient_32.put("Date of Birth", "05/09/1991");
	Patient_32.put("Biological Sex at Birth", "Male");
	Patient_32.put("State", "Minnesota");
	Patient_32.put("Residential State", "MN");
	Patient_32.put("Current Location State", "MN");
	Patient_32.put("Unit System", "Imperial (lbs/inches)");
	Patient_32.put("Height", "65");
	Patient_32.put("Weight", "162");
	Patient_32.put("Address", "1432 QA LaSalle Avenue");
	Patient_32.put("City", "Minneapolis");
	Patient_32.put("Delivery State", "Minnesota");
	Patient_32.put("Zipcode", "55401");
	Patient_32.put("ZIP Code", "55401");
	Patient_32.put("Cardholder Name", "Fergus Scarborough");
	Patient_32.put("Doctor Name", "Dr. Darnell Butler");
	Patient_32.put("SSN", "1234");
	Patient_32.put("ID Verification Image", "ID_Verification_data16.png");

	TreeMap<String,String> Patient_33 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_33.put("First Name", "Evadne");
	Patient_33.put("Last Name", "Selwyn");
	Patient_33.put("Email", "evadne.ayan33@yopmail.com");
	Patient_33.put("Phone", "4045550343");
	Patient_33.put("Date of Birth", "10/16/1994");
	Patient_33.put("Biological Sex at Birth", "Female");
	Patient_33.put("State", "Georgia");
	Patient_33.put("Residential State", "GA");
	Patient_33.put("Current Location State", "GA");
	Patient_33.put("Unit System", "Imperial (lbs/inches)");
	Patient_33.put("Height", "66");
	Patient_33.put("Weight", "144");
	Patient_33.put("Address", "1433 QA Edgewood Avenue");
	Patient_33.put("City", "Atlanta");
	Patient_33.put("Delivery State", "Georgia");
	Patient_33.put("Zipcode", "30303");
	Patient_33.put("ZIP Code", "30303");
	Patient_33.put("Cardholder Name", "Evadne Selwyn");
	Patient_33.put("Doctor Name", "Dr. Delbert Byers");
	Patient_33.put("SSN", "1234");
	Patient_33.put("ID Verification Image", "ID_Verification_data20.png");

	TreeMap<String,String> Patient_34 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_34.put("First Name", "Magnus");
	Patient_34.put("Last Name", "Shackleton");
	Patient_34.put("Email", "magnus.ayan34@yopmail.com");
	Patient_34.put("Phone", "7045550344");
	Patient_34.put("Date of Birth", "03/23/1997");
	Patient_34.put("Biological Sex at Birth", "Male");
	Patient_34.put("State", "North Carolina");
	Patient_34.put("Residential State", "NC");
	Patient_34.put("Current Location State", "NC");
	Patient_34.put("Unit System", "Imperial (lbs/inches)");
	Patient_34.put("Height", "67");
	Patient_34.put("Weight", "151");
	Patient_34.put("Address", "1434 QA Church Street");
	Patient_34.put("City", "Charlotte");
	Patient_34.put("Delivery State", "North Carolina");
	Patient_34.put("Zipcode", "28202");
	Patient_34.put("ZIP Code", "28202");
	Patient_34.put("Cardholder Name", "Magnus Shackleton");
	Patient_34.put("Doctor Name", "Dr. Marilyn Carpenter");
	Patient_34.put("SSN", "1234");
	Patient_34.put("ID Verification Image", "ID_Verification_data18.png");

	TreeMap<String,String> Patient_35 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_35.put("First Name", "Kerensa");
	Patient_35.put("Last Name", "Shelbourne");
	Patient_35.put("Email", "kerensa.ayan35@yopmail.com");
	Patient_35.put("Phone", "6145550345");
	Patient_35.put("Date of Birth", "08/03/1985");
	Patient_35.put("Biological Sex at Birth", "Female");
	Patient_35.put("State", "Ohio");
	Patient_35.put("Residential State", "OH");
	Patient_35.put("Current Location State", "OH");
	Patient_35.put("Unit System", "Imperial (lbs/inches)");
	Patient_35.put("Height", "68");
	Patient_35.put("Weight", "158");
	Patient_35.put("Address", "1435 QA Mound Street");
	Patient_35.put("City", "Columbus");
	Patient_35.put("Delivery State", "Ohio");
	Patient_35.put("Zipcode", "43215");
	Patient_35.put("ZIP Code", "43215");
	Patient_35.put("Cardholder Name", "Kerensa Shelbourne");
	Patient_35.put("Doctor Name", "Dr. Norman Dalby");
	Patient_35.put("SSN", "1234");
	Patient_35.put("ID Verification Image", "ID_Verification_data01.png");

	TreeMap<String,String> Patient_36 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_36.put("First Name", "Neville");
	Patient_36.put("Last Name", "Southgate");
	Patient_36.put("Email", "neville.ayan36@yopmail.com");
	Patient_36.put("Phone", "2155550346");
	Patient_36.put("Date of Birth", "01/10/1988");
	Patient_36.put("Biological Sex at Birth", "Male");
	Patient_36.put("State", "Pennsylvania");
	Patient_36.put("Residential State", "PA");
	Patient_36.put("Current Location State", "PA");
	Patient_36.put("Unit System", "Imperial (lbs/inches)");
	Patient_36.put("Height", "63");
	Patient_36.put("Weight", "140");
	Patient_36.put("Address", "1436 QA Spruce Street");
	Patient_36.put("City", "Philadelphia");
	Patient_36.put("Delivery State", "Pennsylvania");
	Patient_36.put("Zipcode", "19103");
	Patient_36.put("ZIP Code", "19103");
	Patient_36.put("Cardholder Name", "Neville Southgate");
	Patient_36.put("Doctor Name", "Dr. Pamela Delgado");
	Patient_36.put("SSN", "1234");
	Patient_36.put("ID Verification Image", "ID_Verification_data19.png");

	TreeMap<String,String> Patient_37 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_37.put("First Name", "Bonnie");
	Patient_37.put("Last Name", "Spalding");
	Patient_37.put("Email", "bonnie.ayan37@yopmail.com");
	Patient_37.put("Phone", "2065550347");
	Patient_37.put("Date of Birth", "06/17/1991");
	Patient_37.put("Biological Sex at Birth", "Female");
	Patient_37.put("State", "Washington");
	Patient_37.put("Residential State", "WA");
	Patient_37.put("Current Location State", "WA");
	Patient_37.put("Unit System", "Imperial (lbs/inches)");
	Patient_37.put("Height", "64");
	Patient_37.put("Weight", "147");
	Patient_37.put("Address", "1437 QA Marion Street");
	Patient_37.put("City", "Seattle");
	Patient_37.put("Delivery State", "Washington");
	Patient_37.put("Zipcode", "98101");
	Patient_37.put("ZIP Code", "98101");
	Patient_37.put("Cardholder Name", "Bonnie Spalding");
	Patient_37.put("Doctor Name", "Dr. Phyllis Dodd");
	Patient_37.put("SSN", "1234");
	Patient_37.put("ID Verification Image", "ID_Verification_data02.png");

	TreeMap<String,String> Patient_38 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_38.put("First Name", "Percival");
	Patient_38.put("Last Name", "Swinburne");
	Patient_38.put("Email", "percival.ayan38@yopmail.com");
	Patient_38.put("Phone", "3125550348");
	Patient_38.put("Date of Birth", "11/24/1994");
	Patient_38.put("Biological Sex at Birth", "Male");
	Patient_38.put("State", "Illinois");
	Patient_38.put("Residential State", "IL");
	Patient_38.put("Current Location State", "IL");
	Patient_38.put("Unit System", "Imperial (lbs/inches)");
	Patient_38.put("Height", "65");
	Patient_38.put("Weight", "154");
	Patient_38.put("Address", "1438 QA Randolph Street");
	Patient_38.put("City", "Chicago");
	Patient_38.put("Delivery State", "Illinois");
	Patient_38.put("Zipcode", "60601");
	Patient_38.put("ZIP Code", "60601");
	Patient_38.put("Cardholder Name", "Percival Swinburne");
	Patient_38.put("Doctor Name", "Dr. Rodrigo Dougherty");
	Patient_38.put("SSN", "1234");
	Patient_38.put("ID Verification Image", "ID_Verification_data16.png");

	TreeMap<String,String> Patient_39 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_39.put("First Name", "Brenda");
	Patient_39.put("Last Name", "Wainwright");
	Patient_39.put("Email", "brenda.ayan39@yopmail.com");
	Patient_39.put("Phone", "3035550349");
	Patient_39.put("Date of Birth", "04/04/1997");
	Patient_39.put("Biological Sex at Birth", "Female");
	Patient_39.put("State", "Colorado");
	Patient_39.put("Residential State", "CO");
	Patient_39.put("Current Location State", "CO");
	Patient_39.put("Unit System", "Imperial (lbs/inches)");
	Patient_39.put("Height", "66");
	Patient_39.put("Weight", "161");
	Patient_39.put("Address", "1439 QA Welton Street");
	Patient_39.put("City", "Denver");
	Patient_39.put("Delivery State", "Colorado");
	Patient_39.put("Zipcode", "80202");
	Patient_39.put("ZIP Code", "80202");
	Patient_39.put("Cardholder Name", "Brenda Wainwright");
	Patient_39.put("Doctor Name", "Dr. Stanley Dunlap");
	Patient_39.put("SSN", "1234");
	Patient_39.put("ID Verification Image", "ID_Verification_data03.png");

	TreeMap<String,String> Patient_40 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_40.put("First Name", "Peregrine");
	Patient_40.put("Last Name", "Wakefield");
	Patient_40.put("Email", "peregrine.ayan40@yopmail.com");
	Patient_40.put("Phone", "5035550350");
	Patient_40.put("Date of Birth", "09/11/1985");
	Patient_40.put("Biological Sex at Birth", "Male");
	Patient_40.put("State", "Oregon");
	Patient_40.put("Residential State", "OR");
	Patient_40.put("Current Location State", "OR");
	Patient_40.put("Unit System", "Imperial (lbs/inches)");
	Patient_40.put("Height", "67");
	Patient_40.put("Weight", "143");
	Patient_40.put("Address", "1440 QA Salmon Street");
	Patient_40.put("City", "Portland");
	Patient_40.put("Delivery State", "Oregon");
	Patient_40.put("Zipcode", "97204");
	Patient_40.put("ZIP Code", "97204");
	Patient_40.put("Cardholder Name", "Peregrine Wakefield");
	Patient_40.put("Doctor Name", "Dr. Vernon Dyer");
	Patient_40.put("SSN", "1234");
	Patient_40.put("ID Verification Image", "ID_Verification_data18.png");

	TreeMap<String,String> Patient_41 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_41.put("First Name", "Carmela");
	Patient_41.put("Last Name", "Wolcott");
	Patient_41.put("Email", "carmela.ayan41@yopmail.com");
	Patient_41.put("Phone", "6195550351");
	Patient_41.put("Date of Birth", "02/18/1988");
	Patient_41.put("Biological Sex at Birth", "Female");
	Patient_41.put("State", "California");
	Patient_41.put("Residential State", "CA");
	Patient_41.put("Current Location State", "CA");
	Patient_41.put("Unit System", "Imperial (lbs/inches)");
	Patient_41.put("Height", "68");
	Patient_41.put("Weight", "150");
	Patient_41.put("Address", "1441 QA Columbia Street");
	Patient_41.put("City", "San Diego");
	Patient_41.put("Delivery State", "California");
	Patient_41.put("Zipcode", "92101");
	Patient_41.put("ZIP Code", "92101");
	Patient_41.put("Cardholder Name", "Carmela Wolcott");
	Patient_41.put("Doctor Name", "Dr. Walter Matthews");
	Patient_41.put("SSN", "1234");
	Patient_41.put("ID Verification Image", "ID_Verification_data04.png");

	TreeMap<String,String> Patient_42 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_42.put("First Name", "Phineas");
	Patient_42.put("Last Name", "Bascombe");
	Patient_42.put("Email", "phineas.ayan42@yopmail.com");
	Patient_42.put("Phone", "8135550352");
	Patient_42.put("Date of Birth", "07/25/1991");
	Patient_42.put("Biological Sex at Birth", "Male");
	Patient_42.put("State", "Florida");
	Patient_42.put("Residential State", "FL");
	Patient_42.put("Current Location State", "FL");
	Patient_42.put("Unit System", "Imperial (lbs/inches)");
	Patient_42.put("Height", "63");
	Patient_42.put("Weight", "157");
	Patient_42.put("Address", "1442 QA Zack Street");
	Patient_42.put("City", "Tampa");
	Patient_42.put("Delivery State", "Florida");
	Patient_42.put("Zipcode", "33602");
	Patient_42.put("ZIP Code", "33602");
	Patient_42.put("Cardholder Name", "Phineas Bascombe");
	Patient_42.put("Doctor Name", "Dr. Luther Estes");
	Patient_42.put("SSN", "1234");
	Patient_42.put("ID Verification Image", "ID_Verification_data19.png");

	TreeMap<String,String> Patient_43 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_43.put("First Name", "Wendy");
	Patient_43.put("Last Name", "Chillingham");
	Patient_43.put("Email", "wendy.ayan43@yopmail.com");
	Patient_43.put("Phone", "2125550353");
	Patient_43.put("Date of Birth", "12/05/1994");
	Patient_43.put("Biological Sex at Birth", "Female");
	Patient_43.put("State", "New York");
	Patient_43.put("Residential State", "NY");
	Patient_43.put("Current Location State", "NY");
	Patient_43.put("Unit System", "Imperial (lbs/inches)");
	Patient_43.put("Height", "64");
	Patient_43.put("Weight", "139");
	Patient_43.put("Address", "1443 QA Greenwich Street");
	Patient_43.put("City", "New York");
	Patient_43.put("Delivery State", "New York");
	Patient_43.put("Zipcode", "10001");
	Patient_43.put("ZIP Code", "10001");
	Patient_43.put("Cardholder Name", "Wendy Chillingham");
	Patient_43.put("Doctor Name", "Dr. Marvin Fitzgerald");
	Patient_43.put("SSN", "1234");
	Patient_43.put("ID Verification Image", "ID_Verification_data05.png");

	TreeMap<String,String> Patient_44 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_44.put("First Name", "Septimus");
	Patient_44.put("Last Name", "Dunleavy");
	Patient_44.put("Email", "septimus.ayan44@yopmail.com");
	Patient_44.put("Phone", "5125550354");
	Patient_44.put("Date of Birth", "05/12/1997");
	Patient_44.put("Biological Sex at Birth", "Male");
	Patient_44.put("State", "Texas");
	Patient_44.put("Residential State", "TX");
	Patient_44.put("Current Location State", "TX");
	Patient_44.put("Unit System", "Imperial (lbs/inches)");
	Patient_44.put("Height", "65");
	Patient_44.put("Weight", "146");
	Patient_44.put("Address", "1444 QA San Jacinto Boulevard");
	Patient_44.put("City", "Austin");
	Patient_44.put("Delivery State", "Texas");
	Patient_44.put("Zipcode", "78701");
	Patient_44.put("ZIP Code", "78701");
	Patient_44.put("Cardholder Name", "Septimus Dunleavy");
	Patient_44.put("Doctor Name", "Dr. Wilbur Flynn");
	Patient_44.put("SSN", "1234");
	Patient_44.put("ID Verification Image", "ID_Verification_data16.png");

	TreeMap<String,String> Patient_45 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_45.put("First Name", "Abigail");
	Patient_45.put("Last Name", "Grimshaw");
	Patient_45.put("Email", "abigail.ayan45@yopmail.com");
	Patient_45.put("Phone", "6175550355");
	Patient_45.put("Date of Birth", "10/19/1985");
	Patient_45.put("Biological Sex at Birth", "Female");
	Patient_45.put("State", "Massachusetts");
	Patient_45.put("Residential State", "MA");
	Patient_45.put("Current Location State", "MA");
	Patient_45.put("Unit System", "Imperial (lbs/inches)");
	Patient_45.put("Height", "66");
	Patient_45.put("Weight", "153");
	Patient_45.put("Address", "1445 QA Milk Street");
	Patient_45.put("City", "Boston");
	Patient_45.put("Delivery State", "Massachusetts");
	Patient_45.put("Zipcode", "02108");
	Patient_45.put("ZIP Code", "02108");
	Patient_45.put("Cardholder Name", "Abigail Grimshaw");
	Patient_45.put("Doctor Name", "Dr. Milton Forbes");
	Patient_45.put("SSN", "1234");
	Patient_45.put("ID Verification Image", "ID_Verification_data06.png");

	TreeMap<String,String> Patient_46 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_46.put("First Name", "Solomon");
	Patient_46.put("Last Name", "Hazelwood");
	Patient_46.put("Email", "solomon.ayan46@yopmail.com");
	Patient_46.put("Phone", "6125550356");
	Patient_46.put("Date of Birth", "03/26/1988");
	Patient_46.put("Biological Sex at Birth", "Male");
	Patient_46.put("State", "Minnesota");
	Patient_46.put("Residential State", "MN");
	Patient_46.put("Current Location State", "MN");
	Patient_46.put("Unit System", "Imperial (lbs/inches)");
	Patient_46.put("Height", "67");
	Patient_46.put("Weight", "160");
	Patient_46.put("Address", "1446 QA Harmon Place");
	Patient_46.put("City", "Minneapolis");
	Patient_46.put("Delivery State", "Minnesota");
	Patient_46.put("Zipcode", "55401");
	Patient_46.put("ZIP Code", "55401");
	Patient_46.put("Cardholder Name", "Solomon Hazelwood");
	Patient_46.put("Doctor Name", "Dr. Brett Frazier");
	Patient_46.put("SSN", "1234");
	Patient_46.put("ID Verification Image", "ID_Verification_data18.png");

	TreeMap<String,String> Patient_47 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_47.put("First Name", "Chantal");
	Patient_47.put("Last Name", "Ivesdale");
	Patient_47.put("Email", "chantal.ayan47@yopmail.com");
	Patient_47.put("Phone", "4045550357");
	Patient_47.put("Date of Birth", "08/06/1991");
	Patient_47.put("Biological Sex at Birth", "Female");
	Patient_47.put("State", "Georgia");
	Patient_47.put("Residential State", "GA");
	Patient_47.put("Current Location State", "GA");
	Patient_47.put("Unit System", "Imperial (lbs/inches)");
	Patient_47.put("Height", "68");
	Patient_47.put("Weight", "142");
	Patient_47.put("Address", "1447 QA Auburn Avenue");
	Patient_47.put("City", "Atlanta");
	Patient_47.put("Delivery State", "Georgia");
	Patient_47.put("Zipcode", "30303");
	Patient_47.put("ZIP Code", "30303");
	Patient_47.put("Cardholder Name", "Chantal Ivesdale");
	Patient_47.put("Doctor Name", "Dr. Troy Medina");
	Patient_47.put("SSN", "1234");
	Patient_47.put("ID Verification Image", "ID_Verification_data07.png");

	TreeMap<String,String> Patient_48 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_48.put("First Name", "Tristan");
	Patient_48.put("Last Name", "Lessington");
	Patient_48.put("Email", "tristan.ayan48@yopmail.com");
	Patient_48.put("Phone", "7045550358");
	Patient_48.put("Date of Birth", "01/13/1994");
	Patient_48.put("Biological Sex at Birth", "Male");
	Patient_48.put("State", "North Carolina");
	Patient_48.put("Residential State", "NC");
	Patient_48.put("Current Location State", "NC");
	Patient_48.put("Unit System", "Imperial (lbs/inches)");
	Patient_48.put("Height", "63");
	Patient_48.put("Weight", "149");
	Patient_48.put("Address", "1448 QA Brevard Street");
	Patient_48.put("City", "Charlotte");
	Patient_48.put("Delivery State", "North Carolina");
	Patient_48.put("Zipcode", "28202");
	Patient_48.put("ZIP Code", "28202");
	Patient_48.put("Cardholder Name", "Tristan Lessington");
	Patient_48.put("Doctor Name", "Dr. Otto Gaines");
	Patient_48.put("SSN", "1234");
	Patient_48.put("ID Verification Image", "ID_Verification_data19.png");

	TreeMap<String,String> Patient_49 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_49.put("First Name", "Alba");
	Patient_49.put("Last Name", "Mapplethorpe");
	Patient_49.put("Email", "alba.ayan49@yopmail.com");
	Patient_49.put("Phone", "6145550359");
	Patient_49.put("Date of Birth", "06/20/1997");
	Patient_49.put("Biological Sex at Birth", "Female");
	Patient_49.put("State", "Ohio");
	Patient_49.put("Residential State", "OH");
	Patient_49.put("Current Location State", "OH");
	Patient_49.put("Unit System", "Imperial (lbs/inches)");
	Patient_49.put("Height", "64");
	Patient_49.put("Weight", "156");
	Patient_49.put("Address", "1449 QA Nationwide Boulevard");
	Patient_49.put("City", "Columbus");
	Patient_49.put("Delivery State", "Ohio");
	Patient_49.put("Zipcode", "43215");
	Patient_49.put("ZIP Code", "43215");
	Patient_49.put("Cardholder Name", "Alba Mapplethorpe");
	Patient_49.put("Doctor Name", "Dr. Wade Gilmore");
	Patient_49.put("SSN", "1234");
	Patient_49.put("ID Verification Image", "ID_Verification_data08.png");

	TreeMap<String,String> Patient_50 = new TreeMap<String,String>(Shared_Patient_Data);
	Patient_50.put("First Name", "Wilfred");
	Patient_50.put("Last Name", "Pilkington");
	Patient_50.put("Email", "wilfred.ayan50@yopmail.com");
	Patient_50.put("Phone", "2155550360");
	Patient_50.put("Date of Birth", "11/27/1985");
	Patient_50.put("Biological Sex at Birth", "Male");
	Patient_50.put("State", "Pennsylvania");
	Patient_50.put("Residential State", "PA");
	Patient_50.put("Current Location State", "PA");
	Patient_50.put("Unit System", "Imperial (lbs/inches)");
	Patient_50.put("Height", "65");
	Patient_50.put("Weight", "138");
	Patient_50.put("Address", "1450 QA Locust Street");
	Patient_50.put("City", "Philadelphia");
	Patient_50.put("Delivery State", "Pennsylvania");
	Patient_50.put("Zipcode", "19103");
	Patient_50.put("ZIP Code", "19103");
	Patient_50.put("Cardholder Name", "Wilfred Pilkington");
	Patient_50.put("Doctor Name", "Dr. Rudolph Goff");
	Patient_50.put("SSN", "1234");
	Patient_50.put("ID Verification Image", "ID_Verification_data16.png");

	return new Object[][] { /*
		{ Patient_1 }, 
		{ Patient_2 },  
		{ Patient_3 },    
		{ Patient_4 },    
		{ Patient_5 },   
		{ Patient_6 },   
		{ Patient_7 },
		{ Patient_8 },  
		{ Patient_9 },    
		{ Patient_10 },    
		{ Patient_11 },    
		{ Patient_12 },   
		{ Patient_13 },
		{ Patient_14 },  
		{ Patient_15 },
		{ Patient_16 },
		{ Patient_17 },
		{ Patient_18 },
		{ Patient_19 },   */
		{ Patient_20 }, /*
		{ Patient_21 },  
		{ Patient_22 },  
		{ Patient_23 },  
		{ Patient_24 },
		{ Patient_25 },
		{ Patient_26 },
		{ Patient_27 }, 
		{ Patient_28 },
		{ Patient_29 },
		{ Patient_30 }, 
		{ Patient_31 },  
		{ Patient_32 },  
		{ Patient_33 },
		{ Patient_34 }, 
		{ Patient_35 }, 
		{ Patient_36 },
		{ Patient_37 }, 
		{ Patient_38 },  
		{ Patient_39 },  
		{ Patient_40 },   
		{ Patient_41 },  
		{ Patient_42 },  
		{ Patient_43 },  
		{ Patient_44 }, 
		{ Patient_45 },
		{ Patient_46 }, 
		{ Patient_47 },
		{ Patient_48 },
		{ Patient_49 }, 
		{ Patient_50 },  */
	};

}



    @DataProvider
    public Object[][] Storefront_Product_Variant_And_Intake_Data(){

	String Medication_Question_Key = "Intake Q&A - Are you currently taking any of the following medicines or supplements, either regularly or as needed? Select all that apply. Select None only if you take no medicines or supplements.";
	String Medication_Details_Key = "Intake Q&A - List all medicines and supplements you currently take, including doses and frequency. Enter None if you take none.";

	TreeMap<String,String> Shared_Intake_Data = new TreeMap<String,String>();
	Shared_Intake_Data.put("Intake Q&A - Are you pregnant, breastfeeding, or planning a pregnancy?", "No");

	TreeMap<String,String> Sleep_Intake_Data = new TreeMap<String,String>();
	Sleep_Intake_Data.put("Intake Reason", "Sleep or insomnia");
	Sleep_Intake_Data.put("Intake Q&A - What is your main sleep difficulty?", "Falling asleep");
	Sleep_Intake_Data.put("Intake Q&A - How long have you had this sleep difficulty?", "3 months or longer");
	Sleep_Intake_Data.put("Intake Q&A - How many nights a week do you have difficulty sleeping?", "3-4 nights");
	Sleep_Intake_Data.put("Intake Q&A - How much does poor sleep affect your daytime activities?", "Mildly");
	Sleep_Intake_Data.put("Intake Q&A - Do you snore loudly, wake up gasping, or have a diagnosis of sleep apnea?", "No");
	Sleep_Intake_Data.put("Intake Q&A - Describe the treatments or changes you have tried for sleep and how they worked. Enter None if you have tried none.", "Tried a regular bedtime and reduced evening screen time; sleep difficulty continues.");

	TreeMap<String,String> Migraine_Intake_Data = new TreeMap<String,String>();
	Migraine_Intake_Data.put("Intake Reason", "Migraine or recurring headaches");
	Migraine_Intake_Data.put("Intake Q&A - Has a clinician previously diagnosed you with migraine?", "No");
	Migraine_Intake_Data.put("Intake Q&A - On how many days a month do you have a headache?", "1-3 days");
	Migraine_Intake_Data.put("Intake Q&A - How long does a typical headache last?", "4-24 hours");
	Migraine_Intake_Data.put("Intake Q&A - Describe your usual headache: where it hurts, severity, and any nausea, light or sound sensitivity, visual changes, or other symptoms.", "Recurring moderate one-sided headache with light sensitivity and occasional nausea; no new visual symptoms.");
	Migraine_Intake_Data.put("Intake Q&A - Do you currently have a sudden extremely severe headache, new weakness, difficulty speaking, confusion, or loss of vision?", "No");
	Migraine_Intake_Data.put("Intake Q&A - List headache treatments you have tried, how often you use them, and how they worked. Enter None if you have tried none.", "Tried rest in a dark room and hydration during headache episodes with partial relief.");

	TreeMap<String,String> Reflux_Intake_Data = new TreeMap<String,String>();
	Reflux_Intake_Data.put("Intake Reason", "Heartburn or acid reflux");
	Reflux_Intake_Data.put("Intake Q&A - Which symptom is most troublesome?", "Both");
	Reflux_Intake_Data.put("Intake Q&A - How long have you had these symptoms?", "3 months or longer");
	Reflux_Intake_Data.put("Intake Q&A - How often do you experience these symptoms?", "1-2 days a week");
	Reflux_Intake_Data.put("Intake Q&A - Have you had difficulty or pain when swallowing, persistent vomiting, blood in vomit, black stools, or unexplained weight loss?", "No");
	Reflux_Intake_Data.put("Intake Q&A - Describe reflux treatments or lifestyle changes you have tried and how they worked. Enter None if you have tried none.", "Tried smaller meals and avoiding late-night food with partial relief.");

	TreeMap<String,String> Product_1 = new TreeMap<String,String>(Shared_Intake_Data);
	Product_1.put("Proceed to Checkout Directly", "true");
	Product_1.put("Product Name", "AsterSomnera Sleep Support Tablets");
	Product_1.put("Treatment Variant", "30 Tablet Supply");
	Product_1.put("Subscription Type", "One-Time Sale");
	Product_1.put("Expected Price", "40.00");
	Product_1.put("VRIO Offer ID", "");
	Product_1.put("VRIO Product ID", "");
	Product_1.put("Notes", "I would like to discuss sleep quality, occasional sleeplessness, and appropriate sleep support options.");
	Product_1.put(Medication_Question_Key, "Melatonin");
	Product_1.put(Medication_Details_Key, "Melatonin, dose unknown, taken on some nights.");
	Product_1.putAll(Sleep_Intake_Data);

	TreeMap<String,String> Product_2 = new TreeMap<String,String>(Shared_Intake_Data);
	Product_2.put("Proceed to Checkout Directly", "true");
	Product_2.put("Product Name", "AsterSomnera Sleep Support Tablets");
	Product_2.put("Treatment Variant", "60 Tablet Supply");
	Product_2.put("Subscription Type", "One-Time Sale");
	Product_2.put("Expected Price", "74.00");
	Product_2.put("VRIO Offer ID", "");
	Product_2.put("VRIO Product ID", "");
	Product_2.put("Notes", "I would like information about irregular sleep patterns, sleep treatment precautions, and improving nighttime rest.");
	Product_2.put(Medication_Question_Key, "Diphenhydramine");
	Product_2.put(Medication_Details_Key, "Diphenhydramine, dose unknown, taken occasionally.");
	Product_2.putAll(Sleep_Intake_Data);

	TreeMap<String,String> Product_3 = new TreeMap<String,String>(Shared_Intake_Data);
	Product_3.put("Proceed to Checkout Directly", "false");
	Product_3.put("Product Name", "AsterSomnera Sleep Support Tablets");
	Product_3.put("Treatment Variant", "90 Tablet Supply");
	Product_3.put("Subscription Type", "One-Time Sale");
	Product_3.put("Expected Price", "106.00");
	Product_3.put("VRIO Offer ID", "");
	Product_3.put("VRIO Product ID", "");
	Product_3.put("Notes", "I would like to discuss long-term sleep support, treatment eligibility, possible side effects, and follow-up care.");
	Product_3.put(Medication_Question_Key, "Doxylamine");
	Product_3.put(Medication_Details_Key, "Doxylamine, dose unknown, taken as needed at night.");
	Product_3.putAll(Sleep_Intake_Data);

	TreeMap<String,String> Product_4 = new TreeMap<String,String>(Shared_Intake_Data);
	Product_4.put("Proceed to Checkout Directly", "false");
	Product_4.put("Product Name", "AsterSomnera Sleep Support Tablets");
	Product_4.put("Treatment Variant", "30 Tablet Supply");
	Product_4.put("Subscription Type", "One-Time Sale");
	Product_4.put("Expected Price", "40.00");
	Product_4.put("VRIO Offer ID", "");
	Product_4.put("VRIO Product ID", "");
	Product_4.put("Notes", "I would like guidance on falling asleep faster, maintaining regular sleep schedules, and treatment suitability.");
	Product_4.put(Medication_Question_Key, "Zolpidem");
	Product_4.put(Medication_Details_Key, "Zolpidem, dose unknown, taken at bedtime as needed.");
	Product_4.putAll(Sleep_Intake_Data);

	TreeMap<String,String> Product_5 = new TreeMap<String,String>(Shared_Intake_Data);
	Product_5.put("Proceed to Checkout Directly", "false");
	Product_5.put("Product Name", "AsterSomnera Sleep Support Tablets");
	Product_5.put("Treatment Variant", "60 Tablet Supply");
	Product_5.put("Subscription Type", "One-Time Sale");
	Product_5.put("Expected Price", "74.00");
	Product_5.put("VRIO Offer ID", "");
	Product_5.put("VRIO Product ID", "");
	Product_5.put("Notes", "I would like to understand sleep improvement options, possible medication interactions, and appropriate treatment duration.");
	Product_5.put(Medication_Question_Key, "Other medicine or supplement (list it in the next question)");
	Product_5.put(Medication_Details_Key, "Eszopiclone, dose unknown, taken at bedtime on some nights.");
	Product_5.putAll(Sleep_Intake_Data);

	TreeMap<String,String> Product_6 = new TreeMap<String,String>(Shared_Intake_Data);
	Product_6.put("Proceed to Checkout Directly", "false");
	Product_6.put("Product Name", "AsterSomnera Sleep Support Tablets");
	Product_6.put("Treatment Variant", "90 Tablet Supply");
	Product_6.put("Subscription Type", "One-Time Sale");
	Product_6.put("Expected Price", "106.00");
	Product_6.put("VRIO Offer ID", "");
	Product_6.put("VRIO Product ID", "");
	Product_6.put("Notes", "I would like information about recurring insomnia symptoms, sleep regulation, medication precautions, and follow-up monitoring.");
	Product_6.put(Medication_Question_Key, "Famotidine");
	Product_6.put(Medication_Details_Key, "Famotidine, dose unknown, taken as needed.");
	Product_6.putAll(Sleep_Intake_Data);

	TreeMap<String,String> Product_7 = new TreeMap<String,String>(Shared_Intake_Data);
	Product_7.put("Proceed to Checkout Directly", "false");
	Product_7.put("Product Name", "AsterSomnera Sleep Support Tablets");
	Product_7.put("Treatment Variant", "30 Tablet Supply");
	Product_7.put("Subscription Type", "One-Time Sale");
	Product_7.put("Expected Price", "40.00");
	Product_7.put("VRIO Offer ID", "");
	Product_7.put("VRIO Product ID", "");
	Product_7.put("Notes", "I would like to improve sleep consistency and discuss safe treatment options for occasional sleep difficulties.");
	Product_7.put(Medication_Question_Key, "Pantoprazole");
	Product_7.put(Medication_Details_Key, "Pantoprazole, dose unknown, taken daily.");
	Product_7.putAll(Sleep_Intake_Data);

	TreeMap<String,String> Product_8 = new TreeMap<String,String>(Shared_Intake_Data);
	Product_8.put("Proceed to Checkout Directly", "false");
	Product_8.put("Product Name", "AsterMigraEase Headache Support Tablets");
	Product_8.put("Treatment Variant", "AsterMigraEase Headache Support Tablets");
	Product_8.put("Subscription Type", "One-Time Sale");
	Product_8.put("Expected Price", "47.90");
	Product_8.put("VRIO Offer ID", "");
	Product_8.put("VRIO Product ID", "");
	Product_8.put("Notes", "I would like to discuss frequent headaches, migraine triggers, treatment precautions, and preventive recommendations.");
	Product_8.put(Medication_Question_Key, "Acetaminophen");
	Product_8.put(Medication_Details_Key, "Acetaminophen, dose unknown, taken as needed for headaches.");
	Product_8.putAll(Migraine_Intake_Data);

	TreeMap<String,String> Product_9 = new TreeMap<String,String>(Shared_Intake_Data);
	Product_9.put("Proceed to Checkout Directly", "false");
	Product_9.put("Product Name", "AsterMigraEase Headache Support Tablets");
	Product_9.put("Treatment Variant", "AsterMigraEase Headache Support Tablets");
	Product_9.put("Subscription Type", "One-Time Sale");
	Product_9.put("Expected Price", "47.90");
	Product_9.put("VRIO Offer ID", "");
	Product_9.put("VRIO Product ID", "");
	Product_9.put("Notes", "I would like information about migraine episodes, headache frequency, treatment suitability, and potential medication interactions.");
	Product_9.put(Medication_Question_Key, "Ibuprofen");
	Product_9.put(Medication_Details_Key, "Ibuprofen, dose unknown, taken as needed for headaches.");
	Product_9.putAll(Migraine_Intake_Data);

	TreeMap<String,String> Product_10 = new TreeMap<String,String>(Shared_Intake_Data);
	Product_10.put("Proceed to Checkout Directly", "false");
	Product_10.put("Product Name", "AsterMigraEase Headache Support Tablets");
	Product_10.put("Treatment Variant", "AsterMigraEase Headache Support Tablets");
	Product_10.put("Subscription Type", "One-Time Sale");
	Product_10.put("Expected Price", "47.90");
	Product_10.put("VRIO Offer ID", "");
	Product_10.put("VRIO Product ID", "");
	Product_10.put("Notes", "I would like advice regarding recurring migraine symptoms, medication safety, headache monitoring, and follow-up care.");
	Product_10.put(Medication_Question_Key, "Naproxen");
	Product_10.put(Medication_Details_Key, "Naproxen, dose unknown, taken as needed for headaches.");
	Product_10.putAll(Migraine_Intake_Data);

	TreeMap<String,String> Product_11 = new TreeMap<String,String>(Shared_Intake_Data);
	Product_11.put("Proceed to Checkout Directly", "false");
	Product_11.put("Product Name", "AsterMigraEase Headache Support Tablets");
	Product_11.put("Treatment Variant", "AsterMigraEase Headache Support Tablets");
	Product_11.put("Subscription Type", "One-Time Sale");
	Product_11.put("Expected Price", "47.90");
	Product_11.put("VRIO Offer ID", "");
	Product_11.put("VRIO Product ID", "");
	Product_11.put("Notes", "I would like to discuss headache severity, migraine-related discomfort, possible treatment side effects, and preventive measures.");
	Product_11.put(Medication_Question_Key, "Sumatriptan");
	Product_11.put(Medication_Details_Key, "Sumatriptan, dose unknown, taken during migraine episodes as needed.");
	Product_11.putAll(Migraine_Intake_Data);

	TreeMap<String,String> Product_12 = new TreeMap<String,String>(Shared_Intake_Data);
	Product_12.put("Proceed to Checkout Directly", "false");
	Product_12.put("Product Name", "AsterMigraEase Headache Support Tablets");
	Product_12.put("Treatment Variant", "AsterMigraEase Headache Support Tablets");
	Product_12.put("Subscription Type", "One-Time Sale");
	Product_12.put("Expected Price", "47.90");
	Product_12.put("VRIO Offer ID", "");
	Product_12.put("VRIO Product ID", "");
	Product_12.put("Notes", "I would like information about migraine prevention, treatment eligibility, possible interactions, and clinical guidance.");
	Product_12.put(Medication_Question_Key, "Topiramate");
	Product_12.put(Medication_Details_Key, "Topiramate, dose unknown, taken daily.");
	Product_12.putAll(Migraine_Intake_Data);

	TreeMap<String,String> Product_13 = new TreeMap<String,String>(Shared_Intake_Data);
	Product_13.put("Proceed to Checkout Directly", "false");
	Product_13.put("Product Name", "AsterMigraEase Headache Support Tablets");
	Product_13.put("Treatment Variant", "AsterMigraEase Headache Support Tablets");
	Product_13.put("Subscription Type", "One-Time Sale");
	Product_13.put("Expected Price", "47.90");
	Product_13.put("VRIO Offer ID", "");
	Product_13.put("VRIO Product ID", "");
	Product_13.put("Notes", "I would like to discuss migraine symptom tracking, treatment precautions, and suitable headache management options.");
	Product_13.put(Medication_Question_Key, "Other medicine or supplement (list it in the next question)");
	Product_13.put(Medication_Details_Key, "Rizatriptan, dose unknown, taken during migraine episodes as needed.");
	Product_13.putAll(Migraine_Intake_Data);

	TreeMap<String,String> Product_14 = new TreeMap<String,String>(Shared_Intake_Data);
	Product_14.put("Proceed to Checkout Directly", "false");
	Product_14.put("Product Name", "AsterMigraEase Headache Support Tablets");
	Product_14.put("Treatment Variant", "AsterMigraEase Headache Support Tablets");
	Product_14.put("Subscription Type", "One-Time Sale");
	Product_14.put("Expected Price", "47.90");
	Product_14.put("VRIO Offer ID", "");
	Product_14.put("VRIO Product ID", "");
	Product_14.put("Notes", "I would like advice on recurring headaches, migraine treatment safety, medication precautions, and preventive care.");
	Product_14.put(Medication_Question_Key, "Calcium carbonate");
	Product_14.put(Medication_Details_Key, "Calcium carbonate, dose unknown, taken as needed.");
	Product_14.putAll(Migraine_Intake_Data);

	TreeMap<String,String> Product_15 = new TreeMap<String,String>(Shared_Intake_Data);
	Product_15.put("Proceed to Checkout Directly", "true");
	Product_15.put("Product Name", "AsterRefluxa Digestive Relief Capsules");
	Product_15.put("Treatment Variant", "");
	Product_15.put("Subscription Type", "Monthly / 30-Day Recurring");
	Product_15.put("Expected Price", "");
	Product_15.put("VRIO Offer ID", "");
	Product_15.put("VRIO Product ID", "");
	Product_15.put("Notes", "I would like information about digestive discomfort, recurring acid reflux, treatment suitability, and dietary recommendations.");
	Product_15.put(Medication_Question_Key, "Omeprazole");
	Product_15.put(Medication_Details_Key, "Omeprazole, dose unknown, taken daily.");
	Product_15.putAll(Reflux_Intake_Data);

	String Allergy_Details_Key = "Intake Q&A - List your allergies and what reaction each causes. Enter None if you have no known allergies.";
	String Medical_History_Key = "Intake Q&A - List your medical conditions, relevant mental health history, and significant past illnesses or operations. Enter None if you have none to report.";
	String Substance_Use_Key = "Intake Q&A - Describe your caffeine, nicotine, alcohol, cannabis or other substance use, including amount and frequency. Enter None if you use none.";

	Product_1.put(Allergy_Details_Key, "Grass pollen causes sneezing and watery eyes in spring. Nickel jewelry leaves an itchy rash where it touches my skin.");
	Product_1.put(Medical_History_Key, "I have seasonal allergic rhinitis and have had trouble falling asleep for several months. I had an appendectomy in 2016 and recovered fully.");
	Product_1.put(Substance_Use_Key, "I drink one 8-ounce cup of coffee most mornings and have one glass of wine about once a month. I do not use nicotine, cannabis, or other substances.");

	Product_2.put(Allergy_Details_Key, "Dust exposure makes me sneeze and gives me itchy eyes. Adhesive tape can leave a red patch that itches for a day.");
	Product_2.put(Medical_History_Key, "I have mild hand eczema that flares in winter. I had my wisdom teeth removed in 2017 and recovered without complications.");
	Product_2.put(Substance_Use_Key, "I drink two 8-ounce cups of black tea on weekdays, one at breakfast and one at lunch. I do not use nicotine, alcohol, cannabis, or other substances.");

	Product_3.put(Allergy_Details_Key, "Cat dander gives me a runny nose and watery eyes. Latex gloves make the skin on my hands red and itchy.");
	Product_3.put(Medical_History_Key, "I have eczema that flares in dry weather. I had my tonsils removed as a child and recovered without complications.");
	Product_3.put(Substance_Use_Key, "I have one 12-ounce coffee three mornings a week and one 12-ounce beer about twice a month. I do not use nicotine, cannabis, or other substances.");

	Product_4.put(Allergy_Details_Key, "Tree pollen causes sneezing and itchy, watery eyes in spring. Adhesive bandages sometimes leave a red, itchy patch.");
	Product_4.put(Medical_History_Key, "I have seasonal allergic rhinitis and ongoing difficulty falling asleep. I had an appendectomy in 2017 and recovered without complications.");
	Product_4.put(Substance_Use_Key, "I drink one 8-ounce cup of coffee on weekday mornings and one cup of black tea on about two afternoons a week. I do not use nicotine, alcohol, cannabis, or other substances.");

	Product_5.put(Allergy_Details_Key, "Mold exposure causes nasal congestion and watery eyes. Fragranced lotions sometimes cause an itchy rash on my arms.");
	Product_5.put(Medical_History_Key, "I had childhood asthma and have had no flare in recent years. I attended counseling for work-related anxiety in 2021 and completed it that year.");
	Product_5.put(Substance_Use_Key, "I have one 8-ounce green tea with breakfast on most days. I drink alcohol about once every two months, usually one glass of wine. I do not use nicotine, cannabis, or other substances.");

	Product_6.put(Allergy_Details_Key, "Dog dander causes sneezing and itchy eyes after prolonged exposure. Adhesive tape leaves a red patch that fades the next day.");
	Product_6.put(Medical_History_Key, "I have intermittent acid reflux, mainly after large or late meals. My gallbladder was removed in 2019 and I recovered without complications.");
	Product_6.put(Substance_Use_Key, "I drink one 8-ounce coffee four mornings a week and one glass of wine about twice a month. I do not use nicotine, cannabis, or other substances.");

	Product_7.put(Allergy_Details_Key, "Nickel earrings cause an itchy red rash on my earlobes. Ragweed pollen gives me congestion and watery eyes in late summer.");
	Product_7.put(Medical_History_Key, "I was diagnosed with acid reflux in 2023. I had iron deficiency in 2020, and my follow-up blood tests returned to normal.");
	Product_7.put(Substance_Use_Key, "I have one 12-ounce iced tea on two or three days a week and one 12-ounce beer on some weekends. I do not use nicotine, cannabis, or other substances.");

	Product_8.put(Allergy_Details_Key, "Dust mites cause sneezing and nasal congestion when I clean. Adhesive bandages cause mild itching around the edges.");
	Product_8.put(Medical_History_Key, "I have recurring headaches with light sensitivity and a history of seasonal allergies. I recovered fully from a sinus infection in 2022.");
	Product_8.put(Substance_Use_Key, "I have one 8-ounce cup of coffee each morning and one glass of wine roughly once a month. I do not use nicotine, cannabis, or other substances.");

	Product_9.put(Allergy_Details_Key, "Ragweed gives me sneezing and itchy eyes in the fall. Latex gloves cause an itchy rash on my hands.");
	Product_9.put(Medical_History_Key, "I have recurrent headaches and seasonal allergies. I had a mild concussion in 2017 and recovered after follow-up.");
	Product_9.put(Substance_Use_Key, "I drink one 12-ounce coffee on workdays. I use a nicotine vape about twice a week, usually three to five puffs. I do not use alcohol, cannabis, or other substances.");

	Product_10.put(Allergy_Details_Key, "Birch pollen makes my eyes water and causes a runny nose. Nickel watchbands leave an itchy patch on my wrist.");
	Product_10.put(Medical_History_Key, "I have recurring headaches and neck tension after long periods at my desk. I had an uncomplicated tonsillectomy as a teenager.");
	Product_10.put(Substance_Use_Key, "I drink two 8-ounce cups of coffee on most weekdays and one glass of wine about twice a month. I do not use nicotine, cannabis, or other substances.");

	Product_11.put(Allergy_Details_Key, "Pet dander causes sneezing and a stuffy nose. Some adhesive dressings leave an itchy rash for one to two days.");
	Product_11.put(Medical_History_Key, "I have recurring headaches that sometimes come with nausea. I attended counseling for anxiety in 2020 and completed the course of care.");
	Product_11.put(Substance_Use_Key, "I drink one 8-ounce cup of black tea most mornings and have one 12-ounce beer about once a month. I do not use nicotine, cannabis, or other substances.");

	Product_12.put(Allergy_Details_Key, "Cedar pollen causes itchy eyes and sneezing during pollen season. Adhesive bandages can leave a small red rash.");
	Product_12.put(Medical_History_Key, "I have a history of seizures and continue routine follow-ups. My last seizure was several years ago, and I also report recurring headaches.");
	Product_12.put(Substance_Use_Key, "I drink one 8-ounce cup of coffee on two mornings a week. I do not use nicotine, alcohol, cannabis, or other substances.");

	Product_13.put(Allergy_Details_Key, "Cat dander causes nasal congestion and itchy eyes. Some scented soaps leave an itchy rash on my hands.");
	Product_13.put(Medical_History_Key, "I have recurring headaches with light sensitivity and a history of motion sickness. I had a small skin cyst removed in 2021 and healed without complications.");
	Product_13.put(Substance_Use_Key, "I drink one 8-ounce cup of coffee most mornings and have one 12-ounce beer about once a month. I do not use nicotine, cannabis, or other substances.");

	Product_14.put(Allergy_Details_Key, "Grass pollen causes a runny nose and watery eyes. Metal belt buckles sometimes leave an itchy rash where they touch my skin.");
	Product_14.put(Medical_History_Key, "I have occasional acid reflux after large meals and recurrent headaches. I had an appendectomy in 2014 and recovered fully.");
	Product_14.put(Substance_Use_Key, "I have one 8-ounce cup of green tea four mornings a week and one glass of wine about once a month. I do not use nicotine, cannabis, or other substances.");

	Product_15.put(Allergy_Details_Key, "Dust mites give me sneezing and congestion. Latex gloves cause redness and itching where they touch my skin.");
	Product_15.put(Medical_History_Key, "A clinician diagnosed reflux in 2022. I have had burning and a sour taste after meals for several months. I had an appendectomy in 2016 and recovered without complications.");
	Product_15.put(Substance_Use_Key, "I drink one 8-ounce coffee in the morning on weekdays and have one glass of wine about twice a month. I do not use nicotine, cannabis, or other substances.");

	String MigraNova_Relief_Days_Key = "Intake Q&A - In the last 30 days, on how many days did you take medicine to relieve a headache?";
	String MigraNova_Diagnosed_Key = "Intake Q&A - Has a clinician previously diagnosed you with migraine?";
	String MigraNova_Pattern_Key = "Intake Q&A - When did your headaches start, and have they recently changed in frequency, severity, or location?";
	String MigraNova_Frequency_Key = "Intake Q&A - On how many days a month do you have a headache?";
	String MigraNova_Duration_Key = "Intake Q&A - How long does a typical headache last?";
	String MigraNova_Symptoms_Key = "Intake Q&A - Describe your usual headache: where it hurts, severity, and any nausea, light or sound sensitivity, visual changes, or other symptoms.";
	String MigraNova_Aura_Key = "Intake Q&A - Before or during your usual headaches, do you notice symptoms that go away, such as flashing lights, zigzag lines, or tingling?";
	String MigraNova_Aura_Details_Key = "Intake Q&A - If you notice these symptoms, describe what happens, when it starts in relation to the headache, and how long it lasts.";
	String MigraNova_Impact_Key = "Intake Q&A - How much do your headaches interfere with work, school, or usual daily activities?";
	String MigraNova_Previous_Treatment_Key = "Intake Q&A - List headache treatments you have tried, how often you use them, and how they worked. Enter None if you have tried none.";

	TreeMap<String,String> AsterMigraNova_Shared_Data = new TreeMap<String,String>(Shared_Intake_Data);
	AsterMigraNova_Shared_Data.putAll(Migraine_Intake_Data);
	AsterMigraNova_Shared_Data.put("Product Name", "AsterMigraNova Migraine Wellness Tablets");
	AsterMigraNova_Shared_Data.put("Subscription Type", "One-Time Sale");
	AsterMigraNova_Shared_Data.put("VRIO Offer ID", "");
	AsterMigraNova_Shared_Data.put("VRIO Product ID", "");

	TreeMap<String,String> Product_21 = new TreeMap<String,String>(AsterMigraNova_Shared_Data);
	Product_21.put("Proceed to Checkout Directly", "false");
	Product_21.put("Treatment Variant", "AsterMigraNova - 15 Tablets");
	Product_21.put("Expected Price", "18.00");
	Product_21.put("Notes", "A missed meal sometimes precedes a headache. I would like to discuss the recurring visual changes with the clinician.");
	Product_21.put(Medication_Question_Key, "Naproxen");
	Product_21.put(Medication_Details_Key, "Naproxen, dose unknown, taken as needed for headache relief. I used it on three days in the last 30 days.");
	Product_21.put(Allergy_Details_Key, "Grass pollen gives me itchy eyes and a runny nose. Adhesive tape can leave an itchy patch.");
	Product_21.put(Medical_History_Key, "I have seasonal allergies and recurring headaches. I recovered fully after an appendectomy in 2017.");
	Product_21.put(Substance_Use_Key, "I drink one 8-ounce cup of coffee most mornings. I have one glass of wine about once a month.");
	Product_21.put(MigraNova_Relief_Days_Key, "1-4 days");
	Product_21.put(MigraNova_Diagnosed_Key, "No");
	Product_21.put(MigraNova_Pattern_Key, "The headaches started about 18 months ago. They have followed a similar pattern over the past six months.");
	Product_21.put(MigraNova_Frequency_Key, "1-3 days");
	Product_21.put(MigraNova_Duration_Key, "4-24 hours");
	Product_21.put(MigraNova_Symptoms_Key, "I get moderate throbbing pain around my left temple with light sensitivity and occasional nausea.");
	Product_21.put(MigraNova_Aura_Key, "Yes");
	Product_21.put(MigraNova_Aura_Details_Key, "Sometimes I see a bright zigzag about 15 minutes before the headache. It clears after about 10 minutes.");
	Product_21.put(MigraNova_Impact_Key, "I have to pause or reduce activities");
	Product_21.put(MigraNova_Previous_Treatment_Key, "Resting in a dark room helps with the light sensitivity. Naproxen gave partial pain relief on three headache days last month.");

	TreeMap<String,String> Product_22 = new TreeMap<String,String>(AsterMigraNova_Shared_Data);
	Product_22.put("Proceed to Checkout Directly", "true");
	Product_22.put("Treatment Variant", "AsterMigraNova - 30 Tablets");
	Product_22.put("Expected Price", "29.99");
	Product_22.put("Notes", "Headaches often follow long stretches of screen work. I would like to discuss how to track that pattern.");
	Product_22.put(Medication_Question_Key, "Ibuprofen");
	Product_22.put(Medication_Details_Key, "Ibuprofen, dose unknown, taken as needed for headaches. I used it on six days in the last 30 days.");
	Product_22.put(Allergy_Details_Key, "Dust exposure causes sneezing and watery eyes. Nickel earrings leave an itchy rash.");
	Product_22.put(Medical_History_Key, "I have mild eczema that flares in winter. I recovered without complications after wisdom tooth removal in 2018.");
	Product_22.put(Substance_Use_Key, "I drink one cup of black tea most mornings and one cup on some afternoons.");
	Product_22.put(MigraNova_Relief_Days_Key, "5-9 days");
	Product_22.put(MigraNova_Diagnosed_Key, "No");
	Product_22.put(MigraNova_Pattern_Key, "The headaches began about two years ago. For the past few months they have occurred on about six days each month.");
	Product_22.put(MigraNova_Frequency_Key, "4-14 days");
	Product_22.put(MigraNova_Duration_Key, "4-24 hours");
	Product_22.put(MigraNova_Symptoms_Key, "The pain is usually on the right side, with sensitivity to sound. Walking upstairs can make the pain worse.");
	Product_22.put(MigraNova_Aura_Key, "No");
	Product_22.put(MigraNova_Aura_Details_Key, "My vision and sensation stay normal before and during the headache.");
	Product_22.put(MigraNova_Impact_Key, "I can continue with some difficulty");
	Product_22.put(MigraNova_Previous_Treatment_Key, "Taking a screen break and drinking water helped a little. I used ibuprofen on six headache days this month and usually felt partial relief.");

	TreeMap<String,String> Product_23 = new TreeMap<String,String>(AsterMigraNova_Shared_Data);
	Product_23.put("Proceed to Checkout Directly", "true");
	Product_23.put("Treatment Variant", "AsterMigraNova - 60 Tablets");
	Product_23.put("Expected Price", "49.99");
	Product_23.put("Notes", "Poor sleep sometimes precedes a longer attack. I would like the clinician to review my recent headache diary.");
	Product_23.put(Medication_Question_Key, "Sumatriptan");
	Product_23.put(Medication_Details_Key, "Sumatriptan, dose unknown, taken as prescribed during attacks. I used it on four days in the last 30 days.");
	Product_23.put(Allergy_Details_Key, "Cat dander causes itchy eyes and congestion. Some scented lotions leave an itchy rash on my arms.");
	Product_23.put(Medical_History_Key, "A clinician diagnosed migraine in 2023. I also have seasonal allergic rhinitis and recovered fully after a sinus infection in 2022.");
	Product_23.put(Substance_Use_Key, "I drink one cup of coffee three mornings a week and one 12-ounce beer about once a month.");
	Product_23.put(MigraNova_Relief_Days_Key, "1-4 days");
	Product_23.put(MigraNova_Diagnosed_Key, "Yes");
	Product_23.put(MigraNova_Pattern_Key, "These headactruehes began about three years ago. They have affected roughly eight days per month for the last six months.");
	Product_23.put(MigraNova_Frequency_Key, "4-14 days");
	Product_23.put(MigraNova_Duration_Key, "More than 24 hours up to 3 days");
	Product_23.put(MigraNova_Symptoms_Key, "I get strong pulsing pain on one side of my head, nausea, and sensitivity to both light and sound.");
	Product_23.put(MigraNova_Aura_Key, "Yes");
	Product_23.put(MigraNova_Aura_Details_Key, "A shimmering spot slowly spreads across my vision before some attacks. It usually clears within 20 minutes.");
	Product_23.put(MigraNova_Impact_Key, "I cannot carry out usual activities");
	Product_23.put(MigraNova_Previous_Treatment_Key, "Sumatriptan gave partial relief on four days this month. Rest in a quiet, dark room helped me get through longer attacks.");

	TreeMap<String,String> Product_24 = new TreeMap<String,String>(AsterMigraNova_Shared_Data);
	Product_24.put("Proceed to Checkout Directly", "false");
	Product_24.put("Treatment Variant", "AsterMigraNova - 90 Tablets");
	Product_24.put("Expected Price", "69.99");
	Product_24.put("Notes", "I would like the clinician to review the headache frequency since I started the current preventive medicine.");
	Product_24.put(Medication_Question_Key, "Topiramate");
	Product_24.put(Medication_Details_Key, "Topiramate, dose unknown, taken daily as prescribed for prevention. I used no headache-relief medicine in the last 30 days.");
	Product_24.put(Allergy_Details_Key, "Ragweed gives me nasal congestion and itchy eyes. Latex gloves make my hands red and itchy.");
	Product_24.put(Medical_History_Key, "A clinician diagnosed migraine several years ago. I have mild reflux after late meals and had an uncomplicated tonsillectomy as a teenager.");
	Product_24.put(Substance_Use_Key, "I drink one cup of decaffeinated coffee with breakfast most days. I have one glass of wine about twice a month.");
	Product_24.put(MigraNova_Relief_Days_Key, "0 days");
	Product_24.put(MigraNova_Diagnosed_Key, "Yes");
	Product_24.put(MigraNova_Pattern_Key, "The headaches started about four years ago. They have occurred on about eight days a month since the current prevention routine stabilized.");
	Product_24.put(MigraNova_Frequency_Key, "4-14 days");
	Product_24.put(MigraNova_Duration_Key, "Less than 4 hours");
	Product_24.put(MigraNova_Symptoms_Key, "I usually have moderate pain over my right temple, with some light sensitivity. It often eases after two to three hours of rest.");
	Product_24.put(MigraNova_Aura_Key, "No");
	Product_24.put(MigraNova_Aura_Details_Key, "The pain develops gradually. My vision and sensation stay normal throughout the usual episode.");
	Product_24.put(MigraNova_Impact_Key, "I have to pause or reduce activities");
	Product_24.put(MigraNova_Previous_Treatment_Key, "Daily topiramate as prescribed reduced how often the headaches occur. A brief rest in a dark room helps during episodes.");

	TreeMap<String,String> Product_25 = new TreeMap<String,String>();
	Product_25.put("Product Name", "AsterRosaCalm Facial Serum");
	Product_25.put("Product Type", "Standard");
	Product_25.put("Subscription Type", "One-Time Sale");
	Product_25.put("Treatment Variant", "");
	Product_25.put("Expected Price", "29.45");
	Product_25.put("Proceed to Checkout Directly", "true");
	Product_25.put("Checkout Only", "true");

	return new Object[][] { /*
		
		{ Product_1 },
		{ Product_2 },
		{ Product_3 },
		{ Product_4 },
		{ Product_5 },
		{ Product_6 },
		{ Product_7 }, 
		{ Product_8 }, 
		{ Product_9 },
		{ Product_10 },
		{ Product_11 },
		{ Product_12 },
		{ Product_13 }, 
		{ Product_14 },  
		{ Product_15 },  */
		
		{ Product_21 },   /*
		
		{ Product_22 },  
		{ Product_23 },  
		{ Product_24 },
		
		{ Product_25 }, */
	};

}
	
@DataProvider
@SuppressWarnings("unchecked")
public Object[][] Storefront_Product_Data(){

    Object[][] Patient_Datas = Storefront_Patient_Details_Data();
    Object[][] Product_Intake_Datas = Storefront_Product_Variant_And_Intake_Data();

    int n = Math.min(Patient_Datas.length, Product_Intake_Datas.length);
    Object[][] combined_data = new Object[n][2];
    int i = 0;

    while(i < n){

        combined_data[i][0] = new TreeMap<String,String>((TreeMap<String,String>) Patient_Datas[i][0]);
        combined_data[i][1] = new TreeMap<String,String>((TreeMap<String,String>) Product_Intake_Datas[i][0]);
        i++;

    }

    return combined_data;

}



@DataProvider
@SuppressWarnings("unchecked")
public Object[][] Storefront_Multiple_Product_Data(){

    Object[][] Patient_Datas = Storefront_Patient_Details_Data();
    Object[][] Product_Intake_Datas = Storefront_Product_Variant_And_Intake_Data();

    int Patient_Count = Patient_Datas.length;
    int Product_Count = Product_Intake_Datas.length;
    Object[][] combined_data = new Object[Patient_Count][2];
    int Products_Per_Patient = 2;
    int Next_Product = 0;
    int i = 0;

    while(i < Patient_Count){

        Object Patient_Object = Patient_Datas[i][0];
        TreeMap<String,String> Patient_Record = (TreeMap<String,String>) Patient_Object;
        TreeMap<String,String> Patient_Data = new TreeMap<String,String>(Patient_Record);
        List<TreeMap<String,String>> Product_Datas = new ArrayList<TreeMap<String,String>>();
        List<String> Chosen_Product_Names = new ArrayList<String>();
        Boolean Assessment_Product_Added = false;
        int Start_Product = Next_Product;
        int j = 0;

        while(j < Product_Count){

            int Product_Row = Start_Product + j;

            if(Product_Row >= Product_Count){
                Product_Row = Product_Row - Product_Count;
            }

            Object Product_Object = Product_Intake_Datas[Product_Row][0];
            TreeMap<String,String> Product_Record = (TreeMap<String,String>) Product_Object;
            TreeMap<String,String> Product_Data = new TreeMap<String,String>(Product_Record);
            String Product_Name = Product_Data.get("Product Name");
            String Proceed_To_Checkout_Value = Product_Data.get("Proceed to Checkout Directly");
            Boolean Proceed_To_Checkout_Directly = Boolean.parseBoolean(Proceed_To_Checkout_Value);
            int Chosen_Product_Count = Product_Datas.size();

            if(Chosen_Product_Count < Products_Per_Patient){

                if(!Chosen_Product_Names.contains(Product_Name)){

                    if(Proceed_To_Checkout_Directly == false){

                        if(Assessment_Product_Added == false){
                            Product_Datas.add(0, Product_Data);
                            Chosen_Product_Names.add(Product_Name);
                            Assessment_Product_Added = true;
                            Next_Product = Product_Row + 1;
                        }

                    }
                    else{
                        Product_Datas.add(Product_Data);
                        Chosen_Product_Names.add(Product_Name);
                        Next_Product = Product_Row + 1;
                    }

                }

            }
            j++;

        }

        combined_data[i][0] = Patient_Data;
        combined_data[i][1] = Product_Datas;

        if(Products_Per_Patient == 2){
            Products_Per_Patient = 3;
        }
        else{
            Products_Per_Patient = 2;
        }
        i++;

    }

    return combined_data;

}



@DataProvider
public Object[][] Patient_Details_Edit_Data(){

	TreeMap<String,String> Edit_Data_1 = new TreeMap<String,String>();
	Edit_Data_1.put("First Name", "Wynona");
	Edit_Data_1.put("Middle Name", "Rose");
	Edit_Data_1.put("Last Name", "Ainslie");
	Edit_Data_1.put("Phone Number", "2065550251");

	TreeMap<String,String> Edit_Data_2 = new TreeMap<String,String>();
	Edit_Data_2.put("First Name", "Ysolde");
	Edit_Data_2.put("Middle Name", "Marie");
	Edit_Data_2.put("Last Name", "Bracewell");
	Edit_Data_2.put("Phone Number", "3125550252");

	TreeMap<String,String> Edit_Data_3 = new TreeMap<String,String>();
	Edit_Data_3.put("First Name", "Liesel");
	Edit_Data_3.put("Middle Name", "Anne");
	Edit_Data_3.put("Last Name", "Cheverton");
	Edit_Data_3.put("Phone Number", "3035550253");

	TreeMap<String,String> Edit_Data_4 = new TreeMap<String,String>();
	Edit_Data_4.put("First Name", "Marcella");
	Edit_Data_4.put("Middle Name", "Jane");
	Edit_Data_4.put("Last Name", "Dalrymple");
	Edit_Data_4.put("Phone Number", "6025550254");

	TreeMap<String,String> Edit_Data_5 = new TreeMap<String,String>();
	Edit_Data_5.put("First Name", "Theda");
	Edit_Data_5.put("Middle Name", "Louise");
	Edit_Data_5.put("Last Name", "Esterbrook");
	Edit_Data_5.put("Phone Number", "5035550255");

	TreeMap<String,String> Edit_Data_6 = new TreeMap<String,String>();
	Edit_Data_6.put("First Name", "Ingeborg");
	Edit_Data_6.put("Middle Name", "Claire");
	Edit_Data_6.put("Last Name", "Fothergill");
	Edit_Data_6.put("Phone Number", "6195550256");

	TreeMap<String,String> Edit_Data_7 = new TreeMap<String,String>();
	Edit_Data_7.put("First Name", "Lucienne");
	Edit_Data_7.put("Middle Name", "Grace");
	Edit_Data_7.put("Last Name", "Grenville");
	Edit_Data_7.put("Phone Number", "8135550257");

	TreeMap<String,String> Edit_Data_8 = new TreeMap<String,String>();
	Edit_Data_8.put("First Name", "Gwyneth");
	Edit_Data_8.put("Middle Name", "Elaine");
	Edit_Data_8.put("Last Name", "Islington");
	Edit_Data_8.put("Phone Number", "2125550258");

	TreeMap<String,String> Edit_Data_9 = new TreeMap<String,String>();
	Edit_Data_9.put("First Name", "Hester");
	Edit_Data_9.put("Middle Name", "Josephine");
	Edit_Data_9.put("Last Name", "Jellicoe");
	Edit_Data_9.put("Phone Number", "5125550259");

	TreeMap<String,String> Edit_Data_10 = new TreeMap<String,String>();
	Edit_Data_10.put("First Name", "Mireille");
	Edit_Data_10.put("Middle Name", "Kathleen");
	Edit_Data_10.put("Last Name", "Lisburne");
	Edit_Data_10.put("Phone Number", "6175550260");

	return new Object[][] { /*
		{ Edit_Data_1 },
		{ Edit_Data_2 }, 
		{ Edit_Data_3 },   */
		{ Edit_Data_4 },  /*
		{ Edit_Data_5 },
		{ Edit_Data_6 },
		{ Edit_Data_7 },
		{ Edit_Data_8 },
		{ Edit_Data_9 },
		{ Edit_Data_10 }, */
	};

}



@DataProvider
@SuppressWarnings("unchecked")
public Object[][] Patient_Profile_Edit_Data(){

    Object[][] Patient_Datas = Storefront_Patient_Details_Data();
    Object[][] Edit_Patient_Datas = Patient_Details_Edit_Data();

    int n = Math.min(Patient_Datas.length, Edit_Patient_Datas.length);
    Object[][] combined_data = new Object[n][2];
    int i = 0;

    while(i < n){

        combined_data[i][0] = new TreeMap<String,String>((TreeMap<String,String>) Patient_Datas[i][0]);
        combined_data[i][1] = new TreeMap<String,String>((TreeMap<String,String>) Edit_Patient_Datas[i][0]);
        i++;

    }

    return combined_data;

}







   @Test(dataProvider="Storefront_Product_Data")
    public void Product_Choose(TreeMap<String,String> Patient_Data, TreeMap<String,String> Product_Data) throws Exception{

	StoreFront_Locaters p = new StoreFront_Locaters(d);
	Repeat rp = new Repeat(d);
	Channels_Module ch = new Channels_Module();
	ch.d = d;
	ch.Target_url = Target_url;

	String Product_Name = Product_Data.get("Product Name");
	Boolean Proceed_To_Checkout_Directly = Boolean.parseBoolean(Product_Data.get("Proceed to Checkout Directly"));
	Boolean Checkout_Only = Boolean.parseBoolean(Product_Data.get("Checkout Only"));

	System.out.println();
	System.out.println("============================================================");
	System.out.println("                  STOREFRONT PRODUCT");
	System.out.println("============================================================");
	System.out.println("Expected Product : " + Product_Name);

	Report_Listen.log_print_in_report().info("Storefront Product: " + Product_Name);

	ch.Beluga_Dr_Network_Channel_Connector();
	Store_Front_lander();

	WebElement Prod_Section = p.Treatments_Product_Section();
	rp.movetoelement(Prod_Section);
	WebElement View_All = p.View_All_Treatment_Button();
	rp.movetoelement(View_All);
	View_All.click();
	rp.wait_for_invisibilty_of_theElement(View_All);
	Boolean Second_Page_Visibilty = rp.check_element_visibility(p.Landed_in_second_page, 3);
	WebElement Second_Treatment_List = p.Optional_Second_Treatment_List();
	Boolean Treatment_Grid = rp.check_element_visibility(Second_Treatment_List, 3);

	if(Second_Page_Visibilty == true && Treatment_Grid == true){

		WebElement second_prod_list = p.Optional_Second_Treatment_List();
		rp.movetoelement(second_prod_list);

		List<WebElement> Medicine_Cards = second_prod_list.findElements(By.xpath(".//article"));

		for(WebElement Medicine_Card : Medicine_Cards){

			String Medicine_Name = Medicine_Card.findElement(By.xpath(".//h2")).getText().trim();

			if(Medicine_Name.equalsIgnoreCase(Product_Name)){

				rp.movetoelement(Medicine_Card);
				WebElement Add_to_Cart_Button = Medicine_Card.findElement(By.xpath(".//a[contains(@class,'inline-flex items-center justify-center gap-2 rounded-sm border border-border')]"));

				rp.movetoelement(Add_to_Cart_Button);
				Add_to_Cart_Button.click();

				System.out.println();
				System.out.println("---------------- PRODUCT SELECTION ----------------");
				System.out.println("Expected : " + Product_Name);
				System.out.println("Actual   : " + Medicine_Name);
				System.out.println("Result   : PASS");

				Report_Listen.log_print_in_report().pass("Product selected: " + Medicine_Name);

				if(Proceed_To_Checkout_Directly == true){

					System.out.println();
					System.out.println("---------------- DIRECT CHECKOUT ----------------");

					WebElement Proceed_Button = p.Proceed_To_Checkout_Button();
					rp.movetoelement(Proceed_Button);
					Proceed_Button.click();

					System.out.println();
					System.out.println("Action : Proceed to Checkout");
					System.out.println("Result : PASS");
					Report_Listen.log_print_in_report().pass("Proceed to Checkout clicked successfully.");

				}

				if(Proceed_To_Checkout_Directly == false){

					Pateint_Portal Patient_Portal = new Pateint_Portal();

					System.out.println();
					System.out.println("---------------- STOREFRONT INTAKE ----------------");
					System.out.println("Product : " + Product_Name);
					Report_Listen.log_print_in_report().info("Starting storefront intake before checkout | Product: " + Product_Name);

					WebElement Start_Button = p.Optional_Start_Assessment_Buttons();
					rp.movetoelement(Start_Button);
					Start_Button.click();
					Patient_Portal.Fill_Five_Page_Intake_Form(Patient_Data, Product_Data, d);

					System.out.println();
					System.out.println("Action : Intake submit clicked. Waiting for checkout.");
					Report_Listen.log_print_in_report().info("Storefront intake submit clicked | Product: " + Product_Name + " | Next: Checkout");

				}

				System.out.println();
				System.out.println("---------------- CHECKOUT ----------------");
				System.out.println("Action : Enter Contact, Delivery and Payment Details");

				Report_Listen.log_print_in_report().info("Starting Storefront Checkout.");

				Checkout_Manager(Patient_Data, Product_Data);

				TreeMap<String,String> Actual_Order_Details = new TreeMap<String,String>();

				if(Checkout_Only == true){

					WebElement Order_Number_Field = p.Order_Number();
					String Actual_Order_Number = Order_Number_Field.getText().trim();
					Actual_Order_Details.put("Order Number", Actual_Order_Number);
					WebElement Order_Product_Field = p.Order_Product();
					String Actual_Order_Product = Order_Product_Field.getText().trim();
					Actual_Order_Details.put("Product Name", Actual_Order_Product);
					WebElement Order_Total_Field = p.Order_Total();
					String Actual_Order_Total = Order_Total_Field.getText().trim();
					Actual_Order_Details.put("Total", Actual_Order_Total);

				}

				if(Checkout_Only == false){

					Actual_Order_Details = Order_Details_Collector();

				}

				System.out.println();
				System.out.println("---------------- ORDER DETAILS ----------------");
				System.out.println("Order Number : " + Actual_Order_Details.get("Order Number"));
				System.out.println("Product      : " + Actual_Order_Details.get("Product Name"));
				System.out.println("Total        : " + Actual_Order_Details.get("Total"));
				System.out.println("Result       : COLLECTION COMPLETED");

				Report_Listen.log_print_in_report().info("Order Details collected for Order: " + Actual_Order_Details.get("Order Number"));

				System.out.println();
				System.out.println("============================================================");
				System.out.println("                 STOREFRONT FLOW COMPLETED");
				System.out.println("============================================================");
				System.out.println("Product : " + Product_Name);
				System.out.println("Order   : " + Actual_Order_Details.get("Order Number"));
				System.out.println("Result  : PASS");

				Report_Listen.log_print_in_report().pass("Storefront flow completed for Product: " + Product_Name);

				break;

			}

			if(Medicine_Card.equals(Medicine_Cards.get(Medicine_Cards.size() - 1))){

				System.out.println();
				System.out.println("Result : FAIL");
				System.out.println("Reason : Product not found: " + Product_Name);

				Report_Listen.log_print_in_report().fail("Product not found: " + Product_Name);

				throw new NoSuchElementException("Product not found: " + Product_Name);

			}

		}

	}

}


   
    
   @Test(dataProvider="Storefront_Multiple_Product_Data")
    public void Multiple_Product_Choose(TreeMap<String,String> Patient_Data, List<TreeMap<String,String>> Product_Datas) throws Exception{

	StoreFront_Locaters p = new StoreFront_Locaters(d);
	Repeat rp = new Repeat(d);

	String First_Name = Patient_Data.get("First Name");
	String Last_Name = Patient_Data.get("Last Name");
	String Patient_Name = First_Name + " " + Last_Name;
	int Product_Count = Product_Datas.size();

	System.out.println();
	System.out.println("============================================================");
	System.out.println("              STOREFRONT MULTIPLE PRODUCT ORDER");
	System.out.println("============================================================");
	System.out.println("Patient           : " + Patient_Name);
	System.out.println("Expected Products : " + Product_Count);

	Report_Listen.log_print_in_report().info("Storefront Multiple Product Order | Patient: " + Patient_Name + " | Products: " + Product_Count);

	for(TreeMap<String,String> Product_Data : Product_Datas){

		String Product_Name = Product_Data.get("Product Name");
		String Proceed_To_Checkout_Value = Product_Data.get("Proceed to Checkout Directly");
		Boolean Proceed_To_Checkout_Directly = Boolean.parseBoolean(Proceed_To_Checkout_Value);

		System.out.println();
		System.out.println("---------------- ADD PRODUCT TO CART ----------------");
		System.out.println("Expected Product : " + Product_Name);

		Report_Listen.log_print_in_report().info("Adding product to cart | Product: " + Product_Name);

		Store_Front_lander();

		WebElement Prod_Section = p.Treatments_Product_Section();
		rp.movetoelement(Prod_Section);
		WebElement View_All = p.View_All_Treatment_Button();
		rp.movetoelement(View_All);
		View_All.click();
		rp.wait_for_invisibilty_of_theElement(View_All);
		WebElement Second_Page = p.Landed_in_second_page();
		Boolean Second_Page_Visibilty = rp.check_element_visibility(Second_Page, 3);
		WebElement Second_Treatment_List = p.Optional_Second_Treatment_List();
		Boolean Treatment_Grid = rp.check_element_visibility(Second_Treatment_List, 3);

		if(Second_Page_Visibilty == true && Treatment_Grid == true){

			rp.movetoelement(Second_Treatment_List);

			List<WebElement> Medicine_Cards = p.Treatment_Grid_Cards();
			int Medicine_Card_Count = Medicine_Cards.size();
			int Last_Medicine_Card_Index = Medicine_Card_Count - 1;
			WebElement Last_Medicine_Card = Medicine_Cards.get(Last_Medicine_Card_Index);

			for(WebElement Medicine_Card : Medicine_Cards){

				WebElement Medicine_Name_Heading = p.Treatment_Card_Name(Medicine_Card);
				String Medicine_Name = Medicine_Name_Heading.getText().trim();
				if(Medicine_Name.equalsIgnoreCase(Product_Name)){

					rp.movetoelement(Medicine_Card);
					WebElement Learn_More_Button = p.Treatment_Card_Learn_More(Medicine_Card);
					rp.movetoelement(Learn_More_Button);
					Learn_More_Button.click();

					System.out.println("Actual Product   : " + Medicine_Name);
					System.out.println("Result           : PASS");

					Report_Listen.log_print_in_report().pass("Product selected: " + Medicine_Name);

					if(Proceed_To_Checkout_Directly == true){

						WebElement Proceed_Button = p.Proceed_To_Checkout_Button();
						rp.movetoelement(Proceed_Button);
						Proceed_Button.click();

						List<WebElement> Checkout_Items_After_Add = p.Checkout_Line_Item_Names();
						Boolean Checkout_Page_Loaded = rp.check_element_visibility(Checkout_Items_After_Add, 10);

						if(Checkout_Page_Loaded == true){

							System.out.println();
							System.out.println("Action : Proceed to Checkout");
							System.out.println("Result : " + Product_Name + " added to cart");

							Report_Listen.log_print_in_report().pass("Proceed to Checkout clicked | Added to cart: " + Product_Name);
						}
						else{

							System.out.println();
							System.out.println("Result : FAIL");
							System.out.println("Reason : Checkout page did not load after Proceed to Checkout | Product: " + Product_Name);

							Report_Listen.log_print_in_report().fail("Checkout page did not load after Proceed to Checkout | Product: " + Product_Name);

							throw new IllegalStateException("Checkout page did not load after Proceed to Checkout | Product: " + Product_Name);
						}
					}

					if(Proceed_To_Checkout_Directly == false){

						WebElement Start_Assessment_Button = p.Start_Assessment_Button();
						Boolean Start_Assessment_Visibility = rp.check_element_visibility(Start_Assessment_Button, 5);

						if(Start_Assessment_Visibility == true){

							Pateint_Portal Patient_Portal = new Pateint_Portal();

							WebElement Start_Button = p.Optional_Start_Assessment_Buttons();
							rp.movetoelement(Start_Button);
							Start_Button.click();
							Patient_Portal.Fill_Five_Page_Intake_Form(Patient_Data, Product_Data, d);

							System.out.println();
							System.out.println("Action : Start Assessment filled");
							System.out.println("Result : " + Product_Name + " added to cart");

							Report_Listen.log_print_in_report().pass("Storefront assessment submitted | Added to cart: " + Product_Name);
						}
						else{

							WebElement Proceed_Button = p.Proceed_To_Checkout_Button();
							rp.movetoelement(Proceed_Button);
							Proceed_Button.click();

							List<WebElement> Checkout_Items_After_Add = p.Checkout_Line_Item_Names();
							Boolean Checkout_Page_Loaded = rp.check_element_visibility(Checkout_Items_After_Add, 10);

							if(Checkout_Page_Loaded == true){

								System.out.println();
								System.out.println("Action : Start Assessment not offered, the cart already has a product. Proceed to Checkout instead.");
								System.out.println("Result : " + Product_Name + " added to cart");

								Report_Listen.log_print_in_report().warning("Start Assessment not offered for " + Product_Name + " because the cart already has a product | Action: Proceed to Checkout | Intake: after checkout");
								Report_Listen.log_print_in_report().pass("Proceed to Checkout clicked | Added to cart: " + Product_Name);
							}
							else{

								System.out.println();
								System.out.println("Result : FAIL");
								System.out.println("Reason : Checkout page did not load after Proceed to Checkout | Product: " + Product_Name);

								Report_Listen.log_print_in_report().fail("Checkout page did not load after Proceed to Checkout | Product: " + Product_Name);

								throw new IllegalStateException("Checkout page did not load after Proceed to Checkout | Product: " + Product_Name);
							}
						}
					}

					break;
				}

				if(Medicine_Card.equals(Last_Medicine_Card)){

					System.out.println();
					System.out.println("Result : FAIL");
					System.out.println("Reason : Product not found: " + Product_Name);

					Report_Listen.log_print_in_report().fail("Product not found: " + Product_Name);

					throw new NoSuchElementException("Product not found: " + Product_Name);
				}
			}
		}
		else{

			System.out.println();
			System.out.println("Result : FAIL");
			System.out.println("Reason : Treatments list is not visible.");

			Report_Listen.log_print_in_report().fail("Treatments list is not visible | Product: " + Product_Name);

			throw new IllegalStateException("Treatments list is not visible | Product: " + Product_Name);
		}
	}

	System.out.println();
	System.out.println("---------------- CHECKOUT PRODUCTS ----------------");

	List<WebElement> Checkout_Line_Items = p.Checkout_Line_Item_Names();
	List<String> Checkout_Item_Names = new ArrayList<String>();

	for(WebElement Checkout_Line_Item : Checkout_Line_Items){

		String Checkout_Item_Name = Checkout_Line_Item.getText().trim();
		Checkout_Item_Names.add(Checkout_Item_Name);
	}

	for(TreeMap<String,String> Product_Data : Product_Datas){

		String Product_Name = Product_Data.get("Product Name");
		System.out.println();
		System.out.println("Expected Product : " + Product_Name);

		if(Checkout_Item_Names.contains(Product_Name)){

			System.out.println("In Checkout      : true");
			System.out.println("Result           : PASS");

			Report_Listen.log_print_in_report().pass("Product present in checkout: " + Product_Name);

			Treatment_Variant_Selector(Product_Data);
		}
		else{

			System.out.println("In Checkout      : false");
			System.out.println("Result           : FAIL");

			Report_Listen.log_print_in_report().fail("Product missing from checkout: " + Product_Name + " | Checkout items: " + Checkout_Item_Names);

			throw new IllegalStateException("Product missing from checkout: " + Product_Name);
		}
	}

	int Last_Product_Index = Product_Count - 1;
	TreeMap<String,String> Last_Product_Data = Product_Datas.get(Last_Product_Index);

	System.out.println();
	System.out.println("---------------- CHECKOUT ----------------");
	System.out.println("Action : Enter Contact, Delivery and Payment Details");

	Report_Listen.log_print_in_report().info("Starting Storefront Checkout | Products: " + Product_Count);

	Checkout_Manager(Patient_Data, Last_Product_Data);

	TreeMap<String,String> Actual_Order_Details = Order_Details_Collector();
	String Order_Number = Actual_Order_Details.get("Order Number");
	String Order_Total = Actual_Order_Details.get("Total");

	System.out.println();
	System.out.println("============================================================");
	System.out.println("          STOREFRONT MULTIPLE PRODUCT FLOW COMPLETED");
	System.out.println("============================================================");
	System.out.println("Patient  : " + Patient_Name);
	System.out.println("Products : " + Product_Count);
	System.out.println("Order    : " + Order_Number);
	System.out.println("Total    : " + Order_Total);
	System.out.println("Result   : PASS");

	Report_Listen.log_print_in_report().pass("Storefront multiple product flow completed | Patient: " + Patient_Name + " | Products: " + Product_Count + " | Order: " + Order_Number);

	System.out.println();
	System.out.println("============================================================");
	System.out.println("         PATIENT PORTAL AND ADMIN CHECKS PER PRODUCT");
	System.out.println("============================================================");
	System.out.println("Patient  : " + Patient_Name);
	System.out.println("Products : " + Product_Count);

	Report_Listen.log_print_in_report().info("Patient portal and admin checks per product | Patient: " + Patient_Name + " | Products: " + Product_Count);

	Pateint_Portal Patient_Portal = new Pateint_Portal();
	Patient_Portal.d = d;
	Patient_Portal.Target_url = Target_url;

	Treatment_Module Treatment = new Treatment_Module();
	Treatment.d = d;
	Treatment.Target_url = Target_url;

	Side_menu_locaters Admin_Menu = new Side_menu_locaters(d);

	for(TreeMap<String,String> Product_Data : Product_Datas){

		String Product_Name = Product_Data.get("Product Name");

		System.out.println();
		System.out.println("---------------- PRODUCT CHECKS ----------------");
		System.out.println("Patient : " + Patient_Name);
		System.out.println("Product : " + Product_Name);

		Report_Listen.log_print_in_report().info("Product checks | Patient: " + Patient_Name + " | Product: " + Product_Name);

		Patient_Portal.Intake_form_filling(Patient_Data, Product_Data);

		d.navigate().to(Target_url);
		WebElement Dashboard_Before_Admin_Intake_Check = Admin_Menu.Greetings_text_Heading();
		String Dashboard_Greeting_Before_Admin_Intake_Check = Dashboard_Before_Admin_Intake_Check.getText().trim();

		System.out.println();
		System.out.println("Admin Dashboard : " + Dashboard_Greeting_Before_Admin_Intake_Check + " | Next: Admin intake form check");
		Report_Listen.log_print_in_report().info("Back on the admin dashboard after the patient portal | Next: Admin intake form check | Product: " + Product_Name);

		Treatment.Intake_form_Admin_Check(Patient_Data, Product_Data);

		d.navigate().to(Target_url);
		WebElement Dashboard_Before_Patient_Details_Check = Admin_Menu.Greetings_text_Heading();
		String Dashboard_Greeting_Before_Patient_Details_Check = Dashboard_Before_Patient_Details_Check.getText().trim();

		System.out.println();
		System.out.println("Admin Dashboard : " + Dashboard_Greeting_Before_Patient_Details_Check + " | Next: Admin patient details check");
		Report_Listen.log_print_in_report().info("Back on the admin dashboard | Next: Admin patient details check | Product: " + Product_Name);

		Treatment.Treatment_Patient_Details_Check(Patient_Data, Product_Data);

		d.navigate().to(Target_url);
		WebElement Dashboard_After_Patient_Details_Check = Admin_Menu.Greetings_text_Heading();
		String Dashboard_Greeting_After_Patient_Details_Check = Dashboard_After_Patient_Details_Check.getText().trim();

		System.out.println();
		System.out.println("Admin Dashboard : " + Dashboard_Greeting_After_Patient_Details_Check + " | Next: next product or end of the flow");
		Report_Listen.log_print_in_report().info("Back on the admin dashboard | Next: next product or end of the flow | Product done: " + Product_Name);

		System.out.println();
		System.out.println("Result  : Patient portal and admin checks passed for " + Product_Name);

		Report_Listen.log_print_in_report().pass("Product checks passed | Patient: " + Patient_Name + " | Product: " + Product_Name);

	}

	System.out.println();
	System.out.println("============================================================");
	System.out.println("              MULTIPLE PRODUCT FLOW COMPLETED");
	System.out.println("============================================================");
	System.out.println("Patient  : " + Patient_Name);
	System.out.println("Products : " + Product_Count);
	System.out.println("Order    : " + Order_Number);
	System.out.println("Result   : PASS");

	Report_Listen.log_print_in_report().pass("Multiple product flow completed | Patient: " + Patient_Name + " | Products: " + Product_Count + " | Order: " + Order_Number);

}



   public void Checkout_Manager(TreeMap<String,String> Patient_Data, TreeMap<String,String> Product_Data){

	StoreFront_Locaters p = new StoreFront_Locaters(d);
	Repeat rp = new Repeat(d);

	String Product_Name = Product_Data.get("Product Name");
	String First_Name = Patient_Data.get("First Name");
	String Last_Name = Patient_Data.get("Last Name");
	String Email = Patient_Data.get("Email");
	String Phone = Patient_Data.get("Phone");
	String Address = Patient_Data.get("Address");
	String City = Patient_Data.get("City");
	String State = Patient_Data.get("Delivery State");
	String Zipcode = Patient_Data.get("Zipcode");
	String Card_Number = Patient_Data.get("Card Number");
	String Expiry = Patient_Data.get("Expiry Date");
	String CVV = Patient_Data.get("Security Code");

	System.out.println();
	System.out.println("============================================================");
	System.out.println("                     STOREFRONT CHECKOUT");
	System.out.println("============================================================");
	System.out.println("Product : " + Product_Name);

	Report_Listen.log_print_in_report().info("Starting checkout for: " + Product_Name);

	for(int Attempt=1; Attempt<=2; Attempt++){

		System.out.println();
		System.out.println("---------------- CHECKOUT ATTEMPT " + Attempt + " ----------------");

		Report_Listen.log_print_in_report().info("Checkout Attempt: " + Attempt + " | Product: " + Product_Name);

		// Existing Checkout Error Check
		List<WebElement> Retryable_Errors = p.Checkout_Retryable_Errors();
		Boolean Checkout_Error = rp.check_element_visibility(Retryable_Errors, 1);

		if(Checkout_Error && Attempt==1){

			System.out.println();
			System.out.println("Checkout Error : Detected");
			System.out.println("Action         : Hard Refresh");

			Report_Listen.log_print_in_report().warning("Checkout error detected before submission. Refreshing checkout page.");

			rp.Hard_Refresh();
		}

		p.Address_Field();

		Retryable_Errors = p.Checkout_Retryable_Errors();
		Checkout_Error = rp.check_element_visibility(Retryable_Errors, 1);

		if(Checkout_Error){

			Retryable_Errors = p.Checkout_Retryable_Errors();
			WebElement First_Retryable_Error = Retryable_Errors.get(0);
			String Error_Message = First_Retryable_Error.getText().trim();

			System.out.println();
			System.out.println("Result : FAIL");
			System.out.println("Reason : " + Error_Message);

			Report_Listen.log_print_in_report().fail("Checkout error remains active: " + Error_Message);

			throw new IllegalStateException("Checkout cannot proceed: " + Error_Message);
		}

		// Treatment Variant and Subscription Selection
		Treatment_Variant_Selector(Product_Data);

		// Contact Information
		WebElement Email_Field = p.Checkout_Email();
		WebElement Phone_Field = p.Checkout_Phone();
		WebElement First_Name_Field = p.Checkout_First_Name();
		WebElement Last_Name_Field = p.Checkout_Last_Name();

		System.out.println();
		System.out.println("---------------- CONTACT INFORMATION ----------------");

		// After a storefront intake, checkout already has email, phone, first name and last name filled, so a prefilled field is not entered again.
		String Prefilled_Email = Email_Field.getDomProperty("value").trim();
		if(Prefilled_Email.equalsIgnoreCase(Email)){
			System.out.println("Prefilled  : Email");
			Report_Listen.log_print_in_report().info("Checkout Email prefilled by the storefront intake | Not entered again");
		}
		else{
			rp.movetoelement(Email_Field);
			Email_Field.clear();
			Email_Field.sendKeys(Email);
		}

		String Prefilled_Phone = Phone_Field.getDomProperty("value").replaceAll("\\D", "");
		if(Prefilled_Phone.contains(Phone)){
			System.out.println("Prefilled  : Phone");
			Report_Listen.log_print_in_report().info("Checkout Phone prefilled by the storefront intake | Not entered again");
		}
		else{
			rp.movetoelement(Phone_Field);
			Phone_Field.clear();
			Phone_Field.sendKeys(Phone);
		}

		String Prefilled_First_Name = First_Name_Field.getDomProperty("value").trim();
		if(Prefilled_First_Name.equals(First_Name)){
			System.out.println("Prefilled  : First Name");
			Report_Listen.log_print_in_report().info("Checkout First Name prefilled by the storefront intake | Not entered again");
		}
		else{
			rp.movetoelement(First_Name_Field);
			First_Name_Field.clear();
			First_Name_Field.sendKeys(First_Name);
		}

		String Prefilled_Last_Name = Last_Name_Field.getDomProperty("value").trim();
		if(Prefilled_Last_Name.equals(Last_Name)){
			System.out.println("Prefilled  : Last Name");
			Report_Listen.log_print_in_report().info("Checkout Last Name prefilled by the storefront intake | Not entered again");
		}
		else{
			rp.movetoelement(Last_Name_Field);
			Last_Name_Field.clear();
			Last_Name_Field.sendKeys(Last_Name);
		}

		System.out.println();
		System.out.println("First Name : " + First_Name);
		System.out.println("Last Name  : " + Last_Name);
		System.out.println("Email      : " + Email);
		System.out.println("Phone      : " + Phone);
		System.out.println("Result     : PASS");

		Report_Listen.log_print_in_report().pass("Checkout contact information entered successfully.");

		// Delivery Information
		WebElement Address_Field = p.Address_Field();
		WebElement City_Field = p.City_Field();
		WebElement State_Dropdown = p.State_Dropdown();
		WebElement Zipcode_Field = p.Zipcode_Field();

		System.out.println();
		System.out.println("---------------- DELIVERY DETAILS ----------------");

		rp.movetoelement(Address_Field);
		Address_Field.clear();
		Address_Field.sendKeys(Address);

		rp.movetoelement(City_Field);
		City_Field.clear();
		City_Field.sendKeys(City);

		rp.movetoelement(State_Dropdown);
		Select State_Select = new Select(State_Dropdown);
		State_Select.selectByVisibleText(State);

		rp.movetoelement(Zipcode_Field);
		Zipcode_Field.clear();
		Zipcode_Field.sendKeys(Zipcode);

		System.out.println();
		System.out.println("Address : " + Address);
		System.out.println("City    : " + City);
		System.out.println("State   : " + State);
		System.out.println("Zipcode : " + Zipcode);
		System.out.println("Result  : PASS");

		Report_Listen.log_print_in_report().pass("Checkout delivery details entered successfully.");

		// Payment Information
		WebElement Card_num = p.Card_Number();
		WebElement Expiry_Date = p.expiry_date();
		WebElement Security_Code = p.Security_Code();

		System.out.println();
		System.out.println("---------------- PAYMENT DETAILS ----------------");

		rp.movetoelement(Card_num);
		Card_num.clear();
		Card_num.sendKeys(Card_Number);

		rp.movetoelement(Expiry_Date);
		Expiry_Date.clear();
		Expiry_Date.sendKeys(Expiry);

		rp.movetoelement(Security_Code);
		Security_Code.clear();
		Security_Code.sendKeys(CVV);

		System.out.println();
		System.out.println("Payment Method : Credit Card");
		System.out.println("Card Details   : Entered");
		System.out.println("Result         : PASS");

		Report_Listen.log_print_in_report().pass("Checkout payment details entered successfully.");

		// Required Agreements
		List<WebElement> Checkboxes = p.Agree_Checkboxes();

		for(WebElement Checkbox : Checkboxes){

			WebElement Checkbox_Input = Checkbox.findElement(By.xpath(".//input[@type='checkbox']"));

			if(!Checkbox_Input.isSelected()){
				rp.movetoelement(Checkbox);
				Checkbox.click();
			}
		}

		System.out.println();
		System.out.println("---------------- AGREEMENTS ----------------");
		System.out.println("Result : COMPLETED");

		Report_Listen.log_print_in_report().pass("Required agreements selected successfully.");

		// Submit Checkout
		WebElement Pay_Button = p.Checkout_Pay_Button();

		rp.movetoelement(Pay_Button);
		
		Pay_Button.click();

		System.out.println();
		System.out.println("---------------- ORDER CONFIRMATION ----------------");

		Retryable_Errors = p.Checkout_Retryable_Errors();
		Checkout_Error = rp.check_element_visibility(Retryable_Errors, 1);
       
		if(Checkout_Error){

			Retryable_Errors = p.Checkout_Retryable_Errors();
			WebElement First_Retryable_Error = Retryable_Errors.get(0);
			String Error_Message = First_Retryable_Error.getText().trim();

			System.out.println();
			System.out.println("Result : WARNING");
			System.out.println("Reason : " + Error_Message);

			Report_Listen.log_print_in_report().warning("Checkout submission failed: " + Error_Message);

			if(Attempt==2){

				Report_Listen.log_print_in_report().fail("Checkout failed after retry: " + Error_Message);

				throw new IllegalStateException("Checkout retry failed: " + Error_Message);
			}

			System.out.println();
			System.out.println("Action : Hard Refresh and retry checkout");

			rp.Hard_Refresh(); 
		}
		else{

			// Post-order upsell: after payment the storefront can show one or more /upsell/ offers before the Thank You page. No Thanks keeps the order to the tested product.
			List<WebElement> Upsell_No_Thanks_Buttons = p.Upsell_No_Thanks_Buttons();
			Boolean Upsell_Visibility = rp.check_element_visibility(Upsell_No_Thanks_Buttons, 2);
			int Upsell_Count = 0;
			int Upsell_Limit = 5;

			while(Upsell_Visibility == true && Upsell_Count < Upsell_Limit){

				Upsell_Count++;

				WebElement Upsell_No_Thanks_Button = Upsell_No_Thanks_Buttons.get(0);
				Boolean Upsell_No_Thanks_Button_Visibility = rp.check_element_visibility(Upsell_No_Thanks_Button, 5);
				Assert.assertTrue(Upsell_No_Thanks_Button_Visibility == true, "Upsell No Thanks button is not visible | Offer: " + Upsell_Count);

				rp.movetoelement(Upsell_No_Thanks_Button);
				Upsell_No_Thanks_Button.click();
				rp.wait_for_invisibilty_of_theElement(Upsell_No_Thanks_Button); // No Thanks is a form post: wait until this offer page has gone before checking for the next offer.

				System.out.println();
				System.out.println("---------------- UPSELL OFFER " + Upsell_Count + " ----------------");
				System.out.println("Action : No Thanks");
				System.out.println("Result : PASS");

				Report_Listen.log_print_in_report().pass("Upsell offer " + Upsell_Count + " declined with No Thanks | Product: " + Product_Name);

				Upsell_Visibility = rp.check_element_visibility(Upsell_No_Thanks_Buttons, 1);
			}

			try{

				WebElement Thank_You_Message = p.Thank_You_Message();

				String Expected_Message = "Thank you, " + First_Name + "!";
				String Actual_Message = Thank_You_Message.getText().trim();

				System.out.println();
				System.out.println("Expected : " + Expected_Message);
				System.out.println("Actual   : " + Actual_Message);

				if(!Actual_Message.equalsIgnoreCase(Expected_Message)){

					System.out.println("Result : FAIL");

					Report_Listen.log_print_in_report().fail("Order confirmation mismatch. Expected: " + Expected_Message + " | Actual: " + Actual_Message);

					throw new IllegalStateException("Order confirmation validation failed.");
				}

				System.out.println();
				System.out.println("Result  : PASS");
				System.out.println("Status  : Order submitted successfully");
				System.out.println("Attempt : " + Attempt);

				Report_Listen.log_print_in_report().pass("Order confirmation validated: " + Actual_Message);
				Report_Listen.log_print_in_report().pass("Storefront checkout completed for: " + Product_Name);

				return;
			}
			catch(org.openqa.selenium.TimeoutException e){

				Retryable_Errors = p.Checkout_Retryable_Errors();
				Checkout_Error = rp.check_element_visibility(Retryable_Errors, 2);

				if(!Checkout_Error){

					Report_Listen.log_print_in_report().fail("Checkout result could not be confirmed for: " + Product_Name);

					throw new IllegalStateException("Checkout confirmation not received. Verify order status before retrying.", e);
				}

				if(Attempt==2){

					Report_Listen.log_print_in_report().fail("Checkout error remains active after retry.");

					throw new IllegalStateException("Checkout retry failed.", e);
				}

				System.out.println();
				System.out.println("Action : Refresh checkout and retry once");

				rp.Hard_Refresh();
			}
		} 
	} 
}






public TreeMap<String, String> Order_Details_Collector(){

	StoreFront_Locaters p = new StoreFront_Locaters(d);
	Repeat rp = new Repeat(d);

	TreeMap<String, String> Order_Details = new TreeMap<String, String>();

	System.out.println();
	System.out.println("============================================================");
	System.out.println("                  ORDER DETAILS COLLECTION");
	System.out.println("============================================================");

	Report_Listen.log_print_in_report().info("Starting Order Details Collection.");

	// Order Confirmation Elements
	WebElement Order_Number = p.Order_Number();
	WebElement Thank_You_Message = p.Thank_You_Message();
	WebElement Order_Status = p.Order_Status();
	WebElement Doctor_Review_Status = p.Doctor_Review_Status();
	WebElement Prescription_Status = p.Prescription_Status();

	// Customer and Address Elements
	WebElement Order_Email = p.Order_Email();
	WebElement Order_Phone = p.Order_Phone();
	WebElement Payment_Method = p.Payment_Method();
	WebElement Shipping_Address = p.Shipping_Address();
	WebElement Billing_Address = p.Billing_Address();

	// Product and Payment Summary Elements
	WebElement Order_Product = p.Order_Product();
	WebElement Order_Quantity = p.Order_Quantity();
	WebElement Order_Item_Price = p.Order_Item_Price();
	WebElement Order_Subtotal = p.Order_Subtotal();
	WebElement Consultation_Fee = p.Consultation_Fee();
	WebElement Order_Total = p.Order_Total();
	WebElement Payment_Notice = p.Payment_Notice();

	// Collect Order Confirmation
	rp.movetoelement(Order_Status);

	Order_Details.put("Order Number", Order_Number.getText().trim());
	Order_Details.put("Thank You Message", Thank_You_Message.getText().trim());
	Order_Details.put("Order Status", Order_Status.getText().trim());
	Order_Details.put("Doctor Review Status", Doctor_Review_Status.getText().trim());
	Order_Details.put("Prescription Status", Prescription_Status.getText().trim());

	// Collect Customer and Address Details
	rp.movetoelement(Order_Email);

	Order_Details.put("Email", Order_Email.getText().trim());
	Order_Details.put("Phone", Order_Phone.getText().trim());
	Order_Details.put("Payment Method", Payment_Method.getText().trim());
	Order_Details.put("Shipping Address", Shipping_Address.getText().trim());
	Order_Details.put("Billing Address", Billing_Address.getText().trim());

	// Collect Product Details
	rp.movetoelement(Order_Product);

	Order_Details.put("Product Name", Order_Product.getText().trim());
	Order_Details.put("Quantity", Order_Quantity.getText().trim());
	Order_Details.put("Item Price", Order_Item_Price.getText().trim());

	// Collect Order Payment Details
	rp.movetoelement(Order_Total);

	Order_Details.put("Subtotal", Order_Subtotal.getText().trim());
	Order_Details.put("Consultation Fee", Consultation_Fee.getText().trim());
	Order_Details.put("Total", Order_Total.getText().trim());
	Order_Details.put("Payment Notice", Payment_Notice.getText().trim());

	System.out.println();
	System.out.println("---------------- COLLECTED ORDER DETAILS ----------------");
	System.out.println("Order Number        : " + Order_Details.get("Order Number"));
	System.out.println("Product             : " + Order_Details.get("Product Name"));
	System.out.println("Quantity            : " + Order_Details.get("Quantity"));
	System.out.println("Total               : " + Order_Details.get("Total"));
	System.out.println("Order Status        : " + Order_Details.get("Order Status"));
	System.out.println("Doctor Review       : " + Order_Details.get("Doctor Review Status"));
	System.out.println("Prescription Status : " + Order_Details.get("Prescription Status"));
	System.out.println("Fields Collected    : " + Order_Details.size());
	System.out.println("Result              : COLLECTION COMPLETED");

	Report_Listen.log_print_in_report().info("Order Number: " + Order_Details.get("Order Number"));
	Report_Listen.log_print_in_report().info("Product: " + Order_Details.get("Product Name"));
	Report_Listen.log_print_in_report().info("Total: " + Order_Details.get("Total"));
	Report_Listen.log_print_in_report().info("Order details collected successfully. Fields: " + Order_Details.size());

	return Order_Details;
}




public void Treatment_Variant_Selector(TreeMap<String, String> Form_Data){

	StoreFront_Locaters p = new StoreFront_Locaters(d);
	Repeat rp = new Repeat(d);

	String Product_Name = Form_Data.get("Product Name");
	String Expected_Variant = Form_Data.get("Treatment Variant");
	String Expected_Subscription = Form_Data.get("Subscription Type");

	List<WebElement> Treatment_Plan_Options = p.Optional_Treatment_Plan_Options();
	Boolean Variant_Presence = rp.check_element_visibility(Treatment_Plan_Options, 2);

	if(!Variant_Presence){

		System.out.println();
		System.out.println("---------------- TREATMENT VARIANT ----------------");
		System.out.println("Product : " + Product_Name);
		System.out.println("Variant : Not available");
		System.out.println("Action  : Continue checkout");

		Report_Listen.log_print_in_report().info("No treatment variant panel displayed for: " + Product_Name + ". Continuing checkout.");

		return;
	}

	if(Expected_Variant.isBlank()){

		System.out.println();
		System.out.println("Treatment Variant : Keeping default selection");

		Report_Listen.log_print_in_report().info("No treatment variant supplied for: " + Product_Name + ". Keeping default selection.");

		return;
	}

	List<WebElement> Treatment_Plans = p.Optional_Treatment_Plan_Options();

	System.out.println();
	System.out.println("---------------- TREATMENT VARIANT SELECTION ----------------");
	System.out.println("Product          : " + Product_Name);
	System.out.println("Expected Variant : " + Expected_Variant);

	for(WebElement Treatment_Plan : Treatment_Plans){

		WebElement Variant_Label = Treatment_Plan.findElement(By.xpath(".//span[contains(@class,'block') and contains(@class,'font-semibold')]"));

		String Actual_Variant = Variant_Label.getText().trim();
		String Normalized_Expected_Variant = Expected_Variant.replaceAll("[,\\s]+$", "");
		String Normalized_Actual_Variant = Actual_Variant.replaceAll("[,\\s]+$", "");

		if(Normalized_Actual_Variant.equalsIgnoreCase(Normalized_Expected_Variant)){

			String Actual_Billing = Treatment_Plan.findElement(By.xpath(".//span[contains(@class,'block') and contains(@class,'text-muted')]")).getText().trim();

			if(!"true".equalsIgnoreCase(Treatment_Plan.getAttribute("aria-pressed"))){

				rp.movetoelement(Treatment_Plan);
				Treatment_Plan.click();
			}

			System.out.println();
			System.out.println("Actual Variant   : " + Actual_Variant);
			System.out.println("Admin Mapping    : " + Expected_Subscription);
			System.out.println("Storefront Label : " + Actual_Billing);
			System.out.println("Result           : PASS");

			Report_Listen.log_print_in_report().pass("Treatment variant selected successfully: " + Product_Name + " | " + Actual_Variant);

			if(Expected_Subscription.contains("Recurring") && Actual_Billing.equalsIgnoreCase("Billed once")){

				System.out.println();
				System.out.println("WARNING : Storefront billing label differs from Admin subscription mapping.");

				Report_Listen.log_print_in_report().warning("Subscription display mismatch for " + Product_Name + " | " + Actual_Variant + ". Admin: " + Expected_Subscription + " | Storefront: " + Actual_Billing);
			}

			return;
		}
	}

	Report_Listen.log_print_in_report().fail("Requested treatment variant not found: " + Product_Name + " | " + Expected_Variant);

	throw new IllegalStateException("Requested treatment variant not found: " + Expected_Variant);
}


	
	
	
	
	
}

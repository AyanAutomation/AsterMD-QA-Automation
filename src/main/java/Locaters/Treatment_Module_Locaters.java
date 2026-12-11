package Locaters;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import Repeatative_codes.Repeat;

public class Treatment_Module_Locaters extends Repeat{
	
	

	
	
	
	

    @FindBy(xpath="//div[@class='ant-tabs-nav-list']")
	private WebElement Top_Navigation_bar; 
    @FindBy(xpath="//tbody//tr[@class='ant-table-row ant-table-row-level-0']")
	private List<WebElement> Rows; 
    @FindBy(xpath="//h1[text()='Treatments']")
	public WebElement Landed_In_Treatment_Module; 
    @FindBy(xpath="//div[@id='patient-details']//h2[normalize-space()='Patient Details']")
    private WebElement Admin_Patient_Details_Title;
    @FindBy(xpath="//div[@id='patient-details']//span[normalize-space()='First Name']/following-sibling::span[1]")
    private WebElement Admin_Patient_First_Name;
    @FindBy(xpath="//div[@id='patient-details']//span[normalize-space()='Last Name']/following-sibling::span[1]")
    private WebElement Admin_Patient_Last_Name;
    @FindBy(xpath="//div[@id='patient-details']//span[normalize-space()='Email']/following-sibling::span[1]")
    private WebElement Admin_Patient_Email;
    @FindBy(xpath="//div[@id='patient-details']//span[normalize-space()='Email']/following-sibling::span[1]//*[local-name()='svg' and contains(concat(' ', normalize-space(@class), ' '), ' lucide-info ')]")
    private WebElement Admin_Email_Info_Icon;
    @FindBy(xpath="//div[contains(concat(' ', normalize-space(@class), ' '), ' ant-tooltip ') and not(contains(concat(' ', normalize-space(@class), ' '), ' ant-tooltip-hidden '))]//span[contains(concat(' ', normalize-space(@class), ' '), ' text-break ') and contains(normalize-space(.), '@')]")
    private WebElement Admin_Email_Tooltip;
    @FindBy(xpath="//div[@id='patient-details']//span[normalize-space()='Phone']/following-sibling::span[1]")
    private WebElement Admin_Patient_Phone;
    @FindBy(xpath="//div[@id='patient-details']//span[normalize-space()='Date of Birth']/following-sibling::span[1]")
    private WebElement Admin_Patient_DOB;
    @FindBy(xpath="//div[@id='patient-details']//span[normalize-space()='Gender']/following-sibling::span[1]")
    private WebElement Admin_Patient_Gender;
    @FindBy(xpath="//div[@id='patient-details']//span[normalize-space()='Height']/following-sibling::span[1]")
    private WebElement Admin_Patient_Height;
    @FindBy(xpath="//div[@id='patient-details']//span[normalize-space()='Weight']/following-sibling::span[1]")
    private WebElement Admin_Patient_Weight;
    @FindBy(xpath="//div[@id='patient-details']//span[normalize-space()='Medications']/following-sibling::span[1]")
    private WebElement Admin_Patient_Medications;
    @FindBy(xpath="(//div[@class='ant-card-body'])[1]//div[contains(@class,'ant-row css')]//div[contains(@class,'mb-20 ant-flex css') and contains(@style,'gap: ') and .//span[contains(@class,'text-muted font-') and contains(@class,'__detailLabel')]]")
	private List<WebElement> Admin_Patient_Details_Rows;
    @FindBy(xpath="//div[@class='ant-card-body']")
	private List<WebElement> Treatment_Details_cards ; 
    @FindBy(xpath="//div[@role='tooltip' and contains(@class,'ant-tooltip-container') and not(ancestor::div[contains(@class,'ant-tooltip-hidden')])]")
	private WebElement Admin_Case_ID_Tooltip;
    @FindBy(xpath="//span[text()='Intake Form']/../../../..")
	private WebElement Intake_popup_form;
    @FindBy(xpath="//h2[normalize-space(text())='Intake Forms']/ancestor::div[@class='ant-card-body'][1]")
	private WebElement Intake_Forms_Card; 
    @FindBy(xpath="//h2[normalize-space(text())='Intake Forms']/ancestor::div[@class='ant-card-body'][1]//tr[contains(@class,'ant-table-row ant-table-row-level-0')]")
	private List<WebElement> Intake_Form_Rows; 
    @FindBy(xpath="//span[text()='Intake Form']/../../../..//div[contains(@class,'ant-flex-align-flex-start')]")
	private List<WebElement> Intake_Popup_Rows; /*
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; 
    @FindBy(xpath="")
	private WebElement ; */
	
	
	public Treatment_Module_Locaters(WebDriver d){
	super(d);	
	PageFactory.initElements(d, this);}

	
	public WebElement Top_Navigation_bar(){
	wait_for_theElement(Top_Navigation_bar);
	return Top_Navigation_bar;} 

    public List<WebElement> Rows(){
    check_element_visibility(Rows,8);
	return Rows;}
	public List<WebElement> Treatment_Row_Text_Cells(WebElement Row){
	List<WebElement> Treatment_Row_Text_Cells = Row.findElements(By.xpath(".//td//span[contains(@class,'text-dark')]"));
	return Treatment_Row_Text_Cells;}
	public WebElement Row_View_Button(WebElement Row){
	WebElement Row_View_Button = Row.findElement(By.xpath(".//span[@class='ant-btn-icon']/.."));
	return Row_View_Button;}
    
	public WebElement Admin_Patient_Details_Title(){
	Boolean Visible = check_element_visibility(Admin_Patient_Details_Title, 9);
	if(Visible){
		return Admin_Patient_Details_Title;
	}
	else{
		throw new IllegalStateException("Admin Patient Details section is not visible.");
	}
}
	public List<WebElement> Admin_Patient_Details_Rows(){
	return Admin_Patient_Details_Rows;}
	public List<WebElement> Admin_Patient_Details_Rows(WebElement Patient_Details_Card){
	List<WebElement> Admin_Patient_Details_Rows = Patient_Details_Card.findElements(By.xpath(".//div[contains(@class,'ant-row css')]//div[contains(@class,'mb-20 ant-flex css') and contains(@style,'gap: ') and .//span[contains(@class,'text-muted font-') and contains(@class,'__detailLabel')]]"));
	return Admin_Patient_Details_Rows;}
	public WebElement Admin_Patient_Details_Label(WebElement Patient_Details_Row){
	WebElement Admin_Patient_Details_Label = Patient_Details_Row.findElement(By.xpath(".//span[contains(@class,'text-muted font-') and contains(@class,'__detailLabel')]"));
	wait_for_theElement(Admin_Patient_Details_Label);
	return Admin_Patient_Details_Label;}
	public WebElement Admin_Patient_Details_Value(WebElement Patient_Details_Row){
	WebElement Admin_Patient_Details_Value = Patient_Details_Row.findElement(By.xpath(".//span[contains(@class,'text-dark')]"));
	return Admin_Patient_Details_Value;}
	public WebElement Admin_Patient_First_Name(){
	Boolean Visible = check_element_visibility(Admin_Patient_First_Name, 5);
	if(Visible){
		return Admin_Patient_First_Name;
	}
	else{
		throw new IllegalStateException("Admin Patient First Name is not visible.");
	}
}
	public WebElement Admin_Patient_Last_Name(){
	Boolean Visible = check_element_visibility(Admin_Patient_Last_Name, 5);
	if(Visible){
		return Admin_Patient_Last_Name;
	}
	else{
		throw new IllegalStateException("Admin Patient Last Name is not visible.");
	}
}
	public WebElement Admin_Patient_Email(){
	Boolean Visible = check_element_visibility(Admin_Patient_Email, 5);
	if(Visible){
		return Admin_Patient_Email;
	}
	else{
		throw new IllegalStateException("Admin Patient Email is not visible.");
	}
}
	public WebElement Admin_Email_Info_Icon(){
	wait_for_theElement(Admin_Email_Info_Icon);
	return Admin_Email_Info_Icon;}
	public WebElement Admin_Email_Tooltip(){
	wait_for_theElement(Admin_Email_Tooltip);
	return Admin_Email_Tooltip;}
	public WebElement Admin_Patient_Phone(){
	Boolean Visible = check_element_visibility(Admin_Patient_Phone, 5);
	if(Visible){
		return Admin_Patient_Phone;
	}
	else{
		throw new IllegalStateException("Admin Patient Phone is not visible.");
	}
}
	public WebElement Admin_Patient_DOB(){
	Boolean Visible = check_element_visibility(Admin_Patient_DOB, 5);
	if(Visible){
		return Admin_Patient_DOB;
	}
	else{
		throw new IllegalStateException("Admin Patient Date of Birth is not visible.");
	}
}
	public WebElement Admin_Patient_Gender(){
	Boolean Visible = check_element_visibility(Admin_Patient_Gender, 5);
	if(Visible){
		return Admin_Patient_Gender;
	}
	else{
		throw new IllegalStateException("Admin Patient Gender is not visible.");
	}
}
	public WebElement Admin_Patient_Height(){
	Boolean Visible = check_element_visibility(Admin_Patient_Height, 5);
	if(Visible){
		return Admin_Patient_Height;
	}
	else{
		throw new IllegalStateException("Admin Patient Height is not visible.");
	}
}
	public WebElement Admin_Patient_Weight(){
	Boolean Visible = check_element_visibility(Admin_Patient_Weight, 5);
	if(Visible){
		return Admin_Patient_Weight;
	}
	else{
		throw new IllegalStateException("Admin Patient Weight is not visible.");
	}
}
	public WebElement Admin_Patient_Medications(){
	Boolean Visible = check_element_visibility(Admin_Patient_Medications, 5);
	if(Visible){
		return Admin_Patient_Medications;
	}
	else{
		throw new IllegalStateException("Admin Patient Medications is not visible.");
	}
}
    public List<WebElement> Treatment_Details_cards(){
	wait_for_theElement(Treatment_Details_cards);
	return Treatment_Details_cards;} 
	public WebElement Intake_popup_form(){
	wait_for_theElement(Intake_popup_form);
	return Intake_popup_form;}
	public WebElement Admin_Case_ID_Tooltip(){
	wait_for_theElement(Admin_Case_ID_Tooltip);
	return Admin_Case_ID_Tooltip;}
	public WebElement Intake_Forms_Card(){
	wait_for_theElement(Intake_Forms_Card);
	return Intake_Forms_Card;}
	public List<WebElement> Intake_Popup_Values(WebElement Intake_Popup_Row){
	List<WebElement> Intake_Popup_Values = Intake_Popup_Row.findElements(By.xpath(".//span[contains(@class,'text-break')]"));
	return Intake_Popup_Values;} 
	public List<WebElement> Intake_Form_Rows(){
	return Intake_Form_Rows;}
	public List<WebElement> Intake_Popup_Rows(){
	return Intake_Popup_Rows;} /*
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;} public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}  */

}

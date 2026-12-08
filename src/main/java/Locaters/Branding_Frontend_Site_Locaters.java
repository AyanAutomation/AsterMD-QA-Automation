package Locaters;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import Repeatative_codes.Repeat;

public class Branding_Frontend_Site_Locaters extends Repeat{
	
	
	
	
    @FindBy(xpath="//nav//a[@aria-label='AsterMD home']")
	public WebElement Home_Page_land_confirmation; 
    @FindBy(id="register")
	private WebElement Footer_form_section;
    @FindBy(xpath="//button[@type='submit']")
	private WebElement Submit_Button; 
    @FindBy(xpath="//div[contains(@class,'contactform-success')]")
	public WebElement Success_Toast; 
    @FindBy(xpath="//p[contains(@id,'-error')]")
	public List<WebElement> Field_Errors;  
    @FindBy(xpath="//div[contains(@class,'cookie-consent-card')]//a[normalize-space()='Reject Optional']")
	public WebElement Demo_Cookie_Reject_Optional;; 
    @FindBy(id="email-error")
	public WebElement Demo_Email_Error_Message;
    @FindBy(xpath="(//form[contains(@class,'register-form')]//p[contains(@id,'-error') or contains(@class,'text-orange')])[1]")
 	private WebElement Demo_Any_Validation_Error; 
    @FindBy(xpath="//div[contains(@class,'relative inline-flex items-center')]")
	public WebElement Mail_flag; 
    @FindBy(xpath="//form[contains(@class,'register-form')]//*[@aria-label='Checking email']")
	private WebElement Email_Checking_Spinner; /*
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
	*/
	
	
	public Branding_Frontend_Site_Locaters(WebDriver d){
	super(d);	
	PageFactory.initElements(d, this);}

	
	public WebElement Footer_form_section(){
	wait_for_theElement(Footer_form_section);
	return Footer_form_section;} 
	public List<WebElement> inputs(WebElement Form){
	List<WebElement> inputs = Form.findElements(By.xpath(".//input"));
	wait_for_theElement(inputs);
	return inputs;}
	public WebElement Message_field(WebElement Form){
	WebElement TextArea =Form.findElement(By.xpath(".//textarea"));
	wait_for_theElement(TextArea);
	return TextArea;}
	public WebElement Submit_Button(){
	wait_for_theElement(Submit_Button);
	return Submit_Button;} 
	public WebElement Demo_Cookie_Reject_Optional(){
	wait_for_theElement(Demo_Cookie_Reject_Optional);
	return Demo_Cookie_Reject_Optional;}
	public WebElement Demo_Email_Error_Message(){
	wait_for_theElement(Demo_Email_Error_Message);
	return Demo_Email_Error_Message;}
	public WebElement Demo_Any_Validation_Error(){
	wait_for_theElement(Demo_Any_Validation_Error);
	return Demo_Any_Validation_Error;} 
	public WebElement Mail_flag(){
	return Mail_flag;}
	public WebElement Email_Checking_Spinner(){
	return Email_Checking_Spinner;} /*
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	public WebElement (){
	wait_for_theElement();
	return ;}
	*/

}

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Scanner;

public class Benefits implements Serializable{
	private String employee;
	// Constructor with all parameters
	private double wage;
	private String healthInsurance;
	private int PTO;
	private int sickDays;
	private boolean has401k;
	private String otherBenefits;
	
	public Benefits(String employee, double wage, String healthInsurance, 
	                int PTO, int sickDays, boolean has401k, String otherBenefits) {
	this.employee = employee;
	this.wage = wage;
	this.healthInsurance = healthInsurance;
	this.PTO = PTO;
	this.sickDays = sickDays;
	this.has401k = has401k;
	this.otherBenefits = otherBenefits;
	} 
	

	// Maybe add a "minimal" constructor for new employees
	public Benefits(String employee) {
	    this.employee = employee;
	    this.wage = 16.25;
	    this.healthInsurance = "Basic HMO";
	    this.PTO = 13;
	    this.sickDays = 29;
	    this.has401k = false;
	    this.otherBenefits = "Vision Insurance %n (Unpaid) Bereavement Leave %n ";
	}
	
	public void showBenefits() {
		System.out.println("\n=== Your Benefits Package ===");
		System.out.println("Hourly wage: $" + String.format("%.2f", wage));
		System.out.println("Health Insurance: " + healthInsurance);
		System.out.println("Vacation Days: " + PTO + " days per year");
		System.out.println("Sick days: " + sickDays + " days per year");
		System.out.println("401(k) Plan: " + (has401k ? "Employer-Matched" : "None"));
		System.out.println("Other benefits " + otherBenefits);
		System.out.println("==============================\n");
	}
	public void setWage(double wage) {
		this.wage = wage;
	}
	public void setInsurance(String plan) {
		this.healthInsurance = plan;
	}
	public void setPTO(int days) {
		this.PTO = days;
	}
	public void setSickDays(int days) {
		this.sickDays = days;
	}
	public void set401k(boolean has) {
		this.has401k = has;
	}
	public void setOtherBenefits(String benefits) {
		this.otherBenefits = benefits;
	}
	public String getUser() {
		return employee;
	}
	public double getWage() {
		return wage;
	}
	public int getSickDays() {
		return sickDays;
	}
 }

package com.demo.model;

public class SalariedEmp extends Employee{
	private double sal;
	private double bonus;
	public SalariedEmp(int id, String nm, String m, String dept, String desg, int j) {
		//super();
		super(id,nm,m,dept,desg);
		this.sal = sal;
		this.bonus = bonus;
	}
	public double getSal() {
		return sal;
	}
	public void setSal(double sal) {
		this.sal = sal;
	}
	public double getBonus() {
		return bonus;
	}
	public void setBonus(double bonus) {
		this.bonus = bonus;
	}
	@Override
	public String toString() {
		return "SalariedEmp [bonus=" + bonus + "]";
	}
	public char[] calculateSal() {
		// TODO Auto-generated method stub
		return null;
	}
    public char[] calculateBonus(float f) {
		// TODO Auto-generated method stub
		return null;
	}
	
}

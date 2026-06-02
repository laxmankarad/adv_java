package com.demo.model;

public class Employee extends Person {
	private String dept;
	private String desg;
	public Employee() {
		super();
	}
	public Employee(int id,String nm,String m,String dept,String desg) {
		super(id,nm,m);
		System.out.println("in Employee default constructor");
		this.dept = dept;
		this.desg = desg;
	}
	public String getDept() {
		return dept;
	}
	public void setDept(String dept) {
		this.dept = dept;
	}
	public String getDesg() {
		return desg;
	}
	public void setDesg(String desg) {
		this.desg = desg;
	}
	@Override
	public String toString() {
		return "Employee [dept=" + dept + ", desg=" + desg + "]";
	}
	public char[] calculateSal() {
		// TODO Auto-generated method stub
		return null;
	}
	
}

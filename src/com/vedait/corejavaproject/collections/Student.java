package com.vedait.corejavaproject.collections;

public class Student /*implements Comparable <Student>*/{
	
	private int id;
	private long marks;
	private String address;
	
	public Student(int id, long marks, String address) {
		super();
		this.id = id;
		this.marks = marks;
		this.address = address;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public long getMarks() {
		return marks;
	}
	public void setMarks(long marks) {
		this.marks = marks;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	
	@Override
	public String toString() {
		return this.id + "," + this.marks + "," + this.address;
	}
//	@Override
//	public int compareTo(Student o) {
		//return this.address.compareTo(o.getAddress());
		
//		if(o.getMarks() == this.marks) {
//			return 0;
//		}else if(this.marks > o.getMarks()) {
//			return 1;
//		}else {
//			return -1;
//		}
	}



package com.project;
abstract class College{
	protected int id;
	protected String course;
	public College(int id,String course) {
		this.id=id;
		this.course=course;
	}
 public abstract void showDetails();
 }
class Student extends College{
	 private String name;
	    private double marks;
	  public Student(String name , int id , String course , double marks)  {
		  super(id,course);
		  this.name=name;
		  this.marks=marks;		  
	}
	  public double getMarks(){
		  return marks;
	 }
	  public void setMarks(double marks) {
		  this.marks=marks;
		}
	  @Override
	  public void showDetails() {
		  System.out.println("ID:     " +id);
		  System.out.println("Name:   " +name);
		  System.out.println("Course: " +course);
		  System.out.println("Marks:  " +marks);
	  }
 }
public class OopsProject {
	public static void main(String[] args) {
		Student clg = new Student("Aamir Khan",28,"BSc.IT",90.99);
		clg.showDetails();
	}
 }

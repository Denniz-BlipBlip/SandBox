package Encapsulation;

public class Student 
{

  public void setGrade(double grade)
  {
    if(grade<0||grade>100)return;
    this.grade=grade;
  }

  private double grade=0;
  private String name;
}

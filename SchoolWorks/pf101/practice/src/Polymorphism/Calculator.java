package Polymorphism;

public class Calculator 
{
  public void add(int a,int b)
  {
    int sum=a+b;
    System.out.println(sum);
  }

  public void add(int a,int b,int c)
  {
    int sum=a+b+c;
    System.out.println(sum);
  }

  public void add(double a,double b)
  {
    double sum=a+b;
    System.out.println(String.format("%.2f",sum));
  }

  public void add(int[]arr)
  {
    int sum=0;
    for(int i=0;i<arr.length-1;i++)
    {
      sum+=arr[i];
    }
    System.out.println(sum);
  }
}

package Inheritance.Single;

public class Car extends Vehicle
{

  public Car(String brand,int speed,int numberOfDoors)
  {
    this.doors=numberOfDoors;
    this.speed=speed;
    this.brand=brand;
  }

  public void description()
  {
    System.out.println("BrandL "+this.brand);
    System.out.println("Speed: "+this.speed);
    System.out.println("Number od doors"+this.numberOfDoors());
  }

  public int numberOfDoors(){return this.doors;}
  private int doors;
}

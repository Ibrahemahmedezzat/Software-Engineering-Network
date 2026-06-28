/** A class to demonestrate toString, equals 
 *  and deep copy on class Car.
 *  Course: Programming Techniques 2 - SWE102 - 2009/2010 - Lab 5
 *  @author Mohammad El-Ramly 
 *  @version 1.00 2010/4/8
 */	

public class Car {
	
  private String model;
  private String color;
  private int    year;

  public Car(String model, String color, int year) {
    this.model = model;
    this.color = color;
    this.year = year;
  }

  public String getModel() {
    return this.model;
  }

  public String getColor() {
    return this.color;
  }

  public int getYear() {
    return this.year;
  }

   public static void main(String[] args) {
      // Write a program to demo your methods
   }
 
}
import java.util.Scanner;
public class Demo {

   public static void main(String [] args){
   Square s1;
   Rectangle r1;
   double side,length,width;
   int choice;
   System.out.println("Welcome to our program!");
   System.out.println("press \"1\"if you want to calculate square 's Area : ");
   System.out.println("press \"2\"if you want to calculate Rectangle 's Area : ");
   Scanner input = new Scanner(System.in);
   choice = input.nextInt();
   if(choice == 1)
   {
      s1 = new Square();
      System.out.println("enter square 's side : ");
      side = input.nextDouble();
      s1.setSide(side);
      System.out.println("side of square = " + s1.getSide() +" and its area = " + s1.calculateArea());
   }
   else
   {
      r1 = new Rectangle();
      System.out.println("enetr rectangle 's length : ");
      length = input.nextDouble();
      r1.setLength(length);
      System.out.println("enetr rectangle 's width : ");
      width = input.nextDouble();
      r1.setWidth(width);
      System.out.println("width of rectangle = " + width + " and its length = " + length + " and its area = " + r1.calculateArea());
   }
}
}

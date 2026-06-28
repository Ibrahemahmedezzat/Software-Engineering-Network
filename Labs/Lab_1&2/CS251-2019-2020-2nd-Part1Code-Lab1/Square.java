public class Square{
   private double side;
      public Square(){}
   public Square(double s)
   {
      side = s;
   }
   public void setSide(double s)
   {
      side = s;
   }
   public double getSide()
   {
      return side;
   }
   public double calculateArea()
   {
      return side * side;
   }
}
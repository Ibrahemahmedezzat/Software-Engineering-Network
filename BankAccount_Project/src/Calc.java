public class Calc {
    public static double sum(double x,double y)
    {
        return x + y;
    }
    public static double sub(double x,double y)
    {
        return x - y;
    }
    public static double mult(double x,double y)
    {
        return x * y;
    }
    public static double divi(double x,double y)
    {
        if(y != 0)
            return x / y;
        return 100000000;
    }

}

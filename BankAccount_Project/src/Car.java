public class Car {
    private double price;
    private String brand;
    private double speed;
    private String color;
    private int year;
    public void set_price(double pr)
    {
        if(pr > 0)
            price = pr;
    }
    public void set_brand(String b)
    {
        brand = b;
    }
    public void set_speed(double v)
    {
        speed = v;
    }
    public void set_color(String col)
    {
        color = col;
    }
    public void set_year(int y)
    {
        year = y;
    }
    public String get_brand()
    {
        return brand;
    }
    public double get_price()
    {
        return price;
    }
}

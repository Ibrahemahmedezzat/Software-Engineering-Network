public class Rectangle extends shape{
    private double len;
    private double wid;
    private double area;
    private static int cnt = 0;

    public Rectangle() {
        cnt++;
    }

    public Rectangle(double l, double w) {
        len = l;
        wid = w;
        cnt++;
    }

    public void set_len(double l) {
        len = l;
    }

    public void set_wid(double w) {
        if (w >= 0)
            wid = w;
    }

    public double get_wid() {
        return wid;
    }

    public double get_len() {
        return len;
    }

    public double get_area() {
        return height * width;
    }

    public static int n_of_obj() {
        return cnt;
    }

    public void modify(Rectangle rec) {
        rec.len = 67;
        rec.wid = 23;
    }
    public Rectangle(Rectangle room)
    {
        len = room.len;
        wid = room.wid;
    }
}

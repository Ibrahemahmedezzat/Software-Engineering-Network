public class student extends person{
    private int level;
    private double GPA;
    private String depart;
    public student(String nm,String nat,int a,String ad,int lv,double gpa,String dp)
    {
        super(nm,nat,a,ad);
        level = lv;
        GPA = gpa;
        depart = dp;
    }
    public void set_GPA(double g)
    {
        GPA = g;
    }
    public void set_level(int lev)
    {
        level = lev;
    }
    public void set_depart(String d)
    {
        depart = d;
    }
    public double get_GPA()
    {
        return GPA;
    }
    public int get_level()
    {
        return level;
    }
    public String get_depart()
    {
        return depart;
    }
    @Override
    public void set_name(String nm)
    {
        super.set_name("Ahmed " + nm);
    }
}

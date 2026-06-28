public class person {
    protected String name;
    protected String nationality;
    protected int age;
    protected String address;
    public person()
    {
        name = "Mohamed";
        nationality = "Egyptian";
        age = 20;
        address = "20 Ali moubarak";
    }
    public person(String nm,String nat,int a,String ad)
    {
        name = nm;
        nationality = nat;
        age = a;
        address = ad;
    }
    public void set_name(String nm)
    {
        name = nm;
    }
    public String get_name()
    {
        return name;
    }
    public final void print()
    {
        System.out.println("name : "+name);
        System.out.println("nationality : "+nationality);
        System.out.println("age : "+age);
        System.out.println("address : "+address);
    }
}

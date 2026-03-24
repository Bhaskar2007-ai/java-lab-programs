class StaticVariable
{
    int rollno;
    String name;
    static String clgname="AUS";
    StaticVariable(int r, String n)
    {
        rollno=r;
        name=n;
    }    
    void display()
    {
        System.out.println("rollno: "+rollno+" name: "+name+" campus: "+clgname);
    }
    public static void main(String args[])
    {
        StaticVariable sv1=new StaticVariable(45,"Amruth");
        StaticVariable sv2=new StaticVariable(34,"Bellam Bhai Bolteyyy");
        sv1.display();
        sv2.display();
    }
}
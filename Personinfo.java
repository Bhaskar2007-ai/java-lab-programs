class Person
{
	int pid,Age;
	String pname;
	void personDetails()
	{
		this.pid = -1;
		this.pname = " ";
		this.Age = -1;
	}
	void personDetails(int pid,String pname)
	{
		this.pid = pid;
		this.pname = pname;
	}
	void personDetails(int Age)
	{
		this.Age = Age;
	}
	void display()
	{
		System.out.println(+pid+" "+pname+" "+Age);
	}
}
class Personinfo
{
	public static void main(String[] args)
	{
		Person p = new Person();
		p.personDetails(18,"Ram");
		
		p.display();
	}
}
import java.util.*;
class StudentDriver
{
	public static void main(String args[])
	{
		ArrayList<Studentinfo>li = new ArrayList<>();
		li.add(new Studentinfo(1,"Sri Ram"));
		li.add(new Studentinfo(3,"Lucky"));
		li.add(new Studentinfo(2,"Uday"));
		Collections.sort(li,new NameComparator());
		System.out.println(li);
	}
}
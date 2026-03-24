import java.util.*;
class TMapCRUD
{
	public static void main(String args[])
	{
		TreeMap<Integer,String> tmap=new TreeMap<>();
		tmap.put(1,"Java");
		tmap.put(2,"C");
		tmap.put(3,"C++");
		for(Map.Entry<Integer,String> entry : tmap.entrySet())
		{
			System.out.println(entry.getKey()+"---->"+entry.getValue());
		}
		tmap.put(2,"Python");
		System.out.println("After updating key 2 " +tmap.get(2));
		tmap.remove(1);
		System.out.println(tmap);
	}
}
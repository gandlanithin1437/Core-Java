package nithin;
/*
public class Mapinterface {

}
*/
import java.util.*;
public class Mapinterface{
	public static void main (String[] args ) {
		Map<Integer,String> s=new HashMap<>();
	
	s.put(101,"Nithin");
	s.put(102,"prashu");
	s.put(103,"priya");
	System.out.println(s.get(101));
	System.out.println(s.containsKey(102));
	System.out.println(s.containsValue("priya"));
	System.out.println(s.size());
	s.remove(101);
	System.out.println(s);
}
}

package nithin;
/*
public class ClassArrayaList {

}
*/
import java.util.*;
public class ClassArrayaList{
	public static void main(String[] args) {
		ArrayList<String> s=new ArrayList<>();
		s.add("Nithin");
		s.add("prashu");
		s.add("priya");
		s.add("Harika");
		System.out.println("students"+s);
		System.out.println(s.get(0));
		s.set(1,"kiran");
		System.out.println("students"+s);
		s.remove("priya");
		System.out.println("student"+s);
		System.out.println("size"+s.size());
		System.out.println("is Nithin present"+s.contains("Nithin"));
	}
}

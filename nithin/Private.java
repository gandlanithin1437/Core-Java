package nithin;
/*
public class Private {
*/
class Student{
	private String name;
	private int age;
	Student(String name,int age){
		this.name=name;
		this.age=age;
	}
	String getName() {
		return name;
	}
	int getAge() {
		return age;
	}
}
public class Private{
	public static void main (String[] args) {
		Student s=new Student("Nithin",21);
		String f=s.getName();
		int a=s.getAge();
		System.out.println(f);
		System.out.println(a);
	}
}



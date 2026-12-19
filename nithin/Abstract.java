package nithin;
/*
public class Abstract {

*/
abstract class Animal1{
	abstract void sound();
	void eat() {
		System.out.println("animal is eating");
	}
}
class Dog1 extends Animal1{
	@Override
	void sound() {
		System.out.println("Dog barks");
	}
	
}
class Cat1 extends Animal1{
	@Override
	void sound() {
		System.out.println("cat meows");
	}
}
public class Abstract{
	public static void main(String[] args) {
		Dog a=new Dog();
		a.sound();
		Cat c=new Cat();
		c.sound();
		
	}
}


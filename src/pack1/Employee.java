package pack1;
class Parent
{ 
	//public
	public void d2()
	{
		System.out.println("parent access modfier");
	}
}
public class Employee extends Parent{
	public void d1()
	{
		System.out.println("access modfier");
	}
	public static void main(String[] args) {
		Employee emp=new Employee();
		emp.d1();
		emp.d2();
	}

}

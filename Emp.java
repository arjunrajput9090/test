// class Emp{
// 	public static void main(String[] args){
// 		Emp2 emp1=new Emp2();
// 	 	Emp2 emp2=new Emp2();
// 	System.out.println(emp1.equals(emp2));
// 	}

// }
// class Emp2{
// 	String name ="arjun";
// 	String id = "1001";
// 	String city = "indore";
// 	String mobile ="1234567890";
// 	int sal = 60000;
// 	public  boolean equals(Object  ob)
// 	{
// 	 Emp2 e = (Emp2)ob;
// 	 return e.name.equals(this.name)&&e.id.equals(this.id)&&e.city.equals(this.city)&&e.mobile.equals(this.mobile)&&e.sal==this.sal;

// 	}


// }
public class Emp{
	String name = "arjun";
	String id = "101";
	String city = "indore";
	String mobile = "1234567900";
	double salary = 60000;

public boolean  equals(Object ob) {
Emp e = (Emp)ob;
return e.name.equals(this.name) && e.id.equals(this.id)&&e.city.equals(this.city)&&e.mobile.equals(this.mobile)&&e.salary==this.salary;
}
}
class Emp2{
	public static void main(String[] args) {
		Emp2 e1=new Emp2();
        Emp2 e2=new Emp2();
        System.out.println(e1.equals(e2));
		}
}
class Parentmain{
	public void m1(){
		System.out.println("parent m1");
	}
	public void m2(){
		System.out.println("parent m2");
	}
}
class Child{
	public void m3(){
		System.out.println("child m3");
	}
	public void m4(){
		System.out.println("child m4");
	}
}
class Parent{
	public static void main(String[] args){
Parentmain p=new Parentmain();
p.m1();
p.m2();
}
}
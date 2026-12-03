// class Parent{  
// 	public void m1(){
// 		System.out.println(" perent m1");
// 	}
// 	public void m2(){
// 		System.out.println(" perent m2");
// 	}
// }
// class Child extends Parent{
// 	public void m2()
//  {
// 		System.out.println(" child m3");
// 	}
// 	public void m4(){
// 		System.out.println(" child m4");
// 	}
// }
// class Main{
// 	public static void main(String[] args) {	
// 		Child c=new Child();
// 		Parent p=new Parent();
// 	   c.m1();
// 	   p.m2();
// 	   c.m2();	    
// 	    c.m4();
// }
//}
//  class Parent{  
// 	public void m1(){
// 		System.out.println(" perent m1");
// 	}
// 	public void m2(){
// 		System.out.println(" perent m2");
// 	}
// }
// class Child extends Parent
// {
// 	public void m2(){
// 		System.out.print ln(" child m3");
// 		super.m2();// super keyword ka use parent class ki method ko call krne ke liye kiya jata hai inke bich parent child ka relation hona chahiye 
// 	}
// 	public void m4(){
// 	  this.m2();// this.keyword ka use child class ki method ko call krne ke liye kiya jata hai  
// 		System.out.println(" child m4");
// 	}
// }
// class Main
// {
// 	public static void main(String[] args)
//     {
// 		//Parent c=new Child();// parent class me child ka object call ho sakta hai lekin child class me parent ka object nhi call hota hai  
// 		Child c=new Child();// jis type ka data hota hai use usi ke type ke variable me store kr sakte hai 
// 	   c.m1();
// 	   c.m2();	
// 	   c.m4();
// 	}
// }


// class Parent{  
// 	public void m1(){
// 		System.out.println(" perent m1");
// 	}
// 	public void m2(){
// 		System.out.println(" perent m2");
// 	}
// }
// class Child extends Parent
// {
// 	public void m2(){
// 		System.out.println(" child m3");
// 		super.m2();// super keyword ka use parent class ki method ko call krne ke liye kiya jata hai inke bich parent child ka relation hona chahiye 
// 	}
// 	public void m4(){
// 	  this.m2();// this.keyword ka use child class ki method ko call krne ke liye kiya jata hai  
// 		System.out.println(" child m4");
// 	}
// }
// class Child2 extends Child
// {
// 	public void m5(){
// 		System.out.println(" child m5 ");
// 	}
// 	public void m6(){
// 		System.out.println(" child m4");
// 	}
// }
// class Main
// {
// 	public static void main(String[] args)
//     {
// 		//Parent c=new Child  
// 		Child2 c=new Child2();
// 		System.out.println(c);
// 		System.out.println(c.toString()	);
// 	   // c.m1();
// 	   // c.m2();	
// 	   // c.m4();
// 	   // c.m5();
// 	}
// }

//___________java revesion___________________________________________

//____________________ Replace String________________________ 
//  main () se program ka execution start hota hai to main me jo bhi hota hai vo dirct access ya print
// kr sakte hai lekin yhi dusri class me likha ho to us class kimproperty ko direct access nhi krte hai tb uskin method banani padti hai then uska object
// banana padta hai fir use main me call krte hai 

// class Main{
// 	public static void main(String [] args){
// 	String s = "haello world ";
// 	System.out.println(s);
// 	String s1=s.replace("hallo" ,"hello");
// 	System.out.println(s1);
// 	}
// }

//____________________ Replace String_______________________

// class Demo{
// 	public void m1(){
// 	String s = "hallo world ";
// 	System.out.println(s);
// 	String s1=s.replace("hallo" ,"hello");
// 	System.out.println(s1);
// 	}
// }
// class Main{
// 	public static void main(String [] args){
// 	Demo d1=new Demo();
// 	 d1. m1();
// }
// }

// kisi bhi String(character) me se particuler charcter ko nikalna  

// class Main{
// 	public static void main(String [] args){
// 	String s = "hello world ";
// 	System.out.println(s);
// 	char ch = s.charAt(3);
// 	System.out.println(ch);
// 	}
// }

// kisi bhi String(character) me se particuler charcter ko nikalna  
// string ko reverse krne ke liye 
// class Demo{
// 	public void m1(){
// 	 	String s = "hello world ";
// 	System.out.println(s);
// 	String s1="";
// 	for (int i=0;i<s.length();i++ ) {
// 		s1=s.charAt(i)+" "+s1;
		
// 	}
// 	System.out.println(s1);
// 	}
// }
// class Main{
// 	public static void main(String [] args){
// 	Demo d1=new Demo();
// 	System.out.println(d1.toString());
// 	 d1.m1();
// 	}
// }

// kisi bhi String me se Substring nikalne ke liye Sub string method ka use kiya jata hai 

// class Main{
// 	public static void main(String [] args){
// 	String s = "hello world how are you ";
// 	System.out.println(s);
//      s = s.substring(3,11);
// 	System.out.println(s);
// 	}
// }

// string ki lenght nikalne ke liye lenght () ka use kiya jata hai 

// class Main{
// 	public static void main(String [] args){
// 	String s = "hello world how are you ";
// 	 String s1=s.indexOf(3); ***************************************
// 	System.out.println(s1);
// 	}
// }

// class Main{
// 	public static void main(String [] args)
// 	{
// 		String s="hello how are you";
// 		char ch[]=s.toCharArray(); // toCharArray method string ko charcter me convert krti hai 
//         int si=0;
//         int li=ch.length-1;  //8*******ye string ke charcter ko reverse kr rhi hai 
//         while (si<li)        // ****** isme string ko kese reverse krte hai vo poochhn ahai
//         {
//         	char c=ch[si];
//         	ch[si]=ch[li];
//         	ch[li]=c;
//         	si++;
//         	li--;
//         }
//         s=new String(ch);
//         System.out.println(s);
// 	}
// }
// ___________________________________________________________________________________________
//	 ___________________    Method overloading    m______________________________ 

// class Demo{
//   int sum(int a, int b)
//  {
//  	System.out.println("int  int ");
//  	return a+b;
//  }

// }
// class Main{
// 	public static void main(String[] args){
// 		sum(10,20);
// 		//Demo d=new Demo();
// 	}
// }


// class Main {
//     static void m1(Byte b) { // Rapper class 
//         System.out.print("Byte");
//     }

//     static void m1(int b) {
//         System.out.print("int");
//     }

//     public static void main(String[] args) {
//         byte b = 10;
//         m1(b);
//         m1((byte)10);
//         m1(100);
//     }
// }


// class Main {
//     static void m1(Integer b) {
//         System.out.print(" Integer");
//     }

//     static void m1(double b) {
//         System.out.print(" double");
//     }

//     public static void main(String[] args) {
//         byte b = 10;

//         m1(b);
//         m1((byte)10);
//         m1(100);
//     }
// }

// class Main   {
//     static void m1(byte b) {
//         System.out.print("byte");
//     }

//     static void m1(Long a) {
//         System.out.print("Long");
//     }

//     public static void main(String[] args) {
//         m1(10);
//     }
// }

class Main{
    static void m1(int a, Integer b) {
        System.out.print("int,Integer");
    }

    static void m1(Integer a, int b) {
        System.out.print("Integer,int");
    }

    public static void main(String[] args) {
        m1(1, 2);
    }
}
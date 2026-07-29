 class Variables 
 {   
    static int a=10;// static variable; declared by using the keyword static
    int b=20; // instance varible : declared outside method
    public static void main(String args[])
    {

    int c=30; // Local variable: declared inside method
    //creating object of instance variable to access it
    Variables xyz=new Variables(); //  Object:- here xyz is reference variable
    System.out.println(c);
    System.out.println(Variables.a); //static variable is called by CLASS_NAME.VAR_NAME  bcz static variables are member of class
    System.out.println(xyz.b);
    }
 }   


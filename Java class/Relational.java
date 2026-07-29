import java.util.Scanner;
class Relational 
{
    public static void main(String args[])
    {
        int a,b;
        System.out.print("Enter two number=");
        Scanner obj=new Scanner(System.in);
        a=obj.nextInt();//Greater
        b=obj.nextInt();//Lesser
        System.out.println("true/false:"+(a<b));
        System.out.println("true/false:"+(a>b));
        System.out.println("true/false:"+(a<=b));
        System.out.println("true/false:"+(a>=b));
        System.out.println("true/false:"+(a==b));
        System.out.println("true/false:"+(a!=b));

    }
}
    


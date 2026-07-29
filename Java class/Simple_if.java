import java.util.Scanner;
class Simple_if 
{
    public static void main(String args[])
    {
        int age ;
        System .out.println("enter age:");
        Scanner r=new Scanner(System.in);//to take input from user
        age=r.nextInt();//method of scanner class ,it read integer value and take input

        if(age>=18)
        {
            System.out.println("Eligible to vote..");

        }
        System.out.println("Thankyou");
        
    }
}
    


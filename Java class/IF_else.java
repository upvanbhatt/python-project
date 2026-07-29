import java.util.Scanner;
class IF_else 
{
    public static void main(String args[])
    {
        int n;

        System.out.println("Enter any number:");
        Scanner r=new Scanner(System.in);
        n=r.nextInt();
        if(n>=0)
        
            System.out.println("positive number");//for single statement curly bracket is not necessary

        
        else
        {
            System.out.println("Negative number");
        }

        
    }
}
    


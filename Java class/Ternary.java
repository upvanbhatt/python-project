class Ternary 
{
    
    //We use ternary operator in case of condition
    public static void main(String args[])
    {
        int a=10, b=20,c=30, Max;
        Max=(a>b) ? a : b;
        System.out.println(Max);


        System.out.println("for three numbers");
        
        Max=(a>b) ? (a>c ? a:c ): (b>c ? b : c);
        System.out.println(Max);

    


    }
}
    


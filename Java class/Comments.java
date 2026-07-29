class Comments
{
    //Java variable
    int a= 10; //instamce variable 
    static int b=20; // static variable bcz static keyword is there
    public static void main(String[] args)
    {
        int c=30; //local variable bcz it is inside method
        final int D=40;//final variable bcz of final keyword and final variable value can't be changed ,it is fixed
        Comments t=new Comments(); // object creation
        System.out.println(t.a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(D);
    }
}

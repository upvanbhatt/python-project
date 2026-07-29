class static_localVAR 
{
    static int a=10;
    void fun()
    {
        int b=10;
        System.out.println(a+ " "+b); 
        ++a;   ++b; 
    }
    public static void main(String args[])
    {
        static_localVAR r=new static_localVAR();
        r.fun();
        r.fun();
    }
}
  
  


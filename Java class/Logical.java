class Logical 
{
    public static void main(String args[])
    {
        
        System.out.println("Logical AND");
        System.out.println((10>5) && (2>1)); //if both condition is True then we will get true result otherwise false
        System.out.println((10>5) && (2<1));//false
        System.out.println((10<5) && (2<1));//false
        System.out.println("Logical OR");
        System.out.println((10>5) || (2>1)); //if one condition is True then we will get true result
        System.out.println((10>5) || (2<1));// if both condition false then we will get false
        System.out.println((10<5) || (2<1));//false
        System.out.println("Logical NOT");
        System.out.println(!(10>5));
        System.out.println(!(10<5));
        
        
    }
}
    


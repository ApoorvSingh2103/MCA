import java.util.*;
class Add{
  public static int add(int a,int b) {
    return a+b;
  }
  
}

class Subtract{
  public static int sub(int a,int b) {
    return a-b;
  }
  
}

class Cal extends Add {

public static int mul(int a,int b) {
    return a*b;
  }
  public static int div(int a,int b) {
    return a/b;
  }

public static int add(float a,float b) {
    return (int)(a+b);
  }
 
}

public class oops{
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    System.out.println("Enter two integer value you want to add :");
    int a = scan.nextInt();
    int b = scan.nextInt();
    System.out.println( "sum of given value is : "+Cal.add(a,b));
    System.out.println( "subtraction of given value is : "+Cal.add(a,b));

  }
}
//scan two numbers and check whether they are even or odd.
import java.util.Scanner;
public class EvenOdd {
  public static void main(String [] args)

  {
    Scanner sc =  new Scanner(System.in);
    System.out.println("enter A :");
    int A = sc.nextInt();
    if(A%2 == 0)
    {
      System.out.println(A+" is even");
    }
    else
    {
      System.out.println(A+" is odd");
    }

  }
}

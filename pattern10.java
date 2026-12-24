import java.util.*;
public class pattern10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number ");
        int n = sc.nextInt();
        System.out.println();
        for(int i=0;i<2*n-1;i++)
        {   int stars=i;
             if(i>n-1)
          {
             stars=2*n-i-2;
          }
          for(int j=0;j<=stars;j++)
          {
              System.out.print("*");
          }
         
          System.out.println();
        }
    }
}

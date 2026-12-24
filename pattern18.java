import java.util.*;
public class pattern18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number ");
        int n = sc.nextInt();
        System.out.println();
        for(int i=n;i>0;i--)
        {
            for(int j=i;j>=1;j--)
            {
                System.out.print((char)(64+j));
            }
            System.out.println();
        }
    }
}

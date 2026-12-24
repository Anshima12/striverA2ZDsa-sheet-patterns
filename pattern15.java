import java.util.*;
public class pattern15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number ");
        int n = sc.nextInt();
        System.out.println();
        for(int i=0;i<=n;i++)
        {
            for(int j=1;j<=n-i;j++)
            {
                System.out.print((char)(64+j));
            }
            System.out.println();
        }
    }
}

import java.util.*;
public class pattern22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number ");
        int n = sc.nextInt();
        System.out.println();
        for(int i=0;i<2*n-1;i++)
        {
            for(int j=0;j<2*n-1;j++)
            {
                int top=i;
                int left=j;
                int right=2*n-1-1-j;
                int bottom=2*n-1-1-i;
                int min=Math.min(Math.min(top,bottom),Math.min(left,right));
                System.out.print(n-min+" ");
            }
            System.out.println();
        }
    }
}

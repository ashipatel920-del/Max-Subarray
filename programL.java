
import java.sql.SQLOutput;
import java.util.Scanner;
public class programL {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        for(int k=0;k<t;k++) {
            int n = sc.nextInt();
            int arr[] = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
 
            for (int i = 0; i < arr.length; i++){
                int max = arr[i];
                for(int j=i;j<arr.length;j++){
                    max = Math.max(max,arr[j]);
                    System.out.print(max+" ");
                }
            }
            System.out.println();
        }
    }
}
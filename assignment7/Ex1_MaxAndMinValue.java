
package assignment7;
import java.util.Scanner;
public class Ex1_MaxAndMinValue {
    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);
        System.out.print("Enter a list of integers: ");
        int n1 = n.nextInt();
        
        int[] a = new int[n1];
        
        
        for(int i = 0; i < n1; i++){
            System.out.print("Enter the " + (i + 1) + " value: ");
            a[i] = n.nextInt();
        }
        
        int max = a[0];
        int min = a[0];
        
        for (int i = 0; i < n1; i++){
            if(a[i] > max){
                max = a[i];
            }
            if(a[i] < min){
                min = a[i];
            } 
        }
        
        System.out.println("The maximum value is: " + max);
        System.out.println("The minimum value is: " + min);
    }
}

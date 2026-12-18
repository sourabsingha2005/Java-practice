import java.util.Scanner;

public class inOut {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 

        System.out.print("Enter Array size: ");
        int n = sc.nextInt();
        
        int[]arr = new int[n];

        //input
        System.out.println("Enter array elements: ");
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        //output
         System.out.print("The elements in the array are: ");
        for(int i=0; i<n; i++){
            System.out.print(arr[i]+" ");
        }
        sc.close();
    }
    
}

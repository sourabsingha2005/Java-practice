import java.util.Scanner;

public class arrSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 

        System.out.print("Enter Array size: ");
        int n = sc.nextInt();
        
        int[]arr = new int[n];

        System.out.println("Enter array elements: ");
        for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        int sum=0;
        for(int i=0; i<n; i++){
            sum +=arr[i];
        }
        //output
         System.out.print("The sum of elements in the array is: "+sum);
         sc.close();
        
    }
    
}


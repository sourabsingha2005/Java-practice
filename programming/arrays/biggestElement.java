import java.util.Scanner;

public class biggestElement {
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
        int max=arr[0];
        for(int i=0; i<arr.length; i++){
            if(arr[i]>max) max=arr[i];
        }
       System.out.println(max);
       sc.close();
    }
    
}

import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter size of the array: ");
        int n = sc.nextInt();

        int[]arr=new int[n];

          System.out.println("Enter array elements: ");
            for(int i=0; i<n; i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("Enter the value to search for: ");
        int x = sc.nextInt();

        boolean flag=false;
        for(int i=0; i<arr.length; i++){
            if(arr[i]==x){
                flag=true;
                break;
            }
        }
        if(flag==false)
            System.out.println("Value not found.");
        else
            System.out.println("Value found.");

        sc.close();
    }
}

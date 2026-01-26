import java.util.Scanner;
public class Second_Largest {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);

        int second ,largest;
        int i,n=5;
        int[] arr=new int[n];
        //taking elements of the array from the user
        System.out.println("Enter the array elements");
        for(i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        //finding the second largest  elements
        largest=arr[0];
        second =arr[1];
        for( i=1;i<n;i++) {
            if(arr[i]>largest) {

                second = largest;
                largest = arr[i];
            }
        }
        System.out.println("largest"+largest);
        System.out.println("second"+second);
    }
}

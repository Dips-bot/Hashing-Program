import java.util.Scanner;
public class Approch2_to_find_duplicates_in_array {
    public static void main(String[] args){
        int i;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int size=sc.nextInt();
        int[] arr=new int[size];
        System.out.println("Enter the array elements");
        for (i=0;i<size;i++)
        {
            arr[i]=sc.nextInt();
        }
        //creating the frequency array --stores the true if element exist in the array otherwise false
        boolean[] newarr=new boolean[size];
        for (i=0;i<size;i++)
        {
            int ele=arr[i];
            //making the array elements as the index of the new array.
            if(newarr[ele]==true)
            {
                System.out.println(arr[i]);
            }
            else
            {
                newarr[ele]=true;
            }
        }
    }
}

import java.util.Scanner;
public class Hashing
{ public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        //taking array elements from user
        int n;//size of the array
        System.out.println("Enter the size of the array");
        n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the array elements");
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        //create hash array (stores the frequency of each element in the hash array)
        int[] hash=new int[12];
        for(int i=0;i<n;i++)
        {
            hash[arr[i]]=hash[arr[i]]+1;
        }
        //take the queries from the user
        int q;
        System.out.println("Enter the count of queries(how many elements you want to check)");
        q=sc.nextInt();
        System.out.println("Enter the elements to check the frequency in an array");
        for(int i=0;i<q;i++)
        {
            int num;
            num=sc.nextInt();
            System.out.println(num+" appears " + " = " +hash[num]+" times");
        }

    }
}

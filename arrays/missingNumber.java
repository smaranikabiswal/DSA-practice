import java.util.Scanner;
public class missingNumber{
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int arr[]=new int[n];
    for (int i = 0; i < n; i++) {
      arr[i] = sc.nextInt(); 
    }
    //logic
    int predictedSum=(n*(n+1))/2;
    int actualSum=0;
    for (int i = 0; i < n; i++) {
       actualSum += arr[i];
     
    }
    int missing=predictedSum-actualSum;
    System.out.println("missing value is "+missing);
    }
}
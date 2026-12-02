import java.util.Scanner;
class Q1{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("What is your array length : ");
        int s = in.nextInt();
        int[] arr = new int[s];
        for(int i=1;i<=s;i++){
            System.out.print("Enter Element "+i+" : ");
            arr[i-1] = in.nextInt();
        }
        System.out.println("Array Entered");
        System.out.print("[");
        for(int i=0;i<s;i++){
            System.out.print(arr[i]);
            if(i!=(s-1)){
                System.out.print(",");
            }
        }
        System.out.println("]");
        in.close();
    }
}
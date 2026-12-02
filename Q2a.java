import java.util.Scanner;
class Q2a{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("What is your array length : ");
        int s = in.nextInt();
        int[] arr = new int[s];
        for(int i=1;i<=s;i++){
            System.out.print("Enter Element "+i+" : ");
            arr[i-1] = in.nextInt();
        }
        int sum = 0;
        for(int i:arr){
            sum += i;
        }
        System.out.println("Sum of entered elements = "+sum);
        System.out.print("Average of entered elements = "+(sum/s));
        in.close();
    }
}
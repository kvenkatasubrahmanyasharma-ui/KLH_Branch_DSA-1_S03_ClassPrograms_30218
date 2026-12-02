import java.util.Scanner;
class Q4{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("What is your array length : ");
        int s = in.nextInt();
        int[] arr = new int[s];
        for(int i=1;i<=s;i++){
            System.out.print("Enter Element "+i+" : ");
            arr[i-1] = in.nextInt();
        }
        int m = arr[0];
        for(int i: arr){
            if(i<m){
                m = i;
            }
        }
        System.out.println("Minimum element in entered array is : "+m);
        in.close();
    }
}
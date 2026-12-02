import java.util.Scanner;
class Q5{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("What is your array length : ");
        int s = in.nextInt();
        int[] arr = new int[s];
        for(int i=1;i<=s;i++){
            System.out.print("Enter Element "+i+" : ");
            arr[i-1] = in.nextInt();
        }
        int e = 0;
        int o = 0;
        for(int i: arr){
            if(i%2==0){
                e++;
            }
            else{
                o++;
            }
        }
        System.out.print("No. of even elements is : "+e+"\nNo. of odd element is : "+o);
        in.close();
    }
}
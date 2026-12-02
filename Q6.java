import java.util.Scanner;
class Q6{
    static int findIndex(int t, int[] arr){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==t){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("What is your array length : ");
        int s = in.nextInt();
        int[] arr = new int[s];
        for(int i=1;i<=s;i++){
            System.out.print("Enter Element "+i+" : ");
            arr[i-1] = in.nextInt();
        }
        System.out.print("Enter The element you want to search : ");
        int t = in.nextInt();
        int ind = findIndex(t, arr);
        if(ind==-1){
            System.out.println("Entered element is not in array");
        }
        else{
            System.out.println("The entered element is at index : "+ind);
        }
    }
}
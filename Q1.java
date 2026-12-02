import java.util.Scanner;
class Q1{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter array size : ");
        int s = in.nextInt();
        int[] arr = new int[s];
        int[] brr = new int[s];
        for(int i=0;i<s;i++){
            System.out.printf("Enter Element %d : ",i+1);
            arr[i] = in.nextInt();
        }
        System.out.print("Do you want to make a copy in: \n1]Forward\n2]Reverse\n::");
        byte c = in.nextByte();
        System.out.println();
        if(c==1){
            for(int i=0;i<s;i++){
                brr[i]=arr[i];
            }
        }
        else{
            for(int i=0;i<s;i++){
                brr[(s-1)-i]=arr[i];
            }
        }
        for(int i=0;i<s;i++){
            System.out.println(brr[i]);
        }
        in.close();
    }
}
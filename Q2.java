import java.util.Scanner;
class Q2{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter array size : ");
        int s = in.nextInt();
        int[] arr = new int[s];
        int[] brr = new int[s];
        int[] crr = new int[s*2];
        for(int i=1;i<3;i++){
            for(int j=0;j<s;j++){
                System.out.printf("Enter Array %d Element %d : ",i,j+1);
                int c = in.nextInt();
                if(i==1){
                    arr[j]=c;
                }
                else{
                    brr[j]=c;
                }
            }
        }
        for(int i=0;i<s*2;i++){
            if(i<4){
                crr[i]=arr[i];
            }
            else{
                crr[i]=brr[i%4];
            }
        }
        System.out.print("[");
        for(int i=0;i<s*2;i++){
            System.out.print(crr[i]);
            if(i<(s*2)-1){
                System.out.print(",");
            }
        }
        System.out.print("]");
        in.close();
    }
}
import java.io.BufferedReader;
import java.io.InputStreamReader;
class Bubble{
    public int[] Bub(int n,int[] arr){
        for(int i=0;i<n;i++){
            for(int j=0;j<n-1-i;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        return arr;
    }
}
public class BubbleSort {
    public static void main(String args[])throws Exception{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        int n=Integer.parseInt(br.readLine());
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=Integer.parseInt(br.readLine());
        }
        Bubble b1=new Bubble();
        int [] Array=b1.Bub(n,arr);
        for(int i=0;i<n;i++){
            System.out.print(Array[i]+" ");
        }
    }
}

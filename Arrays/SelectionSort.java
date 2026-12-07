import java.io.BufferedReader;
import java.io.InputStreamReader;
class Selection{
    public int[] select(int n,int[] arr){
        for(int i=0;i<n-1;i++){
            int min=i;
            boolean find=false;
            for(int j=i+1;j<n;j++){
                if(arr[j]<arr[min]){
                    min=j;
                    find=true;
                }
            }
            if(find){
                int temp=arr[i];
                arr[i]=arr[min];
                arr[min]=temp;
            }
        }
        return arr;
    }
}
public class SelectionSort {
    public static void main(String args[])throws Exception{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        int n=Integer.parseInt(br.readLine());
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=Integer.parseInt(br.readLine());
        }
        Selection s1=new Selection();
        int [] Array=s1.select(n,arr);
        for(int i=0;i<n;i++){
            System.out.print(Array[i]+" ");
        }
    }
}

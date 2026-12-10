import java.io.BufferedReader;
import java.io.InputStreamReader;

class Insertion{
    public void insertionSort(int[] arr){
        for(int i=1;i<arr.length;i++){
            int key=arr[i];
            int j=i-1;
            while(j>=0 && arr[j]>key){
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=key;
        }
    }
}
public class InsertionSort {
    public static void main(String args[])throws Exception{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter array Length: ");
        int n=Integer.parseInt(br.readLine());
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=Integer.parseInt(br.readLine());
        }
        Insertion is=new Insertion();
        is.insertionSort(arr);
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
        
    }
}

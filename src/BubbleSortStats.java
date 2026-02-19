import java.util.*;
public class BubbleSortStats {
        private static void swap(int[] arr,int i,int j){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
        }
        private static int bubbleSort(int[] arr){
                int cnt = 0;
                int n = arr.length;
                for(int i=n-1;i>0;i--){
                        for(int j=0;j<=i;j++){
                                if((j>0) && arr[j-1]>arr[j]){
                                        cnt++;
                                        swap(arr,j-1,j);
                                }
                        }
                }
                return cnt;
        }
        public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);
                int n = sc.nextInt();
                sc.nextLine();
                int[] arr = new int[n];
                for (int i = 0; i < n; i++) {
                        arr[i] = sc.nextInt();
                }
                int cnt = bubbleSort(arr);
                System.out.println(cnt);
                System.out.println(arr[0]);
                System.out.println(arr[n-1]);
        }
}

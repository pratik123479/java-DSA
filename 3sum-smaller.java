import java.util.Arrays;
public class unique{
    public static void main(String[] args) {
        int arr[]={ 1, 3, 4 ,5, 7};
        int sum = 12;
        int count=0;
        Arrays.sort(arr);

        for(int i=0;i<arr.length-1;i++){
            int j=i+1;
            int k=arr.length-1;
            while(j<k){
                int target=arr[i]+arr[j]+arr[k];
                if(target<sum){
                    count=count +(k-j);
                    j++;
                }else{
                    k--;
                }
            }
        }
        System.out.println(count);

    }
}

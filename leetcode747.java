public class leetcode747 {
    public static void main(String[] args) {
        int arr []={3,6,1,0};
        int max=0;
        int max2=0;
        int index=-1;

        for (int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max2=max;
                index=i;
                max=arr[i];
            }else if(arr[i]>max2){
                max2=arr[i];
            }
        }
        if(max>=2*max2){
            System.out.println(index);
        }
        else{
            System.out.println(-1);
        }
}}

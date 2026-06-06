public class SecondLargestNumber {
    public static void main(String[] args) {
        int[] arr = new int[]{3,5,9,1,2,7};
        //int[] arr = {3,5,9,1,2,7};
        int max = arr[0], smax=arr[0];
        int min = Integer.MAX_VALUE, smin = Integer.MAX_VALUE, 
        tmin = Integer.MAX_VALUE;

        for(int i=1; i<arr.length; i++){
            if(arr[i]>max){
                smax=max;
                max=arr[i];
            }
            else if(arr[i]>smax){
                smax = arr[i];
            }
        }

    }
}        
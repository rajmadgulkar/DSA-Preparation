class PrefixSumCode{

    int[] computePrefixSum(int arr[], int length){

        int prefixSum [] = new int[length];
        prefixSum[0] = arr[0];
        for(int i=1;i<length;i++){
            prefixSum[i] = prefixSum[i-1]+arr[i];

        }

        return prefixSum;
    }


    public static void main(String[] args){

        int arr[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int n = arr.length;

        int prefixSumArray[] = new int[n];
        PrefixSumCode ps = new PrefixSumCode();
        prefixSumArray = ps.computePrefixSum(arr, n);

        for(int i=0;i<n;i++){
            System.out.print(prefixSumArray[i] + " ");

        }

    }
}
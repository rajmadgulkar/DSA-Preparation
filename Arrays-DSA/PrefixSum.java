class PrefixSum{

    void querySum(int qArray[][], int[] arr){

        int n = qArray.length;
        for(int i=0;i<n;i++){

            int l = qArray[i][0];
            int r = qArray[i][1];
            int sum = 0;
            for(int j=l;j<=r;j++){
                sum += arr[j];
            }
            System.out.println("Sum of elements from index " + l + " to " + r + " is: " + sum);
        }
    }

    public static void main(String[] args){

        int qArray[][] = {{4,8}, {3,7}, {1,3}, {0,4}, {7,7}};
        int arr[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        PrefixSum ps = new PrefixSum();


        ps.querySum(qArray, arr);

    }
}
class Solution {
    public void merge(int[] arr1, int m, int[] arr2, int n) {
        int left=m-1, right = n-1, index = m+n-1;

        while(right>=0){
            if(left>=0 && arr2[right] > arr1[left]){
                arr1[index] = arr2[right];
                right--;
            }
            else if(left>=0 && arr1[left] > arr2[right]){
                arr1[index] = arr1[left];
                left--;
            }
            else if(left>=0 && arr1[left] >= arr2[right]){
                arr1[index] = arr2[right];
                left--;
            }
            index--;
        }
    }
}

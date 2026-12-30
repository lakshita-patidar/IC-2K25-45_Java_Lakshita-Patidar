// Find the maximum element of an array
    class MaximumElement {
    public static void main(String args[]) {
        int arr[] = {12,45,6,89,23,4,67,34,90,10};
        int max = arr[0];
        // Used for-each loop as we only want to traverse the array without changing it.
        for(int x:arr) { 
            if(x > max) {
                max = x;
            }
        }
        System.out.println("Maximum Element in array = "+ max);
    }  
}

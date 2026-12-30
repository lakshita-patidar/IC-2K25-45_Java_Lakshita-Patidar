//Find the minimum element in given array
class MinimumElement {
    public static void main(String args[]) {
        int arr[] = {12,15,67,2,6,89,35,4,77,45} ;
        int min = arr[0];
        //Used for-each loop as we only want to traverse the array without changing it.
        for(int x:arr) {
            if(x < min) {
                min = x;
            }
        }
        System.out.println("Minimum Element in array = " + min);
    }    
}

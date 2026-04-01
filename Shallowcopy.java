public class Shallowcopy{
    public static void main (String[]args){
        int[] arr = {29, 40, 23, 45, 38};
        int[] x = arr; // x is shallow copy of arr
        x[0] = 100;
        System.out.print(arr[0]);
    }
}
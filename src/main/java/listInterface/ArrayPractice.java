package listInterface;

import java.util.Arrays;

public class ArrayPractice {
    public static void main(String[] args){
        int[] arr1={1,3,2,4,6,5};
        int[] arr2={1,2,3,4,5,6};

        Arrays.sort(arr1);
        System.out.println(Arrays.toString(arr1));

        int index=Arrays.binarySearch(arr1,4);
        System.out.println(index);

        boolean isEqual=Arrays.equals(arr1,arr2);
        System.out.println(isEqual);

        int[] data=new int[5];
        Arrays.fill(data,5);
        System.out.println(Arrays.toString(data));
    }
}

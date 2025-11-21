package Maths;

import java.util.Arrays;

public class ArithmeticProgression {
    public boolean canMakeArithmeticProgression(int[] arr) {
        if(arr.length <= 2) return true; // base case
        Arrays.sort(arr);
        int diff = arr[1] - arr[0];

        for(int i = 2; i < arr.length; i++){
            if(arr[i] - arr[i-1] != diff) return false;
        }
        return true;

    }
    
}

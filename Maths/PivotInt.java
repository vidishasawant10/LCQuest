package Maths;

public class PivotInt {
    public int pivotInteger(int n) {
        if(n == 1) return n;
        long total = n*(n+1)/2;
        long leftSum = 0;

        for(int x = 1; x <= n; x++){
            leftSum += x;

            long rightSum = total - (leftSum - x);

            if(leftSum == rightSum) return x;
        }

        return -1;      
        
    }
    
}

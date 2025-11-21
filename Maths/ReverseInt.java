package Maths;

public class ReverseInt {
     public int reverse(int x) {
        int rev = 0;
        int max = Integer.MAX_VALUE / 10;
        int min = Integer.MIN_VALUE / 10;

        while(x!= 0){
            int pop = x%10;
            x/=10;

            if(rev > max || (rev == max && pop > 7)) return 0;
            if(rev < min || (rev == min && pop < -8)) return 0;

            rev = rev * 10 + pop;
        }
        return rev;
        
    }
    
}

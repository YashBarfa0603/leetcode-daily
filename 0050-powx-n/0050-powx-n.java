class Solution {
    public double myPow(double x, int n) {
        long power = n; // Convert n to long to avoid integer overflow

        if(power < 0){
            power = -power; // Make exponent positive
        }

        double ans = 1.0;

        while(power > 0){
            if((power & 1) != 0){
                ans *= x; // Multiply result when exponent is odd
            }

            x *= x; // Square the base
            power >>= 1; // Divide exponent by 2
        }

        if(n < 0){
            ans = 1.0 / ans; // Take reciprocal for negative exponent
        }

        return ans;
    }
}
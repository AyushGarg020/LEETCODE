class Solution {
    public int diagonalPrime(int[][] nums) {
        int n = nums.length;
        int maxPrime = 0;
        for(int i=0; i<n; i++) {
            if(isPrime(nums[i][i]))
                maxPrime = Math.max(maxPrime, nums[i][i]);

            if(isPrime(nums[i][n-i-1]))
                maxPrime = Math.max(maxPrime, nums[i][n-i-1]);
        }
        return maxPrime;
    }

    private boolean isPrime(int num) {
        if(num<2)
            return false;

        for(int i=2; i*i<=num; i++)
            if(num%i==0)
                return false; 
/*
        for(int i=2; i<num; i++)
            if(num%i==0)
                return false;
*/        
        return true;
    }
}
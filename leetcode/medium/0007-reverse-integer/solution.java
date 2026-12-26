class Solution {
    public int reverse(int x) {
        int num = 0;
        boolean flag = true;

        if(x < 0){
            x = -x;
            flag = false;
        }

        while(x > 0){
            
            int digit = x % 10;
            
            num = (num*10)+digit;

            x /= 10;
        }
        if(flag){
            return num;
        }
        return -num;
    }
}
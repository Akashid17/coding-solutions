

class MyCalculator implements AdvancedArithmetic{
    
    public int divisor_sum(int n){
        
        int sum = 0, i = 1;
        while(i <= (n/2)){
            
            if(n%i == 0){
                sum += i;    
            }
            i++;
        }
        return(sum+n);
    }
}

//Write your code here


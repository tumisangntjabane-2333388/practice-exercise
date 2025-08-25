package arrays;

public class largestNum {
    
    static int[] powTen = {10, 20, 30, 40, 50, 100, 90, 70, 80, 60};
        
    static int largest(){
    
        int max = powTen[0];
        
        for(int i = 1; i < powTen.length; i++){
        
            if(powTen[i] > max){
            
                max = powTen[i];
            }
        }
        return max;
    }
    public void highestNum(){
    
        
        System.out.println(largest());
    }
    
}

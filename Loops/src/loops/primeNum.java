package loops;

public class primeNum {
    
    static boolean checkPrime(int num){
    
        if(num == 1 || num == 0) {
        
            return false;
        }
        
        for(int i=2; i<num; i++) {
        
            if(num%i == 0){
                
                return false;
            }
        }
        
        return true;
    }
    
    public void pNum() {
    
        int maxPrime = 100;
        
        for(int i = 1; i <= maxPrime; i++){
        
            if(checkPrime(i)){
            
                System.out.println(i + " ");
            }
        }
    }
}

package arrays;

import java.util.Arrays;

public class sortAscend {
    
    public void Order(){
    
        String[] names = {"Adam", "Eve", "Edward", "David", "Zebra", "Brandon", "Joseph"};
        
        Arrays.sort(names);
        
        for (String name : names) {
            System.out.println(name);
        }
    }
}

import java.util.HashSet;
import java.util.Set;

class Solution {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        
        for (int num : nums) { // O(n)
            if (!seen.add(num)) { // O(1) average lookup + insert
                return true;
            }
        }
        return false;
    }
}
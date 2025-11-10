import java.util.*;

public class CommonCharacter {
    
    public static List<String> findCommonCharacters(String[] words) {
        if (words == null || words.length == 0) {
            return new ArrayList<>();
        }
        
        // Count frequency of each character in the first word
        Map<Character, Integer> commonCount = new HashMap<>();
        for (char c : words[0].toCharArray()) {
            commonCount.put(c, commonCount.getOrDefault(c, 0) + 1);
        }
        
        // For each subsequent word, update the common count
        for (int i = 1; i < words.length; i++) {
            Map<Character, Integer> currentCount = new HashMap<>();
            for (char c : words[i].toCharArray()) {
                currentCount.put(c, currentCount.getOrDefault(c, 0) + 1);
            }
            
            // Keep only characters that appear in both maps with minimum frequency
            for (char c : commonCount.keySet()) {
                if (currentCount.containsKey(c)) {
                    commonCount.put(c, Math.min(commonCount.get(c), currentCount.get(c)));
                } else {
                    commonCount.put(c, 0);
                }
            }
        }
        
        // Build result list
        List<String> result = new ArrayList<>();
        for (Map.Entry<Character, Integer> entry : commonCount.entrySet()) {
            for (int i = 0; i < entry.getValue(); i++) {
                result.add(String.valueOf(entry.getKey()));
            }
        }
        
        Collections.sort(result);
        return result;
    }
    
    public static void main(String[] args) {
        String[] A = {"cool", "lock", "cook"};
        
        System.out.println("Input: A = " + Arrays.toString(A));
        List<String> commonChars = findCommonCharacters(A);
        System.out.println("Common characters: " + commonChars);
        
        // Additional test cases
        System.out.println("\nAdditional examples:");
        
        String[] test1 = {"bella", "label", "roller"};
        System.out.println("Input: " + Arrays.toString(test1));
        System.out.println("Output: " + findCommonCharacters(test1));
        
        String[] test2 = {"abc", "def", "ghi"};
        System.out.println("Input: " + Arrays.toString(test2));
        System.out.println("Output: " + findCommonCharacters(test2));
    }
}

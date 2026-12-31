package CompanyPrep.Amazon;

import java.util.List;
import java.util.ArrayList;
public class RestoreIPAddressOptimal {
    public static void main(String[] args) {
        String s = "25525511135";
        List<String> result = restoreIpAddresses(s);
        System.out.println("The result is: "+result);
    }

    public static List<String> restoreIpAddresses(String s){
        List<String> result = new ArrayList<>();
        if(s.length() <=3 || s.length() > 12){return result;}
        backtrack(s, 0, new ArrayList<>(), result);
        return result;
    }

    public static void backtrack(String s, int start, List<String> parts, List<String>result){
        if(parts.size() ==4){
            if(start == s.length()){
                result.add(String.join(".", parts));
            }
            return;
        }

        int slotsLeft = 4 - parts.size();
        int remaining = s.length() - start;
        if(remaining < slotsLeft || remaining > slotsLeft * 3){return;}

        for(int len = 1; len <= 3; len++){
            if(start +len > s.length()){break;}

            String seg = s.substring(start, start + len);
            if(!isValid(seg)){continue;}

            parts.add(seg);
            backtrack(s, start + len, parts, result);
            parts.remove(parts.size() - 1);
        }
    }

    public static boolean isValid(String seg){
        if(seg.length() > 1 && seg.charAt(0) == '0'){return false;}
        return Integer.parseInt(seg) <= 255;
    }
}

/*
 * Time Complexity: O(1)
 *   At most 3^4 candidate splits; LeetCode also bounds s.length() to 12.
 * Space Complexity: O(1) extra, excluding the output list
 */

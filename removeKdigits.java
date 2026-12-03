class Solution {
    public String removeKdigits(String num, int k) {
        StringBuilder stack = new StringBuilder();

        for (char digit : num.toCharArray()){
            while (k > 0 && stack.length() > 0 && stack.charAt(stack.length()-1) > digit){
                stack.deleteCharAt(stack.length() - 1);
                k-- ;
            }
            stack.append(digit);
        }

        while (k > 0){
            stack.deleteCharAt(stack.length() - 1);
            k-- ;
        }

        int leadingZero = 0;
        while (leadingZero < stack.length() && stack.charAt(leadingZero) == '0'){
            leadingZero++ ;

        }

        String result = stack.substring(leadingZero);
        return result.isEmpty() ? "0" : result;
        
    }
}

//Leetcode 402
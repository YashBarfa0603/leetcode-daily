class Solution {
    public String resultingString(String s) {
        char[] chars = s.toCharArray();

        int i = 0; // reads original char
        int j = -1; // maintain resulting string 

        while(i < chars.length){

            if(j >= 0){
                int current = chars[j] - 'a';
                int next = chars[i] - 'a';

                int diff = Math.abs(current - next);

                if(diff == 1 || diff == 25){
                    j--;
                    i++;
                    continue;
                }
            }
            // if now removal 
            j++;
            chars[j] = chars[i];
            i++;
        }
        return new String(chars, 0 , j + 1);
    }
}
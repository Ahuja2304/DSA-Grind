class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int maxi = 0;
        if(n==0){
            return 0;
        }
        for(int i=0;i<n;i++){
            HashSet<Character> set = new HashSet<>();
            for(int j=i;j<n;j++){
                if(!set.contains(s.charAt(j))){
                    maxi = Math.max(maxi,j-i+1);
                    set.add(s.charAt(j));
                }
                else{
                    break;
                }
            }
        }
        return maxi;
    }
}
class Solution {
    public boolean halvesAreAlike(String s) {
        int mid=s.length()/2;
        int count1=0;
        int count2=0;
        boolean alike=false;
        for(int i=0;i<mid;i++){
            char b= Character.toUpperCase(s.charAt(i));
            if(b=='A'||b=='E'||b=='I'||b=='O'||b=='U'){
                count1++;
            }}
        for(int i=mid;i<s.length();i++){
        char b= Character.toUpperCase(s.charAt(i));
        if(b=='A'||b=='E'||b=='I'||b=='O'||b=='U'){
            count2++;
        }
        }
        if(count1==count2){
            alike=true;
        }
   return alike; }
}
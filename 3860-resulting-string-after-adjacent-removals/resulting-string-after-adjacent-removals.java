class Solution {
    public String resultingString(String s) {
      StringBuilder sb=new StringBuilder();
      for(int i=0;i<s.length();i++){
            if(sb.length()>0){
        int diff= Math.abs(sb.charAt(sb.length()-1)-s.charAt(i));
        if(diff==1 || diff==25){
            sb.deleteCharAt(sb.length()-1);
        }
        else{
            sb.append(s.charAt(i));
        }
            }
            else{
                sb.append(s.charAt(i));
            }
            
      }
      return sb.toString();
    }
}
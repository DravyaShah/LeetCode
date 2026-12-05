class Solution {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder();
        int n=s.length();

        for(int i=0;i<n;i++)
        {
            char c=s.charAt(i);
            if(sb.length() > 0)
            {
                char t=sb.charAt(sb.length()-1);
                int val = Math.abs(t-c);

                if(val==1 || val==25)
                {
                    sb.deleteCharAt(sb.length()-1);
                    continue;
                }
            }
            sb.append(c);
        }
        return sb.toString();
    }
}
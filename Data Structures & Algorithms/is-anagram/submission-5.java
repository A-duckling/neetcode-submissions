class Solution {
    public boolean isAnagram(String s, String t) 
    {
        int[] arr = new int[26];
        s.toLowerCase();
        t.toLowerCase();
        boolean ret = s.length() == t.length() ? true : false;

        for (int i = 0; ret && i < s.length(); i++)
        {
            arr[s.charAt(i)-'a']++;
            arr[t.charAt(i)-'a']--;
        }

        for (int i = 0; i < arr.length; i++)
        {
            if (arr[i]!=0)
            {
                ret = false;
            }
        }

        return ret;
    }
}

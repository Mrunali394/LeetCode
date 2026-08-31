class Solution {
    public boolean isAnagram(String s, String t) {
        ///Solution 1 Sorting
        // if(s.length()!=t.length()){
        //     return false;
        // }else{
        //     char[] sArr = s.toCharArray();
        //     char[] tArr = t.toCharArray();

        //     Arrays.sort(sArr);
        //     Arrays.sort(tArr);
            
        //     if( Arrays.equals(sArr , tArr)){
        //         return true ; 
        //     } 
        // }

        if(s.length()!=t.length()){
            return false;
        }
        Map <Character,Integer> smap = new HashMap<>();
        Map <Character,Integer> tmap = new HashMap<>();

        for(int i = 0; i<s.length() ; i++){
            char chs = s.charAt(i);
            char cht = t.charAt(i);

            if(!smap.containsKey(chs)){
                smap.put(chs,1);
            }else{
                smap.put(chs,smap.get(chs)+1);
            }

            if(!tmap.containsKey(cht)){
                tmap.put(cht,1);
            }else{
                tmap.put(cht,tmap.get(cht)+1);
            }

        }

        if(smap.equals(tmap)){
            return true;
        }


        return false;
    }
}

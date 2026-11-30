class LongestCommonPrefix{
    public static void main(String[] args){
        String[] str = {"flower","flow","flight"};
        System.out.println(Demo(str));

    }
    public static String Demo(String[] str){
        if(str==null || str.length==0)
            return "";

        String compare = str[0];
        for(int i = 1 ; i < str.length;i++){
            while(str[i].indexOf(compare) != 0){
                compare = compare.substring(0,compare.length()-1);
            }
            if(compare.isEmpty())
                return "";
        }
        return compare;
    }
    
}
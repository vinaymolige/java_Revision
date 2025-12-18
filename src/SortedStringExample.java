public class SortedStringExample {
    public static void main(String[] args) {
    isAnagram("eagle", "leage");
    }

    static String sortedString(String s){
        char ch []= s.toCharArray();
        for (int i = 0 ; i < ch.length -1; i++){
           for (int j =0; j<ch.length - i-1; j++){
               if (ch[j]>ch[j+1]){
                   char temp = ch[j+1];
                   ch[j+1]=ch[j];
                   ch[j]=temp;
               }
           }
        }
        String sorted= new String(ch);
        return sorted;
    }

    static  void isAnagram(String s , String s2){
        System.out.println("words are "+s+""+s2);
        s =sortedString(s).toLowerCase();
        s2 = sortedString(s2).toLowerCase();

        if (s.equals(s2)){

            System.out.println(" its an anagram");
        }

    }
}



package practiceFrombegeining.StringPractice;

import java.util.Objects;

public class PracticeString {
    static void main() {
        String s = "aeiouxyxz";
        Reverse(s);
        System.out.println(STR."is the String palindrome \{isPalandrome(s)}");
        countVandC(s);
        wordCount();
        SortedString(s);


    }
    static boolean isPalandrome(String s){
        if (Objects.equals(s, Reverse(s))){
            return true ;
        }

        else {
            return false;
        }
    }

    static String Reverse(String s){
        String r = "";
        for (int i = s.length()-1; i >=0; i--){
            r= r+s.charAt(i);
        }
        System.out.println(STR."reversed String \{r.toUpperCase()}");
        return r;
    }
    static void countVandC(String s){
        int vCount=0;
        char[] vowels = {'a', 'i', 'e', 'o', 'u'};
        char [] ch = s.toCharArray();
        for (int i = 0; i < s.length(); i++) {
            for (int j = 0; j < vowels.length; j++) {
                if (ch[i]==vowels[j]){
                    vCount++;
                }
            }
        }
        System.out.println("count vowels " + vCount);
        int ccount=s.length()-vCount;
        System.out.println("count vowels " + ccount);
    }

    static  void wordCount(){
        String s="good morning an heartly welcome to every one";
        char[] ch = s.toCharArray();
        int count =1;
        for (char i : ch){
            if (i==' '){
                count++;
            }
        }
        System.out.println("word count: "+count);
    }
    static void SortedString(String s){
        s=s.toLowerCase();
        char [] ch = new char[s.length()];
        ch=s.toCharArray();
        char cr=ch[0];
        for (int i = 0; i < s.length(); i++) {
            if (cr<ch[i]){
            cr=ch[i];
            }
        }
        for (char ca :ch){
            System.out.println(ca);
        }

    }

}

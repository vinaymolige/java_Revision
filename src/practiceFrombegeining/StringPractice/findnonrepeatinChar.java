package practiceFrombegeining.StringPractice;


public class findnonrepeatinChar {
    static void main() {
        String s= "swiss";


        int [] freq= new int[256];
        for (char ch:s.toCharArray()){
            freq[ch]++;
        }
        for (char ch : s.toCharArray()){
            if (freq[ch]==1){
                System.out.println(STR."first non repeating value is :\{ch}");
                break;
            }

        }
    }



}

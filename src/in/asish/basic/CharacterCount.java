package in.asish.basic;

public class CharacterCount {

    public static void main(String[] args) {

        isCount("ASISH");
    }

    public static void isCount(String s){

      while(s.length()!=0) {
          char c = s.charAt(0);
          String s1 = s.replaceAll(c + "", "");
          int n=s.length()-s1.length();
          System.out.println(c+" ="+n);
          s=s1;
      }

    }
}

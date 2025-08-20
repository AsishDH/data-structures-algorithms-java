package in.asish.basic;

public class TestDuplicateElements {

    public static void main(String[] args) {
        System.out.println("Hello World: ");
        isOccurance("AsishA");
    }

    public  static void isOccurance(String s){

        while(s.length()!=0){

            char c = s.charAt(0);
            String temp = s.replace(c + "", "");
            int count=s.length()-temp.length();
           System.out.println(c+" = "+count);
            s=temp;
        }
    }
}

package in.asish.interview;

public class ExcelColoumnToNumber {


    public static void main(String[] args) {
        System.out.println("hello");
        System.out.println(coloumnNameToNumber("A"));
        System.out.println(coloumnNameToNumber("BA"));
        System.out.println(coloumnNameToNumber("AC"));
    }


    public static int coloumnNameToNumber(String c){

            int result=0;
            for(int i=0;i<c.length();i++){
               char ch= c.charAt(i);

                 int n=ch-'A'+1;

                 result=result*26+n;
            }
            return result;
    }
    public static void isPrime(int n){
        
    }
}

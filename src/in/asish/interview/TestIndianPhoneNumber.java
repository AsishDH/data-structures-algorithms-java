package in.asish.interview;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TestIndianPhoneNumber {


    public static void main(String[] args) {
        System.out.println("Indian");
         if (isValidIndianNumber("09439160292"))System.out.println("Valid");
        else  System.out.println("inValid");


    }

    public static boolean isValidIndianNumber(String s){

                 /*String regax="^(\\+91|0)?[6-9]\\{9}$";

        Pattern p=Pattern.compile(regax);
        Matcher m=p.matcher(s);
         return m.matches();*/

            s.replaceAll("^\\+91|^91","");

              return s.matches("^[6-9]\\d{9}$");
    }
}

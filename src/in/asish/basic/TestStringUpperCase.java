package in.asish.basic;

import java.util.Arrays;
import java.util.List;

public class TestStringUpperCase {

    public static void main(String[] args) {
  System.out.print("Hello");
        List<String> list = Arrays.asList("java", "python", "sql");
        isUpeerCase(list);
    }

    public static void isUpeerCase(List<String> list){

         System.out.println("Hello World");
          for(String s:list){
              System.out.print(s);
          }
    }
}

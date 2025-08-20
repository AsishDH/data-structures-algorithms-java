package in.asish.basic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TestDiamond {

    public static void main(String[] args) {
        List<String> list = Arrays.asList("java", "python", "sql");
        isUpperCase(list).forEach(System.out::println);
        System.out.println(list.size());

        System.out.println(isArmStrong(12345));

    }
    public static List<String> isUpperCase(List<String> list){

        List<String> l = new ArrayList<>();
        for(String s:list){
            l.add(s.toUpperCase());

        }
        return l;
    }

    public static int isArmStrong(int n){

        int count=0;

        while(n!=0){
            count++;
            n/=10;
        }

        return count;

    }
}

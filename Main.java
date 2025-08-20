import java.util.*;
import java.util.steam.Collectors;
class Main {
    public static void main(String[] args) {

        String input="Hello World";
     System.out.println("HI")

        Map<Charater,Long>  map   =  input.toLowerCase().chars().mapToObj(c-
                >(char)c).filter(c->c!='').collect(Collectiors.groupingBy(c-c,LinkedHashMap::new,Collectors.counting()));

        map.entrySet().stream().filter(entry->entry.getValue()>1).forEach(entry->
                System.out,println(entry.getKey()+"  "entry.getValue()));




    }
}
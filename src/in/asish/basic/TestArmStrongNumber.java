package in.asish.basic;

public class TestArmStrongNumber {

    public static void main(String[] args) {
        count();
    }
    public static void count(){
              int n=1234;
          int count=0;
          while(n!=0){
             count++;
              n/=10;
          }
          System.out.print(count);

    }
}

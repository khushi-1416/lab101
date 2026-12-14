public class AppTest{
  public static void main(String[]args){
    int a=10;
    int b=20;
    int sum=a+b;
    System.outprintln("Testing Java Application");
    System.outprintln("Value of a: "+a);
    System.outprintln("Value of b: "+b);
    System.outprintln("Calculated sum: "+sum);
    if(sum==30){
      System.outprintln("Test passed");
    }else{
      throw new RuntimeException("Test failed");
    }
  }

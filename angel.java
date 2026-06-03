package access_modifiers.box1;
public class angel{     // public class
  public  int value = 10;    // public variable
  int va = 2;     // instance and default
    public static void main(String[] args){
          angel n = new angel();
          System.out.println(n.value);
          System.out.println(n.va);
    }
}
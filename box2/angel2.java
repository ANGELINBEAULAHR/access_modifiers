package access_modifiers.box2;
import access_modifiers.box1.angel;
public class angel2 {
    public static void main(String[] args){
    angel n = new angel();
    System.out.println(n.value);   // calling public class value from another package(box1)
   // System.out.println(n.va); // it is default variable as it is belong to different package and class it can not be used here
    }
}

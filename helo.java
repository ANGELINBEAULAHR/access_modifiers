package access_modifiers.box1;
public class helo {
    public static void main(String[] args){
        protectedtrial pro = new protectedtrial();   // object from protectedtrial to use protected varible...etc here
        angel n = new angel();          // public class from other file is used here
        System.out.println(n.value);   // public value from another file,class used here
        System.out.println(n.va);     // default value from another file , class is used here
        System.out.println(pro.number()); // protected variable, class, method used here from another file
    }
}

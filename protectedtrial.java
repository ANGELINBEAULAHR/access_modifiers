package access_modifiers.box1;

public class protectedtrial {
    protected int num = 18;
    protected int number(){
        return num;
    }
    public static void main(String[] args){
        protectedtrial pro = new protectedtrial();
        System.out.println(pro.number());

    }
}

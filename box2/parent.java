package access_modifiers.box2;

import access_modifiers.box1.protectedtrial;

public class parent extends protectedtrial{    // extends is used, because here it calls protected file from another package
    public static void main(String[] args){
    parent pa = new parent();   // object created for this class (not for protected class)
    System.out.println(pa.number());    // calling projected file by parent object with protected fill method
}
}
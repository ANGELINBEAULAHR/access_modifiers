package access_modifiers.box1;

public class privatetrial {

    private int age= 2005;    // private + instance variable
    public static void main(String[] args){
        privatetrial p = new privatetrial();
        privatetrial.help  he = p.new help();               // main class name.subclass new   subclass_object = main class_oject.new  subclass name       (object creation)
        System.out.println(he.check());
        System.out.println(p.age);
        System.out.println(he.dis());
        he.ask();

    }


    private class help{                      // private subclass

        private String name = "angelin";   // private variable
        private int vote = 12;             // private variable

        private String check(){                 // private method + return 
            return name;
        }
        private int dis() {                         // private method + return 
            return vote;
        }

        private void ask(){                                     // private method + without return 
            System.out.println(name);
        }
    }
}

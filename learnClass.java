class Area{
    static void fun1(){
        System.out.println("Area1");
    }
    static void fun2(){
        System.out.println("Area2");
    }
}

public class learnClass {
    static void fun1(){ // only static function can be called under static area 
        System.out.println("A");
    }
    void fun2(){ //this is non static , this can't be called under static area
        System.out.println("B");
    }
    public static void main(String[] args) {
        System.out.println("C");
        fun1();
        // fun2();  // this will give error due to being non static function 
        Area.fun1();
        Area.fun2();
    }
}

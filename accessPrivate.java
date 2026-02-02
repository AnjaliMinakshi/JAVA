class Demo{
    private int x;
    void fun1(){
        x=5;
        System.out.println(x);
    }
}
public class accessPrivate {
    public static void main(String [] args){
        Demo d1 = new Demo();
        d1.fun1();
    }
}

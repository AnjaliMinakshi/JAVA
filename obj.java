class Mahesh{
    int x; //instance(object) member variable
    int y; //instance(object) member variable
    private int w;
    void fun1(){ //instance(object) member function
        System.out.println("Function 1 to print.");
    }
    void fun2(){ //instance(object) member function
        System.out.println("Function 2 to print.");
    }

}
class obj {
    public static void main(String [] args){
        Mahesh m2 = new Mahesh();
        Mahesh m1 = new Mahesh();
        m2.fun1();
        m2.fun2();
        m2.x=5;
        System.out.println(m2.x);
        System.out.println(m1.x); // change in m2 will not be accessed here 
        System.out.println(m2.y);
        // System.out.println(m2.w); // w is private and cannot be accessed from out of the class .
    }
}

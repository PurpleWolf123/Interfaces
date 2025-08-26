interface MyInterface{
    //compiler will treat them as``; public abstract void metod 1 and void method 2 
    public void method1();
    public void method2();

}
public class main implements MyInterface{
    // this class must implement both abstract methods or you'll get a compilation error. Try removing one method and see ghe error
    public void method1(){
        System.out.println("Implementation of method 1");
    }
    public void method2(){
        System.out.println("Implementation of method 2");
    }
    
    public static void main(String[] args){
        MyInterface obj = new main(); //create an object of the class implementing the interface
        obj.method1(); // call method 1
        obj.method2(); //  call method 2
    }
}

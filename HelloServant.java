public class HelloServant extends HelloPOA {
    public String sayHello() {
        System.out.println("sayHello() called");
        return "Hello COBRA !!";
    }
}
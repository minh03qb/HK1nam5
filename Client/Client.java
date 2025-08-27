import org.omg.CORBA.*;
import org.omg.CosNaming.*;
import org.omg.CosNaming.NamingContextPackage.*;

public class Client {
    public static void main(String args[]) throws Exception {

        ORB orb = ORB.init(args, null);


        org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");


        NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);


        String name = "Hello";
        Hello helloImpl = HelloHelper.narrow(ncRef.resolve_str(name));


        System.out.println("Client goi: " + helloImpl.sayHello());
    }
}

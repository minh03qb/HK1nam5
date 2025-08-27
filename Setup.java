import org.omg.CORBA.*;
import org.omg.CosNaming.*;
import org.omg.CosNaming.NamingContextPackage.*;
import org.omg.PortableServer.*;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;

public class Setup {
    public static void main(String args[]) throws Exception {
        System.out.println("Set up CORBA Hello Setup started");


        ORB orb = ORB.init(args, null);

   
        POA rootpoa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
        rootpoa.the_POAManager().activate();


        HelloServant servant = new HelloServant();

        org.omg.CORBA.Object ref = rootpoa.servant_to_reference(servant);


        Hello href = HelloHelper.narrow(ref);

        org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
        NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);


        NameComponent path[] = ncRef.to_name("Hello");
        ncRef.rebind(path, href);

        System.out.println("HelloServant is ready and waiting ...");


        orb.run();
    }
}

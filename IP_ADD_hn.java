 import java.net.InetAddress;
 import java.net.UnknownHostException;
 public class IP_ADD_hn {
    public static void main(String[]args){
        String hostname = "www.google.com";
        try{
            InetAddress address = InetAddress.getByName(hostname);
            String ipAddress = address.getHostAddress();
            System.out.println("IP address of "+hostname+":"+ ipAddress);

        }catch(UnknownHostException e){
            System.err.println("Error: Could not find IP address for "+ hostname);
            e.printStackTrace();
        }
    }


    
}

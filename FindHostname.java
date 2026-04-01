import java.net.InetAddress;
 import java.net.UnknownHostException;
 public class FindHostname {
    public static void main(String[]args){
        String ipAddress = "216.239.38.120";
        try{
            InetAddress address = InetAddress.getByName(ipAddress);
            String hostname = address.getHostName();
            System.out.println("HostName for" + ipAddress+":"+ hostname);
        }catch(UnknownHostException e){
            System.err.println("Error: Could not find hostname for "+ ipAddress);
            e.printStackTrace();
        }
    }
    
}

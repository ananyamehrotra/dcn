import java.net.*;
import java.util.*;
class UdpClient{
        public static void main(String[] args) throws Exception{
                int port=5000;
                DatagramSocket socket=new DatagramSocket();
                InetAddress add=InetAddress.getByName("localhost");

                Scanner sc=new Scanner(System.in);
                System.out.println("Enter the msg, exit to quit");
                while(true){
                        System.out.println(">");
                        if(!sc.hasNextLine())break;
                        String m=sc.nextLine();
                        byte[] data=m.getBytes();
                        DatagramPacket packet=new DatagramPacket(data,data.length,add,port);
                        socket.send(packet);
                        if(m.trim().equalsIgnoreCase("exit"))break;
                }
                System.out.println("client closed");
                socket.close();
        }
}

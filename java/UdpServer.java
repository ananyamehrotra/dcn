import java.net.*;
class UdpServer{
        public static void main(String[] args) throws Exception{
                int port=5000;
                DatagramSocket socket=new DatagramSocket(port);
                System.out.println("server is waiting at port: "+port);

                byte[] buffer=new byte[1024];

                while(true){
                        DatagramPacket packet=new DatagramPacket(buffer,buffer.length);
                        socket.receive(packet);
                        String m=new String(packet.getData(),0,packet.getLength());
                        System.out.println("recieved from: "+packet.getAddress()+":"+packet.getPort()+"->"+m);
                        if(m.trim().equalsIgnoreCase("exit")){System.out.println("client ended");
                        break;}
                }
                socket.close();
        }
}

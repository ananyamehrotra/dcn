import java.io.*;
import java.net.*;

public class TcpServer{
        public static void main(String[] args) throws IOException{
                int port=5000;
                ServerSocket ss=new ServerSocket(port);

                System.out.println("Server has started at port: "+port);

                Socket socket=ss.accept();
                System.out.println("Client accepted: "+socket.getInetAddress());
                BufferedReader in= new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out=new PrintWriter(socket.getOutputStream(),true);
                String filename=in.readLine();
                System.out.println("the file requested is: "+filename);
                File f=new File(filename);

                if(f.exists()&&f.isFile()){
                        BufferedReader fr=new BufferedReader(new FileReader(f));
                        String line;
                        while((line=fr.readLine())!=null){
                                out.println(line);
                        }
                        fr.close();
                        System.out.println("file content sent to client.");
                }
                else{
                        out.println("Error: file not found");
                }
                out.close();
                in.close();
                socket.close();
                ss.close();
        }
}

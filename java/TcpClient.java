import java.io.*;
import java.net.*;
import java.util.*;

public class TcpClient{
        public static void main(String[] args) throws IOException{
                int port=5000;
                String host="localhost";

                Socket socket=new Socket(host,port);
                System.out.println("connected to server: "+host+":"+port);

                Scanner sc=new Scanner(System.in);
                System.out.println("enter the filename: ");
                String filename=sc.nextLine();

                PrintWriter out=new PrintWriter(socket.getOutputStream(),true);
                BufferedReader in=new BufferedReader(new InputStreamReader(socket.getInputStream()));

                out.println(filename);
                System.out.println("contents from server:----------");
                String line;
                while((line=in.readLine())!=null)System.out.println(line);

                socket.close();
        }
}

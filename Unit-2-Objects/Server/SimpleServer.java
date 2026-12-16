package Server;

import java.util.*;
import java.util.concurrent.ExecutionException;
import java.io.*;
import java.net.*;


public class SimpleServer {
    private ServerSocket serverSocket;
    private Socket socket;
    private PrintWriter out;
    private Scanner in;

    public SimpleServer(int port) throws Exception{
        serverSocket=new ServerSocket(port);

    }
    public void acceptClient()throws Exception {
        socket=serverSocket.accept();
        in=new Scanner(socket.getInputStream());
        out=new PrintWriter(socket.getOutputStream(), true);
    }
    public String receiveMessage(){
        return in.nextLine();

    }
    public void sendMessage(String msg){
        out.println(msg);
        out.flush(); 
    }
    public void close() throws Exception{
        serverSocket.close();
        socket.close();
        in.close();
        out.close();
    }
    public static void main(String[] args){
        Scanner input=new Scanner(System.in);
        try {
            SimpleServer server=new SimpleServer(9090); 
            server.acceptClient();
            while(true){
                String message=input.nextLine();
                server.sendMessage(message);

                String response=server.receiveMessage();
                System.out.println("Client: "+response);
                
                if(response.equals("stop")){
                    break;
                }
            }
            server.close();
        }catch(Exception e){
        }
    }
}

    
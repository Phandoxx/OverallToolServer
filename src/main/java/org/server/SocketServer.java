package org.server;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class SocketServer {

    public String startServer() throws Exception {
        ServerSocket server = new ServerSocket(12345);
        System.out.println("Server started on port 12345");

        Socket socket = server.accept();
        System.out.println("Client connected: " + socket.getInetAddress());

        BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

        output.println("Hello from server!");

        String line;
        while ((line = input.readLine()) != null) {
            System.out.println("Client: " + line);
            output.println("Echo: " + line);
        }

        socket.close();
        server.close();

        return null;
    }
}

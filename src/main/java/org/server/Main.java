package org.server;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws Exception {
        SocketServer server = new SocketServer();
        server.startServer();
    }
}

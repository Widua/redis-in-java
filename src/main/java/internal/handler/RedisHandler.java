package internal.handler;

import internal.response.RedisResponseWriter;

import java.io.IOException;
import java.net.Socket;

public class RedisHandler implements Runnable {
    private final Socket socket;

    public RedisHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (
                var input = socket.getInputStream();
                var output = socket.getOutputStream()
        ) {
            var responseWriter = new RedisResponseWriter(output);

            while (socket.isConnected()) {
                var buff = new byte[32];
                input.read(buff);
                responseWriter.writeMessage("PONG");
            }


        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

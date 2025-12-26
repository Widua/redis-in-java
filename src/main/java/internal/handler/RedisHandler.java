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
                socket;
                var input = socket.getInputStream();
                var output = socket.getOutputStream()
        ) {
            var responseWriter = new RedisResponseWriter(output);

            responseWriter.writeMessage("PONG");

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

package internal.response;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

public class RedisResponseWriter {

    private final OutputStream out;

    public RedisResponseWriter(OutputStream out) {
        this.out = out;
    }

    public void writeMessage(String message) {
        try {
            out.write("+".getBytes(StandardCharsets.UTF_8));
            out.write(message.getBytes(StandardCharsets.UTF_8));
            out.write('\r');
            out.write('\n');
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }

    }
}

import internal.handler.RedisHandler;

void main() {

    ServerSocket serverSocket = null;
    Socket clientSocket = null;
    int port = 6379;
    try (var ex = Executors.newVirtualThreadPerTaskExecutor()) {
        serverSocket = new ServerSocket(port);
        serverSocket.setReuseAddress(true);

        while (!serverSocket.isClosed()) {
            clientSocket = serverSocket.accept();
            ex.execute(new RedisHandler(clientSocket));
        }

    } catch (IOException e) {
        IO.println("IOException: " + e.getMessage());
    } finally {
        try {
            if (clientSocket != null) {
                clientSocket.close();
            }
        } catch (IOException e) {
            IO.println("IOException: " + e.getMessage());
        }
    }
}

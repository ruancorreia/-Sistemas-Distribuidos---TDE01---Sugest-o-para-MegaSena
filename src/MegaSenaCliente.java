import java.io.DataInputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.UnknownHostException;

public class MegaSenaCliente {

    private static final String SERVER_HOST = "localhost";
    private static final int SERVER_PORT = 12345;
    private static final int NUM_NUMBERS = 6;

    public static void main(String[] args) {
        System.out.println("Cliente MegaSena iniciado. Conectando a " + SERVER_HOST + " na porta " + SERVER_PORT + "...");

        try (Socket socket = new Socket(SERVER_HOST, SERVER_PORT);
             DataInputStream inputStream = new DataInputStream(socket.getInputStream())) {

            System.out.println("Conexão estabelecida com sucesso. Aguardando números...");


            byte[] receivedNumbers = new byte[NUM_NUMBERS];


            inputStream.readFully(receivedNumbers);


            System.out.println("\nNúmeros recebidos do servidor:");
            for (int i = 0; i < receivedNumbers.length; i++) {
                System.out.println("Posição " + (i + 1) + ": " + receivedNumbers[i]);
            }

            System.out.println("\nNúmeros do sorteio:");
            System.out.print("[");
            for (int i = 0; i < receivedNumbers.length; i++) {
                System.out.print(receivedNumbers[i]);
                if (i < receivedNumbers.length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");

        } catch (UnknownHostException e) {
            System.err.println("Erro: Host do servidor não encontrado. Verifique se o endereço está correto.");
        } catch (IOException e) {
            System.err.println("Erro de I/O: Falha na comunicação com o servidor. " +
                    "Certifique-se de que o servidor está em execução.");
            e.printStackTrace();
        }
    }
}
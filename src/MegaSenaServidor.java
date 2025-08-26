import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class MegaSenaServidor {

    private static final int PORT = 12345;
    private static final int NUM_NUMBERS = 6;
    private static final int MAX_VALUE = 60;
    private static final int MIN_VALUE = 1;

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Servidor MegaSena iniciado. Aguardando conexões na porta " + PORT + "...");

            while (true) {
                try (Socket clientSocket = serverSocket.accept();
                     DataOutputStream outputStream = new DataOutputStream(clientSocket.getOutputStream())) {

                    System.out.println("Cliente conectado de: " + clientSocket.getInetAddress());

                    // 1. Gerar os 6 números únicos
                    byte[] sortedNumbers = generateMegaSenaNumbers();

                    System.out.println("Números sorteados e enviados: " + formatNumbers(sortedNumbers));

                    // 2. Enviar o array de bytes para o cliente
                    outputStream.write(sortedNumbers);
                    outputStream.flush();

                    System.out.println("Dados enviados com sucesso. Fechando conexão com o cliente.");

                } catch (IOException e) {
                    System.err.println("Erro na comunicação com o cliente: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("Erro ao iniciar o servidor: " + e.getMessage());
        }
    }


    private static byte[] generateMegaSenaNumbers() {
        Set<Integer> uniqueNumbers = new HashSet<>();
        Random random = new Random();

        while (uniqueNumbers.size() < NUM_NUMBERS) {

            int number = random.nextInt(MAX_VALUE) + MIN_VALUE;
            uniqueNumbers.add(number);
        }


        byte[] byteArray = new byte[NUM_NUMBERS];
        int i = 0;
        for (Integer number : uniqueNumbers) {
            byteArray[i++] = number.byteValue();
        }

        return byteArray;
    }


    private static String formatNumbers(byte[] numbers) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < numbers.length; i++) {
            sb.append(numbers[i]);
            if (i < numbers.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}
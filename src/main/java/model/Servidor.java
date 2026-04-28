package model;

import java.io.*;
import java.net.*;
import java.util.concurrent.*;

public class Servidor {
    private static final int PUERTO = 5000;
    private static Almacen almacen = new Almacen();
    private static Semaphore sem = new Semaphore(3);

    public static void main(String[] args) throws IOException {
        ServerSocket server = new ServerSocket(PUERTO);
        ExecutorService pool = Executors.newFixedThreadPool(5);

        System.out.println("Servidor activo...");

        while (true) {
            Socket cliente = server.accept();
            pool.execute(new ManejadorCliente(cliente));
        }
    }

    static class ManejadorCliente implements Runnable {
        private Socket socket;

        public ManejadorCliente(Socket socket) {
            this.socket = socket;
        }

        public void run() {
            try (
                    BufferedReader in  = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                    PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            ) {
                String linea = in.readLine();

                sem.acquire(); // 🔥 CONTROL CON SEMÁFORO

                String[] partes = linea.split(" ");
                String respuesta = "";

                if (partes[0].equals("READ")) {
                    int id = Integer.parseInt(partes[1]);
                    respuesta = almacen.consultarStock(id);
                } else if (partes[0].equals("UPDATE")) {
                    int id = Integer.parseInt(partes[1]);
                    int cambio = Integer.parseInt(partes[2]);
                    respuesta = almacen.actualizarStock(id, cambio);
                } else {
                    respuesta = "Comando inválido";
                }

                out.println(respuesta);

                sem.release(); // 🔥 LIBERAR

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
package model;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 5000);

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        Scanner sc = new Scanner(System.in);

        String comando = "";

        while (!comando.equals("QUIT")) {
            System.out.println("Ingrese comando: \n- READ <id>\n- UPDATE <id> <cantidad>\n- QUIT");
            comando = sc.nextLine();

            if (comando.startsWith("UPDATE")) {
                String[] partes = comando.split(" ");
                int id = Integer.parseInt(partes[1]);
                int cantidad = Integer.parseInt(partes[2]);

                // 🔥 convertir a negativo (simula compra)
                comando = "UPDATE " + id + " -" + Math.abs(cantidad);
            }

            out.println(comando);

            String respuesta = in.readLine();
            System.out.println("Servidor: " + respuesta);
        }

        socket.close();
    }
}
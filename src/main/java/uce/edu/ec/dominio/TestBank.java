package uce.edu.ec.dominio;
import java.util.Scanner;

public class TestBank {
    private static Banco bank;

    public static void main(String[] args) {

        bank = new Banco(5);

        bank.agregar("Jane", "Simms", "Cajero");
        bank.agregar("Owen", "Bryant", "Supervisor");
        bank.agregar("Tim", "Soley", "Gerente");
        bank.agregar("Maria", "Soley", "Director");
        bank.agregar("Juan", "Perez", "Cajero");

        Scanner in = new Scanner(System.in);

        int opt = in.nextInt();

        if (opt == 1) {
            editar();
        }
        else if (opt == 2) {
            eliminar(0);
        }
        else if (opt == 3) {
            eliminar(4);
        }
        else if (opt == 4) {
            eliminar(1);
        }

        in.close();
    }

    public static void editar() {

        bank.editar(0, "Pedro", "Fernandez", "Cajero Vip");
        bank.editar(4, "Ana", "Mora", "Auxiliar");

        System.out.println("********\r\n" +
                "Editar empleados\r\n" + bank.consultar());
    }

    public static void eliminar(int pos) {

        bank.borrar(pos);

        System.out.println("********\r\n" +
                "Eliminar empleados \r\n" + bank.consultar());
    }
}
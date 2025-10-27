package preentregaJFA;

import java.util.Scanner;

public abstract class CRUDBase<T> {

    protected final Scanner scanner = new Scanner(System.in);

    public void create() {};
    public void read() {} ;
    public void update() {};
    public void delete() {};

    public void displayMenu() {
        System.out.println("===================\n1.Crear\n2.Leer\n3.Actualizar\n4.Eliminar\n===================\n0.Salir");
    }


    protected int readInt(String inMessage) {

        while (true) {
        try {
            System.out.println(inMessage);
            String input = scanner.nextLine();
            return Integer.parseInt(input.trim());
        } catch (Exception e) {
            System.out.println("ERROR: INSERTE UN ENTERO");
        }
    }
}

    protected double readDouble(String inMessage) {

        while (true) {
        try {
            System.out.println(inMessage);
            String input = scanner.nextLine();
            return Double.parseDouble(input.trim());
        } catch (Exception e) {
            System.out.println("ERROR: INSERTE UN NUMERO CON DECIMAL");
        }
    }

    }

    protected String readString(String inMessage) {

            System.out.println(inMessage);
            String input = scanner.nextLine().trim();
            return input;

    }

}

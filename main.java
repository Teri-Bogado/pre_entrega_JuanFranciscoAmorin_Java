package preentregaJFA;

import java.util.ArrayList;

public class main {

    public static void main(String[] args) {

        ArrayList<Pelicula> peliculas = new ArrayList<>();
        ArrayList<Categoria> categorias = new ArrayList<>();

        CRUDPelicula crudP = new CRUDPelicula(peliculas, categorias);
        CRUDCategoria crudC = new CRUDCategoria(categorias);

        int select = 0;

        do {

            System.out.println("MENU PRINCIPAL\n==================\n1.CRUD Películas\n2.CRUD Categorías\n0.Salir\n");
            select = crudP.readInt("INGRESE UNA SELECCION");
            switch (select) {
                case 1:
                    crudP.mainMenu();
                    break;
                case 2:
                    crudC.mainMenu();
                    break;
                case 0:
                    System.out.println("SALIENDO DEL PROGRAMA");
                    break;
                default:
                    System.out.println("SELECCION INVALIDA");
                    break;

            }
            System.out.println("\n----------------------\n");
        } while (select != 0);

    }

}

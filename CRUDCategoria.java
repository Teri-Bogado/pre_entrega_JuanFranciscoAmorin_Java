package preentregaJFA;

import java.util.ArrayList;

public class CRUDCategoria extends CRUDBase<Categoria> {

    ArrayList<Categoria> categorias = new ArrayList<>();

    public CRUDCategoria(ArrayList<Categoria> categorias) {
        this.categorias = categorias;

    }

    @Override
    public void displayMenu() {
        System.out.println("MENU CATEGORIAS");
        super.displayMenu();
    }

    public void mainMenu() {
        int select = 0;
        do {

            displayMenu();
            select = readInt("\nINGRESE UNA SELECCION");

            switch (select) {
                case 1:
                    create();
                    break;
                case 2:
                    read();
                    break;
                case 3:
                    update();
                    break;
                case 4:
                    delete();
                    break;
                case 0:
                    System.out.println("Saliendo del menú.");
                    break;
                default:
                    System.out.println("ERROR, seleccion invalida");
                    break;
            }

            System.out.println("\n----------------------\n");
        } while (select!= 0);

    }

    @Override
    public void create() {
        String name = readString("Ingrese el nombre de la categoría:");
        String type = readString("Ingrese el tipo de categoría (Pelicula, Juego, Album)");

        Categoria c = new Categoria(name, type);

        categorias.add(c);
    }

    @Override
    public void read() {

        if (categorias.isEmpty()) {
            System.out.println("NO HAY CATEGORIAS");
        } else {
            boolean found = false;
            for (Categoria c : categorias) {
                if (c.getActive()) {
                    found = true;
                    System.out.println(c.toString());

                }
            }
            if (!found) {
                System.out.println("NO HAY CATEGORIAS");
            }
        }
    }

    @Override
    public void update() {
        int id = readInt("Ingrese un id");
        boolean found = false;
        for (Categoria c : categorias) {
            if (c.getID() == id && c.getActive()) {
                found = true;
                String name = readString("Ingrese un nuevo nombre para " + c.getName());
                String type = readString("Ingrese un nuevo tipo para " + c.getType());

                c.setName(name);
                c.setType(type);
                break;
            }
        }
        if (!found) {
            System.out.println("NO EXISTE ESA CATEGORIA");
        }

    }

    @Override
    public void delete() {
        int id = readInt("Ingrese el id de la categoría a eliminar");

        boolean found = false;

        for (Categoria c : categorias) {
            if (c.getID() == id && c.getActive()) {
                found = true;
                c.setActive(false);
                System.out.println("Categoria eliminada");
            }
        }
        if (!found) {
            System.out.println("CATEGORIA NO ENCONTRADA");
        }
    }
}

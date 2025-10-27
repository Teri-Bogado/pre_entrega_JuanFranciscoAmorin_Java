package preentregaJFA;

import java.util.ArrayList;

public class CRUDPelicula extends CRUDBase<Pelicula> {

    private final ArrayList<Pelicula> peliculas;
    private final ArrayList<Categoria> categorias;

    public CRUDPelicula(ArrayList<Pelicula> peliculas, ArrayList<Categoria> categorias) {
        this.peliculas = peliculas;
        this.categorias = categorias;
    }

    @Override
    public void displayMenu() {
        System.out.println("MENU PELICULAS\n");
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
        } while (select != 0);

    }

    @Override
    public void create() {

        // Checkeo que haya categorías
        if (categorias.isEmpty()) {
            System.out.println("Error: No hay categorías. Cree una primero.");
            return;
        }

        // Checkeo que haya categorias de peliculas, porque ponerle RPG (Genero de
        // videojuego) a una pelicula no tendria sentido, por ejemplo.

        boolean foundCats = false;
        boolean activeCats = false;
        for (Categoria c : categorias) {
            if (c.getType().equalsIgnoreCase("pelicula")) {
                foundCats = true;

                // Checkeo tambien que haya categorías activas. Si al menos hay una, pasa la
                // prueba
                // y el booleano se pone true.
                if (c.getActive()) {
                    activeCats = true;
                }
            }

        }

        if (!foundCats || !activeCats) {
            System.out.println("NO EXISTEN CATEGORIAS PARA PELICULAS");
            return;
        }

        // Empieza la creacion de la pelicula
        String name = readString("Ingrese un titulo:");

        ArrayList<Double> userScore = new ArrayList<>();
        ArrayList<Double> criticScore = new ArrayList<>();

        // Puntajes de la peli.
        System.out.println("Ingrese tres puntajes de usuarios con numero decimal");
        for (int i = 0; i < 3; i++) {
            double score = readDouble("");
            userScore.add(score);
        }

        System.out.println("Ingrese tres puntajes de critica con numero decimal");
        for (int i = 0; i < 3; i++) {
            double score = readDouble("");
            criticScore.add(score);
        }

        // Otras caracteristicas de la peli
        int duration = readInt("Ingrese duración de la película en minutos");

        String director = readString("Ingrese el nombre del director");

        String leadingActor = readString("Ingrese nombre del actor/la actriz principal");

        System.out.println("Categorías:");

        // Foreach para mostrar las categorías solo de películas.
        for (Categoria cat : categorias) {

            if (cat.getActive() && cat.getType().equalsIgnoreCase("pelicula")) {
                System.out.println(cat.getID() + " - " + cat.getName());
            }

        }

        // Checkeo que la categoría exista y sea de película.

        boolean successfulCategory = false;
        Categoria select = null;

        while (!successfulCategory) {
            int catId = readInt("Elegí id de categoría:");

            for (Categoria cat : categorias) {
                if (cat.getID() == catId && cat.getType().equalsIgnoreCase("pelicula")) {
                    select = cat;
                    successfulCategory = true;
                    break;
                }
            }

            System.out.println("INGRESE UNA CATEGORIA VALIDA.");
            
        }

        // todo está en orden, se crea la pelicula.
        if (select != null) {
            peliculas.add(new Pelicula(name, userScore, criticScore, select, duration, director, leadingActor));
            System.out.println("Artículo creado.");
        } else {
            System.out.println("Categoría inválida.");
        }

    }

    @Override
    public void update() {

        // Checkeo que hayan peliculas
        if (peliculas.isEmpty()) {
            System.out.println("NO HAY PELICULAS, CREE UNA PRIMERO");
            return;
        }

        // Checkeo que hayan peliculas activas
        boolean activeMovies = false;
        for (Pelicula p : peliculas) {
            if (p.getActive()) {
                // con que haya una sola alcanza.
                activeMovies = true;
                break;
            }

        }

        // De no haber peliculas activas, retorno con error.
        if (!activeMovies) {
            System.out.println("NO HAY PELICULAS ACTIVAS");
            return;
        }

        // Aca comienza el verdadero Update

        for (Pelicula p : peliculas) {
            if (p.getActive()) {
                System.out.println(p.getId() + " - " + p.getName());
            }
        }

        int selectId = readInt("Seleccione el ID de la película a editar.");

        boolean selectedMovieSuccess = false;
        for (Pelicula p : peliculas) {
            if (p.getId() == selectId) {
                selectedMovieSuccess = true;
                String newName = readString("Ingrese un nuevo nombre");
                p.setName(newName);

                ArrayList<Double> newUserScore = new ArrayList<>();
                ArrayList<Double> newCriticScore = new ArrayList<>();

                // Puntajes de la peli.
                System.out.println("Ingrese tres puntajes de usuarios con numero decimal");
                for (int i = 0; i < 3; i++) {
                    double score = readDouble("");
                    newUserScore.add(score);
                }
                p.setUserScore(newUserScore);

                System.out.println("Ingrese tres puntajes de critica con numero decimal");
                for (int i = 0; i < 3; i++) {
                    double score = readDouble("");
                    newCriticScore.add(score);
                }
                p.setCriticScore(newCriticScore);

                // muestro categorias de pelicula y que esten activas
                for (Categoria cat : categorias) {

                    if (cat.getActive() && cat.getType().equalsIgnoreCase("pelicula")) {
                        System.out.println(cat.getID() + " - " + cat.getName());
                    }

                }

                // Checkeo que la categoría exista y sea de película.

                boolean successfulCategory = false;
                Categoria newCat = null;

                while (!successfulCategory) {
                    int catId = readInt("Elegí id de categoría:");

                    for (Categoria cat : categorias) {
                        if (cat.getID() == catId && cat.getActive() && cat.getType().equalsIgnoreCase("pelicula")) {
                            newCat = cat;
                            successfulCategory = true;
                            break;
                        }

                    }

                    if (!successfulCategory) {
                        System.out.println("Ingrese una categoria valida.");
                    }

                }
                

                p.setCategory(newCat);

                int newDuration = readInt("Ingrese una nueva duración en minutos");

                p.setDuration(newDuration);

                String newDirector = readString("Ingrese un nuevo nombre para el/la director/a");

                p.setDirector(newDirector);

                String newActor = readString("Ingrese un nuevo nombre para el/la actor/actriz");

                p.setLeadingActor(newActor);

                System.out.println(p.getName() + " actualizada con éxito.");

                break;
            } 
            if (!selectedMovieSuccess) {
                System.out.println("Selección inválida.");
            }
        }

    }

    @Override
    public void read() {
        if (peliculas.isEmpty()) {
            System.out.println("No hay películas cargadas.");
        } else {
            for (Pelicula p : peliculas) {

                if (p.getActive()) {
                    System.out.println(p);
                    System.out.println("\n");
                }
            }
        }
    }

    @Override
    public void delete() {
        int id = readInt("INGRESE EL ID DEL FILM A ELIMINAR.");

        for (Pelicula p : peliculas) {

            if (p.getId() == id && p.getActive() == true) {
                p.setActive(false);
                System.out.println("EL PRODUCTO HA SIDO ELIMINADO");
                break;
            }

            else {
                System.out.println("LA PELICULA NO EXISTE");
            }

        }
    }
}

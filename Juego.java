package preentregaJFA;

import java.util.ArrayList;

public class Juego extends Media{

    private String developer;
    private double price;

    public Juego(String name, ArrayList<Double> userScore, ArrayList<Double> criticScore, Categoria cat, String developer, double price) {
        super(name, userScore, criticScore, cat);
        this.developer = developer;
        this.price = price;
    }

    public String getDeveloper() {
        return developer;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setDeveloper(String developer) {
        this.developer = developer;
    }


}

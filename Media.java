package preentregaJFA;

import java.util.ArrayList;

public abstract class Media implements Entry {

    private int id;
    private String name;
    private ArrayList<Double> userScore;
    private ArrayList<Double> criticScore;
    private Categoria category;
    private boolean active;
    private static int amount = 1;

    public Media() {
    }

    public Media(String name, ArrayList<Double> userScore, ArrayList<Double> criticScore, Categoria cat) {
        this.id = amount;
        amount++;
        active = true;
        this.name = name;
        this.userScore = userScore;
        this.criticScore = criticScore;
        this.category = cat;

    }

    public boolean getActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Double> getUserScore() {
        return userScore;
    }

    public ArrayList<Double> getCriticScore() {
        return criticScore;
    }

    public Categoria getCategory() {
        return category;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUserScore(ArrayList<Double> userScore) {
        this.userScore = userScore;
    }

    public void setCriticScore(ArrayList<Double> criticScore) {
        this.criticScore = criticScore;
    }

    public void setCategory(Categoria category) {
        this.category = category;
    }

    public void calcularPromedioUsuarios() {

        double promedio = 0;

        for (Double double1 : userScore) {
            promedio = promedio + double1;
        }

        promedio = promedio / (userScore.size());
        System.out.println("Puntaje Promedio de Usuarios: " + promedio);

    }

    public void calcularPromedioCritica() {

        double promedio = 0;

        for (Double double1 : criticScore) {
            promedio = promedio + double1;
        }

        promedio = promedio / (criticScore.size());
        System.out.println("Puntaje Promedio de la Crítica: " + promedio);

    }

    public String toString() {

        String userScoreString = "";
        String criticScoreString = "";
        for (Double double1 : userScore) {

            userScoreString = userScoreString.concat(double1 + ", ");

        }

        userScoreString = userScoreString.trim().substring(0, userScoreString.length() - 2);

        for (Double double1 : criticScore) {
            criticScoreString = criticScoreString.concat(double1 + ", ");

        }

        criticScoreString = criticScoreString.trim().substring(0, criticScoreString.length() - 2);
        return "Media{id=" + id + ", nombre='" + name + "', UserScore=(" + userScoreString + "), CritcScore=("
                + criticScoreString + ")}";
    }

}

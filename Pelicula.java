package preentregaJFA;
import java.util.ArrayList;

public class Pelicula extends Media {

private int duration;
private String director;
private String leadingActor;

public Pelicula(String name, ArrayList<Double> userScore, ArrayList<Double> criticScore, Categoria cat, int duration, String director, String leadingActor) {
    super(name, userScore, criticScore, cat);

    this.duration = duration;
    this.director = director;
    this.leadingActor = leadingActor;

}

public int getDuration() {
    return duration;
}
public String getDirector() {
    return director;
}

public String getLeadingActor() {
    return leadingActor;
}

public void setDuration(int duration) {
    this.duration = duration;
}
public void setDirector(String director) {
    this.director = director;
}

public void setLeadingActor(String leadingActor) {
    this.leadingActor = leadingActor;
}

@Override
    public String toString() {      // Representación legible
        
        return super.toString() + "Pelicula: {Duración en minutos: " + duration +" , Director: '" +director +"', Actor/Actriz principal '" +leadingActor +"'}";
    }
}

package preentregaJFA;

public class Categoria {
private int id;
private String name;
private String type;
private boolean active;

private static int counter = 1;

public Categoria(String name, String type) {
    this.id = counter++;
    this.name = name;
    this.type = type;
    active = true;
}

public boolean getActive() {
    return active;
}

public void setActive(boolean active) {
    this.active = active;
}

public int getID() {
    return id;
}

public String getName() {
    return name;
}

public String getType() {
    return type;
}

public void setName(String name) {
 this.name = name;
}

public void setType(String type) {
    this.type = type;
}

@Override
public String toString() {
    return "Categoría: {ID = " +id +", Name = '" + name +"', Type = '"+type +"'}";
}

}

package equipoluca;

public abstract class Animal {
    protected String nombre;
    protected int edad;

    public Animal(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public abstract void hacerSonido();
    public abstract void moverse();
    
    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }
}
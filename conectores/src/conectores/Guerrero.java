package conectores;

public class Guerrero {
    private String nombre;
    private double vitalidad;
    private double armadura;
    private double x;
    private double y;

    public Guerrero(String nombre){
        this.nombre = nombre;
        this.vitalidad = 500;
        this.armadura = 800;
    }
    public Guerrero(String nombre, double x, double y){
        this(nombre);
        this.x = x;
        this.y = y;
    }
    public String getNombre(){
        return nombre;
    }

    public double getVitalidad(){
        return vitalidad;
    }
    public double getArmadura(){
        return armadura;
    }
    public double getX(){
        return x;
    }
    public double getY(){
        return y;
    }
    public void setX(double x){
        this.x = x;
    }
    public void setY(double y){
        this.y = y;
    }
    public void mover(double inc_x, double inc_y){
        x += inc_x;
        y += inc_y;
    }
    public void recibeDano(double cantidad){
        if (armadura >= cantidad){
            armadura -= cantidad;
        }else{
            double restante = cantidad - armadura;
            armadura = 0;
            vitalidad -= restante;
        }
    }
    public String toString(){
        return "Nombre: " + nombre +
               ", Vida: " + vitalidad +
               ", Armadura: " + armadura +
               ", Posición: (" + x + ", " + y + ")";
    }
}

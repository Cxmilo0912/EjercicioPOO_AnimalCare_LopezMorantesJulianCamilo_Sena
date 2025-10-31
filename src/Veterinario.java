public class Veterinario extends Persona implements Reportable{

    private String especialidad;
    private double salarioBase;

    public Veterinario(String nombre, String identificacion, int edad, String especialidad, double salarioBase) {
        super(nombre, identificacion, edad);
        this.especialidad = especialidad;
        this.salarioBase = salarioBase;
    }

    public Veterinario(String nombre, String identificacion){
        super(nombre,identificacion,0);
        this.salarioBase = 0;
    }

    //Encapsulación


    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    @Override
    public String describir(){
        return "Soy un veterinario especializado en " + especialidad + ".";
    }

    @Override
    public double calcularPago() {
        return salarioBase * 1.10;
    }

    public String atenderMascota (String nombreMascota){
        return "El veterinario atendió a " + nombreMascota;
    }

    @Override
    public String generarReporte(){
        return "Reporte Veterinario: nombre= " + getNombre() +
                ", especialidad: " + getEspecialidad() +
                ", salarioBase: " + salarioBase;
    }

    public String toString(){
        return super.toString() + ", especialidad: " + especialidad + ", salarioBase: " + salarioBase;
    }




}

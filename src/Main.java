import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            System.out.println("\n===BIENVENIDO A LA CLINICA VETERINARIA ANIMALCARE===\n");
            System.out.println("Ingrese el nombre de la mascota: ");
            String nombreMascota = sc.nextLine();
            System.out.println("Ingrese nombre del Veterinario: ");
            String nombreV = sc.nextLine();
            System.out.println("Ingrese identificacion del Veterinario: ");
            String numeroIdentificacionV = sc.nextLine();
            System.out.println("Ingrese edad del Veterinario: ");
            int edadV = Integer.parseInt(sc.nextLine());
            System.out.println("Ingrese especialidad del Veterinario: ");
            String especialidadV = sc.nextLine();
            System.out.println("Ingrese salario base del Veterinario: ");
            double salarioBaseV = Double.parseDouble(sc.nextLine());

            Veterinario v1 = new Veterinario (nombreV, numeroIdentificacionV,edadV,especialidadV,salarioBaseV);
            System.out.println(v1.atenderMascota(nombreMascota));
            System.out.println("\n\n");



            System.out.println("Ingrese nombre del asistente: ");
            String nombreA = sc.nextLine();
            System.out.println("Ingrese identificacion del asistente: ");
            String identificacionA = sc.nextLine();
            System.out.println("Ingrese edad del asistente: ");
            int edadA = Integer.parseInt(sc.nextLine());
            System.out.println("Ingrese turnos trabajados por el asistente: ");
            int turnosTrabajadosA = Integer.parseInt(sc.nextLine());
            System.out.println("Ingrese el pago por turno del asistente: ");
            double pagoPorTurnoA = Double.parseDouble(sc.nextLine());
            System.out.println("\n\n");


            Asistente a1 = new Asistente(nombreA,identificacionA,edadA,turnosTrabajadosA,pagoPorTurnoA);




            System.out.println("Ingrese nombre del pasante: ");
            String nombreP = sc.nextLine();
            System.out.println("Ingrese identificación del pasante: ");
            String identificacionP = sc.nextLine();
            System.out.println("Ingrese edad del pasante: ");
            int edadP = Integer.parseInt(sc.nextLine());
            System.out.println("Ingrese horas de practica del pasante: ");
            int horasP = Integer.parseInt(sc.nextLine());

            Pasante p1 = new Pasante(nombreP,identificacionP,edadP,horasP);

            //toString
            System.out.println(v1.toString());
            System.out.println(a1.toString());
            System.out.println(p1.toString());

            //Polimorfismo referencia base
            Persona[] personas = new Persona[] {v1,a1,p1};
            for (Persona p: personas) {
                System.out.println(p.describir());
                System.out.println("Pago= $" + p.calcularPago());
            }

            //Interfaz del Reporte
            System.out.println(((Reportable)v1).generarReporte());





        }
    }
}

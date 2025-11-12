import java.util.ArrayList;

/*
 * ===============================================
 * CLASE PRINCIPAL PARA PROBAR
 * ===============================================
 */
public class TestUniversidad {

    public static void main(String[] args) {
        
        System.out.println("--- Prueba de Herencia Universitaria ---");

        // Creamos una lista de la superclase
        ArrayList<Universitario> comunidad = new ArrayList<>();

        // Creamos y agregamos los objetos
        Universitario est1 = new EstudianteMatriculado("Ana", "E123", "Ing. Software");
        Universitario est2 = new EstudianteADistancia("Luis", "E456", "Derecho");
        Universitario emp1 = new Profesor("Carlos", "P789", 30000);
        Universitario emp2 = new DeBase("María", "A012", 15000);

        comunidad.add(est1);
        comunidad.add(est2);
        comunidad.add(emp1);
        comunidad.add(emp2);

        // Recorremos la lista y probamos el polimorfismo
        for (Universitario u : comunidad) {
            
            u.identificarse(); // Este es el método abstracto
            
            // Si es un Empleado, también calculamos su pago
            if (u instanceof Empleado) {
                // Hacemos un "cast"
                Empleado e = (Empleado) u;
                e.calcularPago();
            }
            
            System.out.println("--------------------");
        }
    }
}


/*
 * ===============================================
 * DEFINICIÓN DE LAS CLASES (Jerarquía Universitario)
 * ===============================================
 */

// 1. Superclase Abstracta
abstract class Universitario {
    protected String nombre;
    protected String id;

    public Universitario(String nombre, String id) {
        this.nombre = nombre;
        this.id = id;
    }

    // Método abstracto (obligatorio para las hijas)
    public abstract void identificarse();
}

// 2. Subclases Abstractas
abstract class Estudiante extends Universitario {
    protected String carrera;

    public Estudiante(String nombre, String id, String carrera) {
        super(nombre, id); // Llama al constructor del Papá (Universitario)
        this.carrera = carrera;
    }
}

abstract class Empleado extends Universitario {
    protected double salarioMensual;

    public Empleado(String nombre, String id, double salarioMensual) {
        super(nombre, id);
        this.salarioMensual = salarioMensual;
    }

    // Otro método abstracto, solo para Empleados
    public abstract void calcularPago();
}


// 3. Clases Concretas (Hijas de Estudiante)
class EstudianteMatriculado extends Estudiante {

    public EstudianteMatriculado(String nombre, String id, String carrera) {
        super(nombre, id, carrera);
    }

    @Override
    public void identificarse() {
        System.out.println("Soy " + nombre + ", estudiante PRESENCIAL de " + carrera + ".");
    }
}

class EstudianteADistancia extends Estudiante {
    
    public EstudianteADistancia(String nombre, String id, String carrera) {
        super(nombre, id, carrera);
    }

    @Override
    public void identificarse() {
        System.out.println("Soy " + nombre + ", estudiante A DISTANCIA de " + carrera + ".");
    }
}


// 4. Clases Concretas (Hijas de Empleado)
class Profesor extends Empleado {
    
    public Profesor(String nombre, String id, double salario) {
        super(nombre, id, salario);
    }

    @Override
    public void identificarse() {
        System.out.println("Soy el PROFESOR " + nombre + " (ID: " + id + ").");
    }

    @Override
    public void calcularPago() {
        double quincena = (salarioMensual / 2) + 1000.0; // Bono de profe
        System.out.println("Pago quincenal (Profesor): $" + quincena);
    }
}

class DeBase extends Empleado {

    public DeBase(String nombre, String id, double salario) {
        super(nombre, id, salario);
    }

    @Override
    public void identificarse() {
        System.out.println("Soy " + nombre + ", empleado DE BASE (ID: " + id + ").");
    }

    @Override
    public void calcularPago() {
        double quincena = salarioMensual / 2; // Pago simple
        System.out.println("Pago quincenal (Base): $" + quincena);
    }
}
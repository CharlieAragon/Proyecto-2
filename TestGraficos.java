import java.util.ArrayList;

/*
 * ===============================================
 * CLASE PRINCIPAL PARA PROBAR
 * ===============================================
 */
public class TestGraficos {

    public static void main(String[] args) {
        
        // Creamos una lista de la superclase
        ArrayList<ObjetoRenderizable> escena = new ArrayList<>();

        // Creamos y agregamos los objetos
        escena.add(new Circulo("Circulo Rojo", 10.5));
        escena.add(new Rectangulo("Rectangulo Azul", 20.0, 10.0));
        escena.add(new Boton("Boton de Enviar", "Click aquí"));
        
        System.out.println("--- Dibujando la escena ---");

        // Recorremos la lista y llamamos al método abstracto
        for (ObjetoRenderizable obj : escena) {
            
            obj.dibujar(); // Polimorfismo

            // Revisamos si es una 'Forma2D' para calcular su área
            if (obj instanceof Forma2D) {
                Forma2D forma = (Forma2D) obj;
                System.out.println("  -> Área de la forma: " + forma.calcularArea());
            }
            
            System.out.println("-----");
        }
    }
}


/*
 * ===============================================
 * DEFINICIÓN DE LAS CLASES (Jerarquía Gráficos)
 * ===============================================
 */

// 1. Superclase Abstracta
abstract class ObjetoRenderizable {
    protected String nombre;

    public ObjetoRenderizable(String nombre) {
        this.nombre = nombre;
    }

    // Método abstracto
    public abstract void dibujar();
}

// 2. Subclases Abstractas (Categorías)
abstract class Forma2D extends ObjetoRenderizable {
    
    public Forma2D(String nombre) {
        super(nombre);
    }

    // Método abstracto solo para Formas
    public abstract double calcularArea();
}

abstract class ElementoUI extends ObjetoRenderizable {
    
    public ElementoUI(String nombre) {
        super(nombre);
    }
    // No necesita 'calcularArea()'
}


/*
 * ===============================================
 * CLASES CONCRETAS
 * ===============================================
 */

// --- Hijas de Forma2D ---
class Circulo extends Forma2D {
    protected double radio;

    public Circulo(String nombre, double radio) {
        super(nombre);
        this.radio = radio;
    }

    @Override
    public void dibujar() {
        System.out.println("Dibujando CÍRCULO: " + nombre);
    }

    @Override
    public double calcularArea() {
        return 3.14159 * radio * radio; // PI * r^2
    }
}

class Rectangulo extends Forma2D {
    protected double ancho;
    protected double alto;

    public Rectangulo(String nombre, double ancho, double alto) {
        super(nombre);
        this.ancho = ancho;
        this.alto = alto;
    }

    @Override
    public void dibujar() {
        System.out.println("Dibujando RECTÁNGULO: " + nombre);
    }

    @Override
    public double calcularArea() {
        return ancho * alto; // base * altura
    }
}


// --- Hija de ElementoUI ---
class Boton extends ElementoUI {
    protected String texto;

    public Boton(String nombre, String texto) {
        super(nombre);
        this.texto = texto;
    }

    @Override
    public void dibujar() {
        System.out.println("Dibujando BOTÓN: " + nombre + " (Texto: [" + texto + "])");
    }
}
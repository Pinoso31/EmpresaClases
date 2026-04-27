import java.util.ArrayList;
import Modelos.Empleado;
import Modelos.Empresa;

public class Main {
    public static void main(String[] args) {

        Empresa empresa = new Empresa();

        Empleado emp1 = new Empleado("Luis", 500);
        Empleado emp2 = new Empleado("Ana", 300);

        empresa.agregarEmpleado(emp1);
        empresa.agregarEmpleado(emp2);

        if (emp1.aplicaDescuento()) {
            System.out.println("Aplica descuento");
        } else {
            System.out.println("No aplica descuento");
        }

        System.out.println("Total de salarios: " + empresa.calcularTotalSalarios());
    }
}

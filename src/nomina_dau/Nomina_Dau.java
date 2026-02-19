
import java.util.Scanner;

public class Nomina_Dau {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String rd = "RD$";

        final int MAX = 10;

        String[] codigo = new String[MAX];
        String[] departamento = new String[MAX];
        String[] nombre = new String[MAX];
        String[] apellido = new String[MAX];

        double[][] datos = new double[MAX][9];

        int empleados = 0;
        int opcion;

        do {
            System.out.println("\n===============================================================");
            System.out.println("              EMPRESA DAURELY - NOMINA FEBRERO 2026");
            System.out.println("===============================================================");
            System.out.println("1. Agregar registros a la nomina");
            System.out.println("2. Modificar Registro");
            System.out.println("3. Ver Nomina");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            if (opcion == 1) {

                if (empleados >= MAX) {
                    System.out.println("\n*** LIMITE ALCANZADO ***");
                    System.out.println("Se ha llegado al limite de 10 registros.");
                    continue;
                }

                System.out.println("\n--- Ingresar Datos del Empleado ---");

                System.out.print("Nombre: ");
                nombre[empleados] = sc.nextLine();

                System.out.print("Apellido: ");
                apellido[empleados] = sc.nextLine();

                System.out.print("Departamento/Puesto: ");
                departamento[empleados] = sc.nextLine();

                System.out.print("Ano ingreso: ");
                int ano = sc.nextInt();

                System.out.print("Salario mensual: ");
                double salario = sc.nextDouble();

                System.out.print("Descuento prestamo: ");
                double prestamo = sc.nextDouble();

                double afp = salario * 0.0287;
                double afpe = salario * 0.0710;
                double sfs = salario * 0.0304;
                double sfse = salario * 0.0710;

                double salarioAnual = salario * 12;
                double salarioAnualImponible = salarioAnual - ((afp + sfs) * 12);

                double isrAnual = 0;

                if (salarioAnualImponible <= 416220) {
                    isrAnual = 0;
                } else if (salarioAnualImponible <= 624329) {
                    isrAnual = (salarioAnualImponible - 416220) * 0.15;
                } else if (salarioAnualImponible <= 867123) {
                    isrAnual = 31216 + (salarioAnualImponible - 624329) * 0.20;
                } else {
                    isrAnual = 79776 + (salarioAnualImponible - 867123) * 0.25;
                }

                double isr = isrAnual / 12;
                double totalDesc = afp + sfs + isr + prestamo;
                double salarioNeto = salario - totalDesc;

                codigo[empleados] = (empleados + 1)
                        + nombre[empleados].substring(0, 1).toUpperCase()
                        + apellido[empleados].substring(0, 1).toUpperCase()
                        + ano;

                datos[empleados][0] = salario;
                datos[empleados][1] = prestamo;
                datos[empleados][2] = sfs;
                datos[empleados][3] = sfse;
                datos[empleados][4] = afp;
                datos[empleados][5] = afpe;
                datos[empleados][6] = isr;
                datos[empleados][7] = totalDesc;
                datos[empleados][8] = salarioNeto;

                empleados++;

                System.out.println("Empleado agregado correctamente.");
            } else if (opcion == 2) {

                System.out.print("Numero de empleado a modificar: ");
                int pos = sc.nextInt() - 1;
                sc.nextLine();

                if (pos >= 0 && pos < empleados) {

                    System.out.println("1.Nombre  2.Apellido  3.Departamento  4.Salario  5.Prestamo");
                    System.out.print("Que desea modificar: ");
                    int campo = sc.nextInt();
                    sc.nextLine();

                    if (campo == 1) {
                        System.out.print("Nuevo nombre: ");
                        nombre[pos] = sc.nextLine();
                    } else if (campo == 2) {
                        System.out.print("Nuevo apellido: ");
                        apellido[pos] = sc.nextLine();
                    } else if (campo == 4) {
                        System.out.print("Nuevo salario: ");
                        datos[pos][0] = sc.nextDouble();
                    } else if (campo == 5) {
                        System.out.print("Nuevo prestamo: ");
                        datos[pos][1] = sc.nextDouble();
                    }

                    double salario = datos[pos][0];
                    double prestamo = datos[pos][1];

                    double afp = salario * 0.0287;
                    double afpe = salario * 0.0710;
                    double sfs = salario * 0.0304;
                    double sfse = salario * 0.0710;

                    double salarioAnual = salario * 12;
                    double salarioAnualImponible = salarioAnual - ((afp + sfs) * 12);

                    double isrAnual = 0;

                    if (salarioAnualImponible <= 416220) {
                        isrAnual = 0;
                    } else if (salarioAnualImponible <= 624329) {
                        isrAnual = (salarioAnualImponible - 416220) * 0.15;
                    } else if (salarioAnualImponible <= 867123) {
                        isrAnual = 31216 + (salarioAnualImponible - 624329) * 0.20;
                    } else {
                        isrAnual = 79776 + (salarioAnualImponible - 867123) * 0.25;
                    }

                    double isr = isrAnual / 12;
                    double totalDesc = afp + sfs + isr + prestamo;
                    double salarioNeto = salario - totalDesc;

                    datos[pos][2] = sfs;
                    datos[pos][3] = sfse;
                    datos[pos][4] = afp;
                    datos[pos][5] = afpe;
                    datos[pos][6] = isr;
                    datos[pos][7] = totalDesc;
                    datos[pos][8] = salarioNeto;

                    System.out.println("Registro actualizado.");
                }
            } else if (opcion == 3) {

                System.out.println("\n===========================================================================================================================================================================================");
                System.out.println("                                                                       NOMINA - FEBRERO 2026");
                System.out.println("==========================================================================================================================================================================================");

                System.out.printf(
                        "%-8s %-15s %-15s %15s %15s %15s %15s %15s %15s %15s %15s %15s\n",
                        "Codigo", "Nombre", "Apellido",
                        "Salario", "Prestamo", "SFS", "SFSE", "AFP", "AFPE", "ISR", "T.Desc", "Neto"
                );

                System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");

                for (int i = 0; i < empleados; i++) {

                    System.out.printf(
                            "%-8s %-15s %-15s %15s %15s %15s %15s %15s %15s %15s %15s %15s\n",
                            codigo[i],
                            nombre[i],
                            apellido[i],
                            rd + String.format("%.2f", datos[i][0]),
                            rd + String.format("%.2f", datos[i][1]),
                            rd + String.format("%.2f", datos[i][2]),
                            rd + String.format("%.2f", datos[i][3]),
                            rd + String.format("%.2f", datos[i][4]),
                            rd + String.format("%.2f", datos[i][5]),
                            rd + String.format("%.2f", datos[i][6]),
                            rd + String.format("%.2f", datos[i][7]),
                            rd + String.format("%.2f", datos[i][8])
                    );
                }

                System.out.println("===========================================================================================================================================================================================");
            }

        } while (opcion != 0);

        System.out.println("\nPrograma finalizado.");
    }
}

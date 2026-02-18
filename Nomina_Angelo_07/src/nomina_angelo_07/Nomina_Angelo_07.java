import java.util.Scanner;

public class Nomina_Angelo_07 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int EMP = 10;
        int total = 0;
        int op;

        String nombre[]   = new String[EMP];
        String apellido[] = new String[EMP];
        String depto[]    = new String[EMP];
        int anio[]        = new int[EMP];
        double salario[]  = new double[EMP];
        String codigo[]   = new String[EMP];

      
        double desc[][] = new double[EMP][8];

        do {

            System.out.println("\n===================== MENU NOMINA =====================");
            System.out.println("1. Registrar empleado");
            System.out.println("2. Mostrar nomina");
            System.out.println("3. Salir");
            System.out.println("=======================================================");
            System.out.print("Seleccione opcion: ");
            op = sc.nextInt();

          
            if (op == 1) {

                char seguir = 'S';

                while (seguir == 'S' || seguir == 's') {

                    if (total == EMP) {
                        System.out.println("Nomina llena.");
                        break;
                    }

                    int i = total;

                    System.out.println("\n------------------- EMPLEADO #" + (i+1) + " -------------------");

                    System.out.print("Nombre: ");
                    nombre[i] = sc.next();

                    System.out.print("Apellido: ");
                    apellido[i] = sc.next();

                    System.out.println("\nDepartamento");
                    System.out.println("1. Desarrollo");
                    System.out.println("2. Marketing");
                    System.out.println("3. Produccion");
                    System.out.println("4. Ventas");
                    System.out.println("5. Recursos Humanos");
                    System.out.print("Opcion: ");

                    int d = sc.nextInt();

                    switch(d){
                        case 1: depto[i]="Desarrollo"; break;
                        case 2: depto[i]="Marketing"; break;
                        case 3: depto[i]="Produccion"; break;
                        case 4: depto[i]="Ventas"; break;
                        case 5: depto[i]="RRHH"; break;
                        default: depto[i]="Sin Area";
                    }

                    System.out.print("Año ingreso: ");
                    anio[i] = sc.nextInt();

                    System.out.print("Salario: ");
                    salario[i] = sc.nextDouble();

                    System.out.print("Prestamo: ");
                    desc[i][0] = sc.nextDouble();

                   
                    codigo[i] = (i+1)
                            + nombre[i].substring(0,1).toUpperCase()
                            + apellido[i].substring(0,1).toUpperCase()
                            + anio[i];

                  
                    desc[i][1] = salario[i]*0.0287;
                    desc[i][2] = salario[i]*0.0304;
                    desc[i][4] = salario[i]*0.0100;

                    double sueldoISR = salario[i]-desc[i][1]-desc[i][2];

                    if (sueldoISR<=34685) desc[i][3]=0;
                    else if (sueldoISR<=52027) desc[i][3]=(sueldoISR-34685)*0.15;
                    else if (sueldoISR<=72260) desc[i][3]=(sueldoISR-52027)*0.20+2601.3;
                    else desc[i][3]=(sueldoISR-72260)*0.25+6648;

                 
                    desc[i][5]=salario[i]*0.0710;
                    desc[i][6]=salario[i]*0.0100;

                    desc[i][7]=desc[i][0]+desc[i][1]+desc[i][2]+desc[i][3]+desc[i][4];

                    total++;

                    System.out.print("\nRegistrar otro empleado? (S/N): ");
                    seguir=sc.next().charAt(0);
                }
            }

           
            if(op==2){

                if(total==0){
                    System.out.println("No hay empleados registrados.");
                }
                else{

                    System.out.println("\n============================== NOMINA EMPRESA SEVEN ==============================");

                    System.out.println("--------------------------------------------------------------------------------------------------------------------------------------");
                    System.out.printf("| %-7s | %-10s | %-10s | %-12s | %10s | %8s | %8s | %8s | %8s | %10s |\n",
                            "Codigo","Nombre","Apellido","Depto","Salario","AFP","SFS","ISR","SFE","Neto");
                    System.out.println("--------------------------------------------------------------------------------------------------------------------------------------");

                    for(int i=0;i<total;i++){

                        double neto=salario[i]-desc[i][7];

                        System.out.printf("| %-7s | %-10s | %-10s | %-12s | %10.2f | %8.2f | %8.2f | %8.2f | %8.2f | %10.2f |\n",
                                codigo[i],
                                nombre[i],
                                apellido[i],
                                depto[i],
                                salario[i],
                                desc[i][1],
                                desc[i][2],
                                desc[i][3],
                                desc[i][4],
                                neto);
                    }

                    System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
                }
            }

        }while(op!=3);

        System.out.println("\nPrograma finalizado.");
    }
}

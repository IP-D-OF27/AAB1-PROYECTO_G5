
import java.util.Scanner;

public class Proyecto_G5 {

    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        double metaAgua, metaSueno, aguaD, horasS;
        int metaActF, actFisica, dias = 1;
        System.out.print("Ingrese su meta de agua diario(litros): ");
        metaAgua = tcl.nextDouble();
        while (metaAgua < 0) {
            System.out.println("Error:La cantidad no puede ser negativa");
            System.out.print("Ingrese nuevamente su meta de agua:");
            metaAgua = tcl.nextDouble();
        } 
        System.out.print("Ingrese su meta diaria de horas de sueño(horas): ");
        metaSueno = tcl.nextDouble();
        while (metaSueno < 0 || metaSueno > 24) {
            System.out.println("Error:Ingrese una cantidad entre 0 y 24");
            System.out.print("Ingrese nuevamente su meta diaria de sueño:");
            metaSueno = tcl.nextDouble();
        }
        System.out.print("Ingrese su meta diaria de actividad fisica(min): ");
        metaActF = tcl.nextInt();
        while (metaActF < 0 || metaActF > 1440) {
            System.out.println("Error:Ingrese una cantidad entre 0 y 1440");
            System.out.print("Ingrese nuevamente su meta actividad fisica:");
            metaActF = tcl.nextInt();
        }
        while (dias <= 7) {
            System.out.println("Dia: " + dias);
            System.out.println("Ingrese el consumo de agua del dia(litros): ");
            aguaD = tcl.nextDouble();
            while (aguaD < 0) {
                System.out.println("Error:La cantidad no puede ser negativa");
                System.out.println("Ingrese nuevamente su consumo de agua:");
                aguaD = tcl.nextDouble();
            }
            System.out.print("Ingrese las horas de sueño del dia: ");
            horasS = tcl.nextDouble();
            while (horasS < 0 || horasS > 24) {
                System.out.println("Error:La cantidad debe estar entre 0 y 24");
                System.out.print("Ingrese nuevamente las horas de sueño:");
                horasS = tcl.nextDouble();
            }
            System.out.print("Ingrese los minutos de actividad fisica del dia:");
            actFisica = tcl.nextInt();
            while (actFisica < 0 || actFisica > 1440) {
                System.out.println("Error:Ingrese una cantidad entre 0 y 1440");
                System.out.print("Ingrese nuevamente los minutos de actividad fisica:");
                actFisica = tcl.nextInt();
            }
        dias++;
          }
        }
    }

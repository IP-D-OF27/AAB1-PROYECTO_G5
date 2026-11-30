
import java.util.Scanner;

public class Proyecto_G5 {

    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        double metaAgua, metaSueno, aguaD, horasS;
        int metaActF, actFisica, dias = 1;
        double totalAgua = 0.0, totalSueno = 0.0, promSuenio, porcenGeneral;
        int totalActF = 0, diasAgua = 0, diasSueno = 0, diasActF = 0, 
                diasTodo = 0, totalMetasCump = 0;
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
            totalAgua += aguaD;
            totalSueno += horasS;
            totalActF += actFisica;
            boolean cumpleAgua = (aguaD >= metaAgua);
            boolean cumpleSueno = (horasS >= metaSueno);
            boolean cumpleActF = (actFisica >= metaActF);
            System.out.println("\n---RESUMEN DEL DIA" + dias + "---");
            if (cumpleAgua) {
                diasAgua ++;
            System.out.println("Meta de Hidratación: CUMPLIDA \n" + aguaD + "l");
            } else {
                System.out.println("Meta de Hidratación: NO CUMPLIDA\n" + aguaD +
                        " l");
            }
            if (cumpleSueno) {
                diasSueno ++;
            System.out.println("Meta de Descanso: CUMPLIDA \n" + horasS + "h");
            } else {
                System.out.println("Meta de Descanso: NO CUMPLIDA\n" + horasS +
                        " h");
            }
            if (cumpleActF) {
                diasActF ++;
            System.out.println("Meta de Actividad Física: CUMPLIDA \n"                               
                    + actFisica + " minutos");
            } else {
                System.out.println("Meta de Actividad Física: NO CUMPLIDA\n" + 
                        actFisica + " minutos");
            }
            if (cumpleAgua && cumpleSueno && cumpleActF) {
                diasTodo ++;
                System.out.println("¡Cumpliste las tres metas hoy!");
            } else {
                System.out.println("No se cumplieron todas las metas hoy.");
            }        
        dias++;
            }
        promSuenio = totalSueno/ 7.0;
        totalMetasCump = diasAgua + diasSueno + diasActF;
        porcenGeneral = (totalMetasCump * 100.0)/ 21.0; 
        promSuenio = Math.round(promSuenio * 100.0)/ 100.0;
        porcenGeneral= Math.round(porcenGeneral * 100.0)/ 100.0;
        System.out.println("\n=====================================================");
        System.out.println("REPORTE SEMANAL DE HÁBITOS SALUDABLES");
        System.out.println("Indicador                                       | Resultado");
        System.out.println("-------------------------------------------------------");
        System.out.println("1. Cantidad total de agua consumida             |" + totalAgua
                + " litros");
        System.out.println("2. Promedio de horas de Sueño                   |" 
                + promSuenio + " horas");
        System.out.println("3. Tiempo total dedicado a actividad física     |" 
                + totalActF + " minutos");
        System.out.println("4. Días con meta de hidratación cumplida        |" 
                + diasAgua + " días");
        System.out.println("5. Días con meta de descanso cumplida           |"
                + diasSueno + " días");
        System.out.println("6. Días con meta de actividad física cumplida   |" 
                + diasActF + " días");
        System.out.println("7. Días con las tres metas cumplidas a la vez    |"
                + diasTodo + " días");
        System.out.println("8. Porcentaje general de cumplimiento (sobre 21) |" + 
                porcenGeneral + " %");
        System.out.println("Nota: La Herramienta presenta Información"
                + " descriptiva, no es un sistema de diagnóstico, ni "
                + "recomendación médica ");
        System.out.println("==================================================");
        } 
    }
/**
 * EVIDENCIA:

 */ 
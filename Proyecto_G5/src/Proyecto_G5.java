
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
            System.out.print("Ingrese los minutos de actividad fisica del dia: ");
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
            System.out.println("\n---RESUMEN DEL DIA " + dias + "---");
            if (cumpleAgua) {
                diasAgua ++;
            System.out.println("Meta de Hidratacion: CUMPLIDA \n" + aguaD + " l");
            } else {
                System.out.println("Meta de Hidratacion: NO CUMPLIDA\n" + aguaD +
                        " l");
            }
            if (cumpleSueno) {
                diasSueno ++;
            System.out.println("Meta de Descanso: CUMPLIDA \n" + horasS + " h");
            } else {
                System.out.println("Meta de Descanso: NO CUMPLIDA\n" + horasS +
                        " h");
            }
            if (cumpleActF) {
                diasActF ++;
            System.out.println("Meta de Actividad Fisica: CUMPLIDA \n"                               
                    + actFisica + " minutos");
            } else {
                System.out.println("Meta de Actividad Fisica: NO CUMPLIDA\n" + 
                        actFisica + " minutos");
            }
            if (cumpleAgua && cumpleSueno && cumpleActF) {
                diasTodo ++;
                System.out.println("Cumpliste las tres metas hoy!");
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
        System.out.println("REPORTE SEMANAL DE HABITOS SALUDABLES");
        System.out.println("Indicador                                       | Resultado");
        System.out.println("-------------------------------------------------------");
        System.out.println("1. Cantidad total de agua consumida             |" + totalAgua
                + " litros");
        System.out.println("2. Promedio de horas de Sueño                   |" 
                + promSuenio + " horas");
        System.out.println("3. Tiempo total dedicado a actividad fisica     |" 
                + totalActF + " minutos");
        System.out.println("4. Dias con meta de hidratacion cumplida        |" 
                + diasAgua + " dias");
        System.out.println("5. Dias con meta de descanso cumplida           |"
                + diasSueno + " dias");
        System.out.println("6. Dias con meta de actividad fisica cumplida   |" 
                + diasActF + " dias");
        System.out.println("7. Dias con las tres metas cumplidas a la vez    |"
                + diasTodo + " dias");
        System.out.println("8. Porcentaje general de cumplimiento (sobre 21) |" + 
                porcenGeneral + " %");
        System.out.println("Nota: La herramienta presenta informacion"
                + " descriptiva, no es un sistema de diagnostico, ni "
                + "recomendacion medica ");
        System.out.println("==================================================");
        } 
    }
/**
 * EVIDENCIA: run:
Ingrese su meta de agua diario(litros): 7
Ingrese su meta diaria de horas de sue�o(horas): 8
Ingrese su meta diaria de actividad fisica(min): 60
Dia: 1
Ingrese el consumo de agua del dia(litros): 
7
Ingrese las horas de sue�o del dia: 8
Ingrese los minutos de actividad fisica del dia:60

---RESUMEN DEL DIA1---
Meta de Hidrataci�n: CUMPLIDA 
7.0l
Meta de Descanso: CUMPLIDA 
8.0h
Meta de Actividad F�sica: CUMPLIDA 
60 minutos
�Cumpliste las tres metas hoy!
Dia: 2
Ingrese el consumo de agua del dia(litros): 
7
Ingrese las horas de sue�o del dia: 8
Ingrese los minutos de actividad fisica del dia:60

---RESUMEN DEL DIA2---
Meta de Hidrataci�n: CUMPLIDA 
7.0l
Meta de Descanso: CUMPLIDA 
8.0h
Meta de Actividad F�sica: CUMPLIDA 
60 minutos
�Cumpliste las tres metas hoy!
Dia: 3
Ingrese el consumo de agua del dia(litros): 
5
Ingrese las horas de sue�o del dia: 7
Ingrese los minutos de actividad fisica del dia:60

---RESUMEN DEL DIA3---
Meta de Hidrataci�n: NO CUMPLIDA
5.0 l
Meta de Descanso: NO CUMPLIDA
7.0 h
Meta de Actividad F�sica: CUMPLIDA 
60 minutos
No se cumplieron todas las metas hoy.
Dia: 4
Ingrese el consumo de agua del dia(litros): 
7
Ingrese las horas de sue�o del dia: 4
Ingrese los minutos de actividad fisica del dia:30

---RESUMEN DEL DIA4---
Meta de Hidrataci�n: CUMPLIDA 
7.0l
Meta de Descanso: NO CUMPLIDA
4.0 h
Meta de Actividad F�sica: NO CUMPLIDA
30 minutos
No se cumplieron todas las metas hoy.
Dia: 5
Ingrese el consumo de agua del dia(litros): 
7
Ingrese las horas de sue�o del dia: 7
Ingrese los minutos de actividad fisica del dia:0

---RESUMEN DEL DIA5---
Meta de Hidrataci�n: CUMPLIDA 
7.0l
Meta de Descanso: NO CUMPLIDA
7.0 h
Meta de Actividad F�sica: NO CUMPLIDA
0 minutos
No se cumplieron todas las metas hoy.
Dia: 6
Ingrese el consumo de agua del dia(litros): 
7
Ingrese las horas de sue�o del dia: 8
Ingrese los minutos de actividad fisica del dia:60

---RESUMEN DEL DIA6---
Meta de Hidrataci�n: CUMPLIDA 
7.0l
Meta de Descanso: CUMPLIDA 
8.0h
Meta de Actividad F�sica: CUMPLIDA 
60 minutos
�Cumpliste las tres metas hoy!
Dia: 7
Ingrese el consumo de agua del dia(litros): 
4
Ingrese las horas de sue�o del dia: 9
Ingrese los minutos de actividad fisica del dia:45

---RESUMEN DEL DIA7---
Meta de Hidrataci�n: NO CUMPLIDA
4.0 l
Meta de Descanso: CUMPLIDA 
9.0h
Meta de Actividad F�sica: NO CUMPLIDA
45 minutos
No se cumplieron todas las metas hoy.

=====================================================
REPORTE SEMANAL DE H�BITOS SALUDABLES
Indicador                                       | Resultado
-------------------------------------------------------
1. Cantidad total de agua consumida             |44.0 litros
2. Promedio de horas de Sue�o                   |7.29 horas
3. Tiempo total dedicado a actividad f�sica     |315 minutos
4. D�as con meta de hidrataci�n cumplida        |5 d�as
5. D�as con meta de descanso cumplida           |4 d�as
6. D�as con meta de actividad f�sica cumplida   |4 d�as
7. D�as con las tres metas cumplidas a la vez    |3 d�as
8. Porcentaje general de cumplimiento (sobre 21) |61.9 %
Nota: La herramienta presenta informaci�n descriptiva, no es un sistema de
* diagn�stico, ni recomendaci�n m�dica 
==================================================
BUILD SUCCESSFUL (total time: 1 minute 4 seconds)


 */ 
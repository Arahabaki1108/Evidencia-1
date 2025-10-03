/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.arahabaki.evidencia_1;

import java.util.Scanner;
import java.util.Random;
/**
 *
 * @author Lisaa
 */
public class Evidencia_1 {

    public static void main(String[] args) {
        AltDoctor altdoctor = new AltDoctor();
        AltPatient altpatient = new AltPatient();
        Appointment altCita = new Appointment();
        Admins accessAdmin = new Admins();
        
        Scanner scanner = new Scanner(System.in);
        int option;
        
        System.out.print("|Bienvenido|");
        System.out.print("\nSelecciona una opción");
        System.out.print("\n1. Agendar cita\n2. Dar de alta a paciente\n3. Dar de alta a doctor\n4. Iniciar sesión\n");
        
        do{
            if (scanner.hasNextInt()) {
                option = scanner.nextInt();
                scanner.nextLine();

                switch (option) {
                    case 1:
                        System.out.print("\nIdentificador único: ");
                        String idAppt = scanner.nextLine();
                        System.out.print("\nFecha para la cita: ");
                        String date = scanner.nextLine();
                        System.out.print("\nHora de la cita: ");
                        String time = scanner.nextLine();
                        System.out.println("\nDescripción breve del motivo de la consulta: ");
                        String motive = scanner.nextLine();
                        Random rand = new Random();
                        String iddoctor = altdoctor.listDoctors.get(rand.nextInt(altdoctor.listDoctors.size())).getId();
                        System.out.println("Doctor asignado automáticamente: " + iddoctor);
                        altCita.registerAppointment(idAppt, date, time, motive, iddoctor);
                        break;
                    case 2:
                        System.out.print("\nIdentificador único: ");
                        String id = scanner.nextLine();
                        System.out.print("\nNombre completo: ");
                        String name = scanner.nextLine();
                        System.out.print("\nFecha de nacimiento (dd/mm/aaaa): ");
                        String datebirth = scanner.nextLine();
                        altpatient.registerPatient(id, name, datebirth);
                        break;
                    case 3:
                        System.out.print("\nIdentificador único: ");
                        String idDoc = scanner.nextLine();
                        System.out.print("\nNombre completo: ");
                        String nameDoc = scanner.nextLine();
                        System.out.print("\nEspecialidad: ");
                        String specialty = scanner.nextLine();
                        altdoctor.registerDoctor(idDoc, nameDoc, specialty);
                        break;
                    case 4:
                        System.out.print("\nIdentificador único: ");
                        String idAdmin = scanner.nextLine();
                        System.out.print("\nContraseña: ");
                        String password = scanner.nextLine();
                        accessAdmin.signAdmin(idAdmin, password);
                        break;
                    default:
                        System.out.println("Por favor, seleccione una opción válida.\n");
                }
            }
            else {
                System.out.println("Información inválida, por favor, ingresa un número.\n");
                scanner.nextLine();
                option = 0;
            }
        }

        while(true);
        
    }
}

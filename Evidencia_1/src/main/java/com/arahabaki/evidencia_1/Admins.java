/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.arahabaki.evidencia_1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
/**
 *
 * @author Lisaa
 */

public class Admins {
    String adminCsv = "C:\\Users\\Lisaa\\OneDrive - Universidad Tecmilenio\\Tec Milenio\\Tetramestre IV\\Computación en Java\\Semana 4\\Admins.csv";

    public boolean signAdmin(String id, String password) {
        try (BufferedReader reader = new BufferedReader(new FileReader(adminCsv))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2 && parts[0].equals(id) && parts[1].equals(password)) {
                    System.out.println("Acceso concedido.");
                    showAdminMenu();
                    return true;
                }
            }
        } catch (IOException e) {
            System.out.println("Error" + e);
        }
        System.out.println("Datos incorrectos");
        return false;
    }

    public void showAdminMenu() {
        AltDoctor altdoctor = new AltDoctor();
        AltPatient altpatient = new AltPatient();
        Appointment altCita = new Appointment();

        altdoctor.loadDoctors();
        altpatient.loadPatients();
        altCita.loadAppointments();

        System.out.println("\nDoctores registrados:");

        System.out.println("\nPacientes registrados:");

        System.out.println("\nCitas agendadas:");
        altCita.showCitas();
    }
}
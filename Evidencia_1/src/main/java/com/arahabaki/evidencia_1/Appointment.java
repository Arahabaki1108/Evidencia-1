/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.arahabaki.evidencia_1;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;

/**
 *
 * @author Lisaa
 */

public class Appointment {
    String appointmentcsv = "C:\\Users\\Lisaa\\OneDrive - Universidad Tecmilenio\\Tec Milenio\\Tetramestre IV\\Computación en Java\\Semana 4\\Citas.csv";

    ArrayList<AppointmentData> appointments = new ArrayList<>();
    HashMap<String, AppointmentData> appointmentMap = new HashMap<>();

    public void loadAppointments() {
        appointments.clear();
        appointmentMap.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(appointmentcsv))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 5) {
                    AppointmentData app = new AppointmentData(parts[0], parts[1], parts[2], parts[3], parts[4]);
                    appointments.add(app);
                    appointmentMap.put(app.getId(), app);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al cargar datos" + e);
        }
    }

    public boolean appointmentExists(String id) {
        loadAppointments();
        return appointmentMap.containsKey(id);
    }

    public void registerAppointment(String id, String date, String time, String motive, String iddoctor) {
        if (id.isEmpty() || date.isEmpty() || time.isEmpty() || motive.isEmpty() || iddoctor.isEmpty()) {
            System.out.println("No se permiten campos vacíos.");
            return;
        }

        if (!appointmentExists(id)) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(appointmentcsv, true))) {
                String line = id + "," + date + "," + time + "," + motive + "," + iddoctor;
                writer.write(line);
                writer.newLine();
                System.out.println("Cita agendada correctamente.");
                AppointmentData nueva = new AppointmentData(id, date, time, motive, iddoctor);
                appointments.add(nueva);
                appointmentMap.put(id, nueva);
            } catch (IOException e) {
                System.out.println("Error" + e);
            }
        } else {
            System.out.println("Ya existe una cita con ese ID.");
        }
    }

    public void showCitas() {
        loadAppointments();
        System.out.println("\nLista de citas registradas:");
        for (AppointmentData cita : appointments) {
            System.out.println(cita);
        }
    }

    public class AppointmentData {
        private String id;
        private String date;
        private String time;
        private String motive;
        private String iddoctor;

        public AppointmentData(String id, String date, String time, String motive, String iddoctor) {
            this.id = id;
            this.date = date;
            this.time = time;
            this.motive = motive;
            this.iddoctor = iddoctor;
        }

        public String getId() { return id; }
        public String getDate() { return date; }
        public String getTime() { return time; }
        public String getMotive() { return motive; }
        public String getIdDoctor() { return iddoctor; }

        @Override
        public String toString() {
            return "ID: " + id + " | Fecha: " + date + " | Hora: " + time +
                   " | Motivo: " + motive + " | Doctor: " + iddoctor;
        }
    }
}
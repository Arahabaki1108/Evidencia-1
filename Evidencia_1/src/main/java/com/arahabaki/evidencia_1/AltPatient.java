/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.arahabaki.evidencia_1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
/**
 *
 * @author Lisaa
 */
public class AltPatient {
    String Patientcsv = "C:\\Users\\Lisaa\\OneDrive - Universidad Tecmilenio\\Tec Milenio\\Tetramestre IV\\Computación en Java\\Semana 4\\Patient.csv";
    
    ArrayList<Patient> listPatients = new ArrayList<>();
    public ArrayList<Patient> getListPatients() {
    return listPatients;
    }
    HashMap<String, Patient> patients = new HashMap<>();

    public void loadPatients() {
        listPatients.clear();
        patients.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(Patientcsv))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    Patient pait = new Patient(parts[0], parts[1], parts[2]);
                    listPatients.add(pait);
                    patients.put(pait.getId(), pait);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al cargar datos" + e);
        }
    }


    public boolean patientExists(String idSearched) {
        loadPatients();
        return patients.containsKey(idSearched);
    }

    
    public void registerPatient(String id, String name, String dateBirth) {
        if (!patientExists(id)) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(Patientcsv, true))) {
                String linea = id + "," + name + "," + dateBirth;
                writer.write(linea);
                writer.newLine();
                System.out.println("Paciente registrado correctamente.");
                Patient nuevo = new Patient(id, name, dateBirth);
                listPatients.add(nuevo);
                patients.put(id, nuevo);
            } catch (IOException e) {
                System.out.println("Error " + e);
            }
        } else {
            System.out.println("Ya existe un paciente registrado con ese ID");
        }
    }

    public class Patient{
    private String id;
    private String name;
    private String dateBirth;

        public Patient(String id, String name, String dateBirth) {
            this.id = id;
            this.name = name;
            this.dateBirth = dateBirth;
        }

        public String getId() {
            return id;
        }

        public String getNombre() {
            return name;
        }

        public String getFechaNacimiento() {
            return dateBirth;
        }

    @Override
        public String toString() {
            return "ID: " + id + " | Nombre: " + name + " | Fecha de nacimiento: " + dateBirth;
        }
    }
}

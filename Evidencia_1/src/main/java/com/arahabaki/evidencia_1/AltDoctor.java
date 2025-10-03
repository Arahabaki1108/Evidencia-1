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
import java.util.HashMap;
import java.util.ArrayList;
/**
 *
 * @author Lisaa
 */
public class AltDoctor {
    String Doctorcsv = "C:\\Users\\Lisaa\\OneDrive - Universidad Tecmilenio\\Tec Milenio\\Tetramestre IV\\Computación en Java\\Semana 4\\Doctor.csv";
    
    ArrayList<Doctor> listDoctors = new ArrayList<>();
    public ArrayList<Doctor> getListDoctors() {
    return listDoctors;
    }
    HashMap<String, Doctor> doctors = new HashMap<>();

    public void loadDoctors() {
        listDoctors.clear();
        doctors.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(Doctorcsv))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    Doctor doc = new Doctor(parts[0], parts[1], parts[2]);
                    listDoctors.add(doc);
                    doctors.put(doc.getId(), doc);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al cargar datos" + e);
        }
    }


    public boolean doctorExists(String idSearched) {
        loadDoctors();
        return doctors.containsKey(idSearched);
    }

    
    public void registerDoctor(String idDoc, String nameDoc, String specialty) {
        if (!doctorExists(idDoc)) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(Doctorcsv, true))) {
                String linea = idDoc + "," + nameDoc + "," + specialty;
                writer.write(linea);
                writer.newLine();
                System.out.println("Doctor registrado correctamente.");
                Doctor nuevo = new Doctor(idDoc, nameDoc, specialty);
                listDoctors.add(nuevo);
                doctors.put(idDoc, nuevo);
            } catch (IOException e) {
                System.out.println("Error " + e);
            }
        } else {
            System.out.println("Ya existe un doctor registrado con ese ID");
        }
    }

    public class Doctor {
    private String idDoc;
    private String nameDoc;
    private String specialty;

        public Doctor(String idDoc, String nameDoc, String specialty) {
            this.idDoc = idDoc;
            this.nameDoc = nameDoc;
            this.specialty = specialty;
        }

        public String getId() {
            return idDoc;
        }

        public String getNombre() {
            return nameDoc;
        }

        public String getEspecialidad() {
            return specialty;
        }

    @Override
        public String toString() {
            return "ID: " + idDoc + " | Nombre: " + nameDoc + " | Especialidad: " + specialty;
        }
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kalkulator_001;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 *
 * @author ASUS
 */
public class DatabaseTxt {
    public static String bacaFile(String namaFile) {
        StringBuilder data = new StringBuilder();

        try {
            BufferedReader br = new BufferedReader(new FileReader("info.txt"));
            String line;

            while ((line = br.readLine()) != null) {
                data.append(line).append("\n");
            }

            br.close();
        } catch (IOException e) {
            data.append("File tidak ditemukan!");
        }

        return data.toString();
    }

    static String getData() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

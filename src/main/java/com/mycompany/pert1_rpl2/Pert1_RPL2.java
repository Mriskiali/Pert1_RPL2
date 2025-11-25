/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.pert1_rpl2;
import java.util.Scanner; 
/**
 *
 * @author muafa
 */
public class Pert1_RPL2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan nilai Anda: ");
        int nilai = input.nextInt();
        
        if (nilai >= 60) {
            System.out.println("Selamat, Anda LULUS!");
        } else {
            System.out.println("Maaf, Anda TIDAK LULU.");
        }
    }
}

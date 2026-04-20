package uts_oop_game;

/**
 *
 * @author mya
 * Nama : Ni Wayan Mas Yuni Arnita
 * NIM : 2401010107
 * TGL: 2026-04-14
 */
import java.util.Scanner;
public class UTS_OOP_Game {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Tahap Menciptakan Object (Menerima input user)
        System.out.print("Masukkan nama karakter game kamu: ");
        String namaHero = input.nextLine();
        
        // Membuat objek dari class Player
        Player hero = new Player(namaHero);

        // Contoh Interaksi Sederhana
        boolean lanjut = true;
    while (lanjut) {
        System.out.println("\n========= MENU GAME =========");
        System.out.println("1. Lihat Status Karakter");
        System.out.println("2. Serang (Terima Damage)");
        System.out.println("3. Latihan (Naik Level)");
        System.out.println("4. Istirahat (Sembuh)");
        System.out.println("5. Keluar Game");
        System.out.print("Pilih aksi (1-5): ");
        
        int pilihan = input.nextInt();

        switch (pilihan) {
            case 1:
                hero.cetakStatus();
                break;
            case 2:
                System.out.print("Masukkan besar damage: ");
                int damage = input.nextInt();
                hero.terimaDamage(damage);
                break;
            case 3:
                hero.levelUp();
                break;
            case 4:
                hero.sembuh();
                break;
            case 5:
                lanjut = false;
                System.out.println("Terima kasih sudah bermain, " + namaHero + "!");
                break;
            default:
                System.out.println("Pilihan tidak valid!");
        }
    }
    }
}

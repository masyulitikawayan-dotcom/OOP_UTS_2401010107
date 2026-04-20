package uts_oop_game;

/**
 *
 * @author mya
 * Nama : Ni Wayan Mas Yuni Arnita
 * NIM : 2401010107
 * TGL: 2026-04-14
 */

public class Player {
    // 1. EMPAT PROPERTI (Menggunakan modifier private)
    private String nama;
    private int level;
    private int healthPoint;
    private int attackPower;

    // Constructor untuk menciptakan object
    public Player(String namaInput) {
        this.nama = namaInput;
        this.level = 1;
        this.healthPoint = 100;
        this.attackPower = 20;
    }

    // 2. EMPAT METHOD (Mendesain Class 30%)
    
    // Method 1: Menampilkan status
    public void cetakStatus() {
        System.out.println("\n=== STATUS KARAKTER ===");
        System.out.println("Nama  : " + nama);
        System.out.println("Level : " + level);
        System.out.println("HP    : " + healthPoint);
        System.out.println("ATK   : " + attackPower);
    }

    // Method 2: Logika menerima damage
    public void terimaDamage(int damage) {
    this.healthPoint -= damage;
    if (this.healthPoint < 0) this.healthPoint = 0; // Pengaman
    System.out.println(nama + " terkena serangan! Sisa HP: " + healthPoint);
}

    // Method 3: Logika naik level
    public void levelUp() {
        this.level++;
        this.attackPower += 15;
        System.out.println("LEVEL UP! " + nama + " sekarang level " + level);
    }

    // Method 4: Logika memulihkan HP
    public void sembuh() {
        this.healthPoint = 100;
        System.out.println(nama + " telah beristirahat. HP kembali penuh!");
    }
}


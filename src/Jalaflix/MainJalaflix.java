package Jalaflix;

import java.util.LinkedList;
import java.util.Scanner;

public class MainJalaflix {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Pelanggan pelanggan = null;
        boolean jalan = true;

        System.out.println("Welcome to Jalaflix!");

        while (jalan) {
            System.out.println("\n=== MENU JALAFLIX ===");
            System.out.println("1. Buat akun pelanggan");
            System.out.println("2. Lihat daftar film");
            System.out.println("3. Tonton film");
            System.out.println("4. Lihat history tontonan");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            int menu = input.nextInt();
            input.nextLine(); // buang newline

            switch (menu) {
                case 1:
                    try {
                        System.out.print("Kode pelanggan: ");
                        String kode = input.nextLine();

                        System.out.print("Nama: ");
                        String nama = input.nextLine();

                        System.out.print("No telepon: ");
                        String telp = input.nextLine();

                        System.out.print("Umur: ");
                        int umur = input.nextInt();
                        input.nextLine();

                        System.out.println("Tipe pelanggan: 1.Reguler 2.Gold 3.Platinum");
                        System.out.print("Pilih tipe: ");
                        int tipe = input.nextInt();
                        input.nextLine();

                        switch (tipe) {
                            case 1:
                                pelanggan = new PelangganReguler(kode, nama, telp, umur);
                                break;
                            case 2:
                                pelanggan = new PelangganGold(kode, nama, telp, umur);
                                break;
                            case 3:
                                pelanggan = new PelangganPlatinum(kode, nama, telp, umur);
                                break;
                            default:
                                System.out.println("Tipe tidak valid.");
                                break;
                        }

                        if (pelanggan != null) {
                            System.out.println("Akun berhasil dibuat untuk: " + pelanggan.getNama());
                        }
                    } catch (UmurNegatifException e) {
                        System.out.println("Gagal membuat akun: " + e.getMessage());
                    }
                    break;

                case 2:
                    if (pelanggan == null) {
                        System.out.println("Buat akun dulu di menu 1.");
                        break;
                    }
                    LinkedList<Film> daftar = pelanggan.lihatDaftarFilm();
                    System.out.println("\n=== DAFTAR FILM ===");
                    for (int i = 0; i < daftar.size(); i++) {
                        Film f = daftar.get(i);
                        System.out.println((i + 1) + ". " + f.getJudul() + " | " + f.getGenre().getName()
                                + " | " + f.getTahun() + " | " + f.getKategoriUmur() + "+");
                    }
                    break;

                case 3:
                    if (pelanggan == null) {
                        System.out.println("Buat akun dulu di menu 1.");
                        break;
                    }
                    LinkedList<Film> listFilm = pelanggan.lihatDaftarFilm();
                    if (listFilm.isEmpty()) {
                        System.out.println("Daftar film kosong.");
                        break;
                    }

                    System.out.println("\nPilih film yang ingin ditonton:");
                    for (int i = 0; i < listFilm.size(); i++) {
                        System.out.println((i + 1) + ". " + listFilm.get(i).getJudul());
                    }
                    System.out.print("Nomor film: ");
                    int pilihFilm = input.nextInt();
                    input.nextLine();

                    if (pilihFilm >= 1 && pilihFilm <= listFilm.size()) {
                        Film filmDipilih = listFilm.get(pilihFilm - 1);
                        pelanggan.tontonFilm(filmDipilih);
                        System.out.println("Sedang menonton: " + filmDipilih.getJudul());
                    } else {
                        System.out.println("Nomor film tidak valid.");
                    }
                    break;

                case 4:
                    if (pelanggan == null) {
                        System.out.println("Buat akun dulu di menu 1.");
                        break;
                    }
                    LinkedList<Film> history = pelanggan.getHistory();
                    System.out.println("\n=== HISTORY TONTONAN ===");
                    if (history.isEmpty()) {
                        System.out.println("Belum ada history.");
                    } else {
                        for (int i = 0; i < history.size(); i++) {
                            System.out.println((i + 1) + ". " + history.get(i).getJudul());
                        }
                    }
                    break;

                case 0:
                    jalan = false;
                    System.out.println("Terima kasih telah menggunakan Jalaflix.");
                    break;

                default:
                    System.out.println("Menu tidak valid.");
                    break;
            }
        }

        input.close();
    }
}
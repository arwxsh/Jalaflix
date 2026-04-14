package Jalaflix;
import java.util.LinkedList;

public class PelangganReguler extends Pelanggan {
    private int durasiLangganan;
    private float diskon;

    public PelangganReguler(String kode, String nama, String telp, int umur) throws UmurNegatifException {
        super(kode, nama, telp, umur);
        this.statusKeanggotaan = "Reguler";
    }

    @Override
    public LinkedList<Film> lihatDaftarFilm() {
        LinkedList<Film> list = new LinkedList<>();
        try {
            list.add(new Film("The Matrix", Genre.ACTION, 1999, 15, "Seorang hacker menemukan kebenaran dunia simulasi."));
            list.add(new Film("Titanic", Genre.ROMANCE, 1997, 13, "Kisah cinta tragis di atas kapal pesiar yang tenggelam."));
            list.add(new Film("Inception", Genre.SCIFI, 2010, 13, "Pencuri yang mencuri rahasia dari alam bawah sadar."));
            list.add(new Film("The Dark Knight", Genre.ACTION, 2008, 13, "Batman berhadapan dengan Joker di Gotham."));
            list.add(new Film("Gladiator", Genre.ACTION, 2000, 17, "Jenderal Romawi yang dikhianati menuntut balas dendam."));
        } catch (TahunTooOldException e) {
            System.out.println(e.getMessage());
        }
        return list;
    }

    public float hitungDiskon() {
        return diskon;
    }

    public void updateDurasiLangganan(int hari) {
        this.durasiLangganan += hari;
    }
}
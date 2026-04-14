package Jalaflix;
import java.util.LinkedList;

public abstract class Pelanggan implements LayananPelanggan {
    private String kodePelanggan;
    private String nama;
    private LinkedList<Film> history = new LinkedList<>();
    private String nomorTelepon;
    protected String statusKeanggotaan;

    public Pelanggan(String kode, String nama, String telp, int umur) throws UmurNegatifException {
        if (umur < 0) throw new UmurNegatifException("Umur tidak boleh negatif!");
        this.kodePelanggan = kode;
        this.nama = nama;
        this.nomorTelepon = telp;
    }


    

    public void addHistory(Film film) {
        if (history.size() >= 10) {
            history.removeFirst();
        }
        history.add(film);
    }

    public void tontonFilm(Film film) {
        if (history.size() >= 10) {
            history.removeFirst();
        }
        history.addLast(film);
    }
    public LinkedList<Film> getHistory() {
        return history;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getKodePelanggan() {
        return kodePelanggan;
    }

    public void setKodePelanggan(String kodePelanggan) {
        this.kodePelanggan = kodePelanggan;
    }
}
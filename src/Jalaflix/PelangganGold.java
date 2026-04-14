package Jalaflix;
import java.util.LinkedList;

public class PelangganGold extends Pelanggan {
    private int pointReward;
    private boolean prioritasLayanan;

    public PelangganGold(String kode, String nama, String telp, int umur) throws UmurNegatifException {
        super(kode, nama, telp, umur);
    }

    @Override
    public void tontonFilm(Film film) {
        super.tontonFilm(film);
    }

    @Override
    public LinkedList<Film> lihatDaftarFilm() {
        LinkedList<Film> gabungan = new LinkedList<>();
        try {
            gabungan.add(new Film("The Matrix", Genre.ACTION, 1999, 15, "Seorang hacker menemukan kebenaran dunia simulasi."));
            gabungan.add(new Film("Titanic", Genre.ROMANCE, 1997, 13, "Kisah cinta tragis di atas kapal pesiar yang tenggelam."));
            gabungan.add(new Film("Inception", Genre.SCIFI, 2010, 13, "Pencuri yang mencuri rahasia dari alam bawah sadar."));
            gabungan.add(new Film("The Dark Knight", Genre.ACTION, 2008, 13, "Batman berhadapan dengan Joker di Gotham."));
            gabungan.add(new Film("Gladiator", Genre.ACTION, 2000, 17, "Jenderal Romawi yang dikhianati menuntut balas dendam."));

            gabungan.add(new Film("Dune: Part Two", Genre.SCIFI, 2024, 13, "Perjalanan Paul Atreides di planet gurun Arrakis."));
            gabungan.add(new Film("Oppenheimer", Genre.DRAMA, 2023, 17, "Kisah bapak bom atom J. Robert Oppenheimer."));
            gabungan.add(new Film("Avatar: The Way of Water", Genre.SCIFI, 2022, 13, "Keluarga Sully bertahan hidup di lautan Pandora."));
            gabungan.add(new Film("Spider-Man: No Way Home", Genre.ACTION, 2021, 13, "Peter Parker menghadapi musuh dari multiverse."));
            gabungan.add(new Film("Barbie", Genre.COMEDY, 2023, 13, "Barbie mengalami krisis eksistensial dan pergi ke dunia nyata."));
        } catch (TahunTooOldException e) {
            System.out.println(e.getMessage());
        }
        return gabungan;
    }

    public void tambahkanPoint(int jumlah) {
        this.pointReward += jumlah;
    }

    public int getPointReward() {
        return pointReward;
    }

    
}
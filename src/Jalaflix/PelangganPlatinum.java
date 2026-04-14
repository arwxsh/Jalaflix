package Jalaflix;
import java.util.LinkedList;

public class PelangganPlatinum extends Pelanggan {
    private int limitPremium;
    private boolean layananEksklusif;

    public PelangganPlatinum(String kode, String nama, String telp, int umur) throws UmurNegatifException {
        super(kode, nama, telp, umur);
    }

    @Override
    public void tontonFilm(Film film) {
        super.tontonFilm(film);
    }

    @Override
    public LinkedList<Film> lihatDaftarFilm() {
        LinkedList<Film> semua = new LinkedList<>();
        try {
            semua.add(new Film("The Matrix", Genre.ACTION, 1999, 15, "Seorang hacker menemukan kebenaran dunia simulasi."));
            semua.add(new Film("Titanic", Genre.ROMANCE, 1997, 13, "Kisah cinta tragis di atas kapal pesiar yang tenggelam."));
            semua.add(new Film("Inception", Genre.SCIFI, 2010, 13, "Pencuri yang mencuri rahasia dari alam bawah sadar."));
            semua.add(new Film("The Dark Knight", Genre.ACTION, 2008, 13, "Batman berhadapan dengan Joker di Gotham."));
            semua.add(new Film("Gladiator", Genre.ACTION, 2000, 17, "Jenderal Romawi yang dikhianati menuntut balas dendam."));

            semua.add(new Film("Dune: Part Two", Genre.SCIFI, 2024, 13, "Perjalanan Paul Atreides di planet gurun Arrakis."));
            semua.add(new Film("Oppenheimer", Genre.DRAMA, 2023, 17, "Kisah bapak bom atom J. Robert Oppenheimer."));
            semua.add(new Film("Avatar: The Way of Water", Genre.SCIFI, 2022, 13, "Keluarga Sully bertahan hidup di lautan Pandora."));
            semua.add(new Film("Spider-Man: No Way Home", Genre.ACTION, 2021, 13, "Peter Parker menghadapi musuh dari multiverse."));
            semua.add(new Film("Barbie", Genre.COMEDY, 2023, 13, "Barbie mengalami krisis eksistensial dan pergi ke dunia nyata."));

            semua.add(new Film("Stranger Things", Genre.SCIFI, 2016, 15, "Sekelompok anak melawan monster dari dimensi lain."));
            semua.add(new Film("Squid Game", Genre.THRILLER, 2021, 18, "Permainan mematikan demi hadiah uang jutaan Won."));
            semua.add(new Film("The Crown", Genre.DRAMA, 2016, 13, "Drama sejarah pemerintahan Ratu Elizabeth II."));
            semua.add(new Film("Money Heist", Genre.ACTION, 2017, 18, "Perampokan terbesar di Royal Mint of Spain."));
            semua.add(new Film("Dark", Genre.SCIFI, 2017, 18, "Misteri perjalanan waktu di kota kecil Jerman."));
        } catch (TahunTooOldException e) {
            System.out.println(e.getMessage());
        }
        return semua;
    }

    public void aksesFilmEksklusif() {
        this.layananEksklusif = true;
    }

    public void upgradeLayanan() {
        this.layananEksklusif = true;
    }
}
package Jalaflix;

public class Film {
    private String judul;
    private Genre genre;
    private int tahun;
    private int kategoriUmur;
    private String sinopsis;

    public Film(String judul, Genre genre, int tahun, int kategoriUmur, String sinopsis) throws TahunTooOldException{
        if(tahun<1800){
            throw new TahunTooOldException("Error: Tahun terlalu lama!(<1800)");
        }
        this.judul = judul;
        this.genre = genre;
        this.tahun = tahun;
        this.kategoriUmur = kategoriUmur;
        this.sinopsis = sinopsis;
    }
    
    public Genre getGenre() {
        return genre;
    }
    public String getJudul() {
        return judul;
    }
    public int getKategoriUmur() {
        return kategoriUmur;
    }
    public String getSinopsis() {
        return sinopsis;
    }
    public int getTahun() {
        return tahun;
    }
    
}

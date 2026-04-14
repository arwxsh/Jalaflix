package Jalaflix;

public enum Genre {
    ACTION("Action"), 
    HORROR("Horror"), 
    COMEDY("Comedy"), 
    DRAMA("Drama"), 
    ROMANCE("Romance"), 
    THRILLER("Thriller"), 
    MUSICAL("Musical"), 
    MYSTERY("Mystery"), 
    ADVENTURE("Adventure"),
    SCIFI("Sci-Fi"),
    ANIME(":Anime");

    private final String name;
    
    Genre(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }
}

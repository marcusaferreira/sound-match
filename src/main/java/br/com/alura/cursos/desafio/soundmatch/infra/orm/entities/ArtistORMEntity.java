package br.com.alura.cursos.desafio.soundmatch.infra.orm.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.EnumType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

import br.com.alura.cursos.desafio.soundmatch.domain.Artist;
import br.com.alura.cursos.desafio.soundmatch.domain.ArtistType;
import jakarta.persistence.Column;

@Entity
@Table(name = "artists")
public class ArtistORMEntity {

    @Id
    private String id;

    @Column(nullable = false)
    private String idArtist; // External artist ID

    @Column(nullable = false)
    private String name;

    private Integer formedYear;
    private Integer bornYear;
    private String biography;
    private String style;
    private String genre;
    private String website;
    private String gender;
    private Integer members;
    private String country;
    private String artistThumb;
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private ArtistType artistType;

    public ArtistORMEntity() {
    }

    public ArtistORMEntity(String idArtist, String name, Integer formedYear, Integer bornYear,
            String biography, String style, String genre, String website, String gender, Integer members,
            String country, String artistThumb, ArtistType artistType) {
        this.id = UUID.randomUUID().toString();
        this.idArtist = idArtist;
        this.name = name;
        this.formedYear = formedYear;
        this.bornYear = bornYear;
        this.biography = biography;
        this.style = style;
        this.genre = genre;
        this.website = website;
        this.gender = gender;
        this.members = members;
        this.country = country;
        this.artistThumb = artistThumb;
        this.artistType = artistType;
    }

    public ArtistORMEntity(String id, String idArtist, String name, Integer formedYear, Integer bornYear,
            String biography, String style, String genre, String website, String gender, Integer members,
            String country, String artistThumb, ArtistType artistType) {
        this.id = id;
        this.idArtist = idArtist;
        this.name = name;
        this.formedYear = formedYear;
        this.bornYear = bornYear;
        this.biography = biography;
        this.style = style;
        this.genre = genre;
        this.website = website;
        this.gender = gender;
        this.members = members;
        this.country = country;
        this.artistThumb = artistThumb;
        this.artistType = artistType;
    }

    public String getId() {
        return id;
    }

    public String getIdArtist() {
        return idArtist;
    }

    public String getName() {
        return name;
    }

    public Integer getFormedYear() {
        return formedYear;
    }

    public Integer getBornYear() {
        return bornYear;
    }

    public String getBiography() {
        return biography;
    }

    public String getStyle() {
        return style;
    }

    public String getGenre() {
        return genre;
    }

    public String getWebsite() {
        return website;
    }

    public String getGender() {
        return gender;
    }

    public Integer getMembers() {
        return members;
    }

    public String getCountry() {
        return country;
    }

    public String getArtistThumb() {
        return artistThumb;
    }

    public ArtistType getArtistType() {
        return artistType;
    }

    public void setIdArtist(String idArtist) {
        this.idArtist = idArtist;
    }

    public Artist toDomain() {
        return new Artist(
                this.id,
                this.name,
                this.formedYear,
                this.bornYear,
                this.biography,
                this.style,
                this.genre,
                this.website,
                this.gender,
                this.members,
                this.country,
                this.artistThumb,
                this.artistType);
    }

    public static ArtistORMEntity fromDomain(Artist artist) {
        return new ArtistORMEntity(
                artist.getId(),
                "",
                artist.getName(),
                artist.getFormedYear(),
                artist.getBornYear(),
                artist.getBiography(),
                artist.getStyle(),
                artist.getGenre(),
                artist.getWebsite(),
                artist.getGender(),
                artist.getMembers(),
                artist.getCountry(),
                artist.getArtistThumb(),
                artist.getArtistType());
    }

    public String toString() {
        return "ArtistORMEntity{" +
                "id='" + id + '\'' +
                ", idArtist='" + idArtist + '\'' +
                ", name='" + name + '\'' +
                ", formedYear=" + formedYear +
                ", bornYear=" + bornYear +
                ", biography='" + biography + '\'' +
                ", style='" + style + '\'' +
                ", genre='" + genre + '\'' +
                ", website='" + website + '\'' +
                ", gender='" + gender + '\'' +
                ", members=" + members +
                ", country='" + country + '\'' +
                ", artistThumb='" + artistThumb + '\'' +
                ", artistType=" + artistType +
                '}';
    }
}

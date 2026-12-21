package br.com.alura.cursos.desafio.soundmatch.infra.orm.entities;

/**
 * ArtistType
 */
public enum ArtistType {
    SOLO,
    BAND,
    DUO,
    TRIO,
    NONE;

    public static ArtistType fromNumberOfMembers(int members) {
        switch (members) {
            case 0:
                return NONE;
            case 1:
                return SOLO;
            case 2:
                return DUO;
            case 3:
                return TRIO;
            default:
                return BAND;
        }
    }
}

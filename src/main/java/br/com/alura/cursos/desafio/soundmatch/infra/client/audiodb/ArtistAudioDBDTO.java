package br.com.alura.cursos.desafio.soundmatch.infra.client.audiodb;

import br.com.alura.cursos.desafio.soundmatch.infra.orm.entities.ArtistORMEntity;
import br.com.alura.cursos.desafio.soundmatch.infra.orm.entities.ArtistType;

/**
 * ArtistAudioDBDTO
 */
public record ArtistAudioDBDTO(
                String idArtist,
                String strArtist,
                Integer intFormedYear,
                Integer intBornYear,
                String strBiography,
                String strStyle,
                String strGenre,
                String strWebsite,
                String strGender,
                Integer intMembers,
                String strCountry,
                String strArtistThumb) {

        public ArtistORMEntity toArtistORMEntity() {
                return new ArtistORMEntity(
                                null,
                                idArtist,
                                strArtist,
                                intFormedYear,
                                intBornYear,
                                strBiography,
                                strStyle,
                                strGenre,
                                strWebsite,
                                strGender,
                                intMembers,
                                strCountry,
                                strArtistThumb,
                                ArtistType.fromNumberOfMembers(intMembers != null ? intMembers : 0));
        }
}

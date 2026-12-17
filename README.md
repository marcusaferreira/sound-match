# sound-match
Project developed to complete the final Java course challenge on data persistence and queries with Spring Data JPA, at Alura.

## Challenge description file
[Java Challenge](https://github.com/alura-cursos/3355-java-desafio/blob/main/README.md)

## TheAudioDB API

The project accesses the [TheAudioDB API](https://www.theaudiodb.com/free_music_api) to obtain music information on the web.

### Windows certificates

If the network inspects HTTPS connections and Java reports `PKIX path building failed`,
configure the application's startup in VS Code with the following VM options:

```
-Djavax.net.ssl.trustStoreType=Windows-ROOT -Djavax.net.ssl.trustStore=NONE
```

This uses Windows' trusted root certificates instead of Java's default certificates.
The configuration is local: `.vscode/` is not versioned. Confirm with the network
administrator that the inspection is authorized, as it may access the API key and the
contents of requests.

# sound-match
Projeto para atender o desafio final do curso Java: persistência de dados e consultas com Spring Data JPA, realizado na Alura

## arquivo para a descrição do desafio
[Desafio Java](https://github.com/alura-cursos/3355-java-desafio/blob/main/README.md)

## Certificados no Windows

Se a rede inspecionar conexões HTTPS e o Java apresentar `PKIX path building failed`,
configure a inicialização da aplicação no VS Code com estas opções de VM:

```
-Djavax.net.ssl.trustStoreType=Windows-ROOT -Djavax.net.ssl.trustStore=NONE
```

Isso usa os certificados raiz confiáveis do Windows em vez dos certificados padrão
do Java. A configuração é local: `.vscode/` não é versionado. Confirme com o
administrador da rede que a inspeção é autorizada, pois ela pode acessar a chave de
API e o conteúdo das requisições.

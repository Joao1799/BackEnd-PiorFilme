# Outsera desafio Pior Filme API

Uma API REST que le os filmes do Golden Raspberry Awards (categoria Pior Filme) e retorna os produtores
com o menor e o maior intervalo entre dois prêmios consecutivos.

## Requisitos

- JDK 21, com a variável `JAVA_HOME` configurada

## Como executar

```
.\mvnw.cmd spring-boot:run
```

Ao iniciar a aplicação carrega o `Movielist.csv` em um banco H2 em memória.

## Endpoint

```
GET http://localhost:8080/produtores/intervalos-premios
```

## Como rodar os testes de integração

```
.\mvnw.cmd test
```

## Como usar outro CSV

Substitua o arquivo `src/main/resources/Movielist.csv`, mantendo o mesmo formato, e execute novamente.
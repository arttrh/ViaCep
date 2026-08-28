# Consulta de CEP (ViaCEP)

Aplicacao de console em Java que consulta um endereco a partir do CEP usando a
API REST publica do [ViaCEP](https://viacep.com.br).

## Requisitos

- Java 21
- Maven 3.9+

## Como rodar

Modo interativo (digite um CEP por vez, ENTER vazio para sair):

```bash
mvn exec:java
```

Modo direto, passando um ou mais CEPs por argumento:

```bash
mvn exec:java -Dexec.args="01001000 30140071"
```

Ou gerando o jar executavel (ja sai com as dependencias embutidas):

```bash
mvn package
java -jar target/ConsultaCEPReST-1.0-SNAPSHOT.jar 01001-000
```

## Exemplo de saida

```
CEP.........: 01001-000
Logradouro..: Praca da Se
Complemento.: lado impar
Unidade.....: -
Bairro......: Se
Cidade......: Sao Paulo
Estado......: Sao Paulo (SP)
Regiao......: Sudeste
DDD.........: 11
IBGE........: 3550308
```

## Testes

```bash
mvn test
```

Os testes sobem um servidor HTTP falso em `localhost` no lugar do ViaCEP, entao
rodam **sem depender de internet**.

## Estrutura

| Pacote | Responsabilidade |
| --- | --- |
| `ConsultarCEPReSTApplication` | Interface de console (leitura, laco, impressao) |
| `Service.ViaCEPService` | Chamada HTTP, normalizacao do CEP e parsing do JSON |
| `model.Endereco` | Endereco retornado pela API |
| `exception.*` | `CEPInvalidoException`, `CEPNotFoundException`, `ViaCEPIndisponivelException` |

## Tratamento de erros

O CEP e normalizado antes da chamada: pontuacao e removida e o tamanho e
validado, entao `01001-000`, `01.001-000` e `01001000` sao equivalentes.

| Situacao | Excecao |
| --- | --- |
| CEP sem 8 digitos | `CEPInvalidoException` |
| CEP inexistente (`{"erro": "true"}` ou HTTP 400/404) | `CEPNotFoundException` |
| Rede fora do ar / erro 5xx | `ViaCEPIndisponivelException` |

Na camada de console as tres viram mensagens amigaveis, sem stack trace.

> O cliente HTTP respeita as propriedades de proxy da JVM
> (`-Dhttps.proxyHost` / `-Dhttps.proxyPort`), o que ajuda em rede corporativa.

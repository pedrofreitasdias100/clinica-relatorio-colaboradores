# Relatórios e Colaboradores

Microsserviços de relatórios e cadastro profissional do sistema Clin+.

| Módulo | Porta interna | Registro no Eureka | Rota na Gateway |
| --- | --- | --- | --- |
| clinica-relatorio-service | 8086 | relatorio-service | `/api/relatorios/**` |
| clinica-colaboradores-service | 8087 | colaboradores-service | `/api/colaboradores/**` |

Java 21, Spring Boot 3.3.4, Spring Cloud 2023.0.3, Gradle 8.14.2 e PostgreSQL 16. Os módulos possuem Dockerfile próprio e compartilham o banco `clinica_db` com os demais serviços. A autenticação utiliza JWT HS256 emitido pelo serviço de usuários.

## Build

Com JDK 21:

```powershell
.\gradlew.bat verificar --no-daemon
```

Em Linux/macOS: `./gradlew verificar --no-daemon`.

## Execução com os demais serviços

A infraestrutura, autenticação, Gateway, pacientes, atendimentos, farmácia e auditoria estão no [repositório Trabalho-](https://github.com/pedrofreitasdias100/Trabalho-).

Clonar os dois repositórios no mesmo diretório pai:

```console
git clone https://github.com/pedrofreitasdias100/Trabalho-.git
git clone https://github.com/pedrofreitasdias100/clinica-relatorio-colaboradores.git
```

Na pasta `Trabalho-`, iniciar o ambiente conforme o README principal:

```powershell
powershell -ExecutionPolicy Bypass -File .\iniciar.ps1
```

Para utilizar os fontes deste repositório na mesma aplicação:

```console
docker compose -f compose.yaml -f ../clinica-relatorio-colaboradores/integracao/compose.fontes.yaml config --quiet
docker compose -f compose.yaml -f ../clinica-relatorio-colaboradores/integracao/compose.fontes.yaml up -d --build --wait --wait-timeout 300 relatorio colaboradores
```

O arquivo complementar substitui apenas os contextos de build dos dois serviços. Rede, volumes, chave JWT, registro no Eureka e rotas permanecem definidos no Compose principal. As instâncias dos mesmos serviços são recriadas na aplicação existente, preservando seus volumes.

## Configuração

- `JWT_SECRET`: mesma chave UTF-8 utilizada pelo serviço de usuários.
- `EUREKA_URI`: endereço do Eureka; no Compose, `http://eureka:8761/eureka/`.
- `EUREKA_INSTANCE_HOSTNAME`: nome do serviço na rede Docker.
- `SPRING_DATASOURCE_URL`: `jdbc:postgresql://db:5432/clinica_db`, igual nos sete serviços.
- `SPRING_DATASOURCE_USERNAME` e `SPRING_DATASOURCE_PASSWORD`: credenciais do PostgreSQL compartilhado.
- O esquema é inicializado pelo diretório `bd/sql` do repositório principal; o Hibernate utiliza `ddl-auto=validate`.

## Colaboradores

Cadastro de nome, cargo, especialidade, status e vínculo opcional com usuário. O vínculo é único e validado no banco. O cadastro exige CPF, email, telefone, horário e carga horária. Clínicas, setores, funções e especialidades são consultados em `GET /api/colaboradores/catalogos`. Consultas são permitidas aos perfis ADMINISTRADOR, USUARIO e COLABORADOR. Alterações são restritas ao administrador.

## Relatórios

Tipos: pacientes, atendimentos, medicamentos e colaboradores. O serviço consulta as APIs pelo Eureka e encaminha o JWT. O total corresponde à quantidade de registros. `inicio` e `fim` aplicam-se aos tipos pacientes e atendimentos. Consultas e geração são restritas ao administrador. Falhas na origem retornam indisponibilidade sem persistir um resumo vazio.

## Postman

Coleção: `postman/relatorios-colaboradores.postman_collection.json`. Configurar `adminEmail` e `adminPassword` com as credenciais do ambiente principal e executar o login para armazenar o token.

## Disponibilidade

Os processos dos serviços são independentes. O banco PostgreSQL é uma dependência comum: sua indisponibilidade afeta o acesso aos dados de todos os serviços. O volume e a inicialização do banco são definidos no Compose principal.

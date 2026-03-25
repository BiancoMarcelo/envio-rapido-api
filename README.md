# Envio Rápido API - Cadastro e Cálculo de Frete via APIs Externas

API REST desenvolvida em Java Spring Boot, realiza o cálculo de frete utilizando a API do Melhor Envio, 
armazenando os dados de envio e usuário em um banco de dados MySQL, com integração ao RabbitMQ
para publicação de mensagens de confirmação de cálculo de frete.


## Tecnologias e dependências principais

### Framework Principal
- Java: 21

### Spring Framework - Starters
-spring-boot-starter-data-jpa: 3.5.7 - Persistência de dados com JPA/Hibernate
-spring-boot-starter-security: 3.5.7 - Segurança e autenticação
-spring-boot-starter-validation: 3.5.7 - Validação de dados com Bean Validation
-spring-boot-starter-web: 3.5.7 - API REST com Spring MVC
-spring-boot-starter-amqp: 3.5.7 - Mensageria com RabbitMQ

### Segurança e Autenticação (JWT)
-java-jwt (Auth0): 4.5.0 - Biblioteca para trabalhar com JWT
-jjwt-api: 0.11.5 - API do JSON Web Token
-jjwt-impl: 0.11.5 - Implementação do JWT
-jjwt-jackson: 0.11.5 - Integração JWT com Jackson

### Banco de Dados
-mysql-connector-j: (versão gerenciada pelo Spring Boot) - Driver MySQL para produção
-h2: (versão gerenciada pelo Spring Boot) - Banco de dados em memória para testes

### Mensageria
-amqp-client (RabbitMQ): 5.27.1 - Cliente AMQP para RabbitMQ

### Utilitários
-modelmapper: 3.2.0 - Mapeamento automático entre objetos (DTOs e Entities)

### Documentação
-springdoc-openapi-starter-webmvc-ui: 2.8.13 - Geração automática de documentação OpenAPI/Swagger

### Testes
-spring-boot-starter-test: 3.5.7 - Ferramentas de teste (JUnit, Mockito, etc.)
-spring-security-test: (versão gerenciada) - Testes para Spring Security
-mockito-core: 5.12.0 - Framework de mock
-mockito-junit-jupiter: 5.12.0 - Integração Mockito com JUnit 5

### Cobertura de Código
-jacoco-maven-plugin: 0.8.11 - Análise de cobertura de testes

### Desenvolvimento
-spring-boot-devtools: 3.5.7 - Hot reload e ferramentas de desenvolvimento

## Arquitetura e estrutura de pacotes

client/
	Integração com APIs externas (ex: API do Melhor Envio para cálculo de frete)

config/
	Configurações da aplicação
    • SecurityConfig -> configuração de segurança e filtros JWT
    • RabbitMQConfig -> configuração de filas e exchanges
    • SwaggerConfig -> documentação OpenAPI/Swagger
    • ModelMapperConfig -> mapeamento de objetos (DTO <-> Entity)

controller/
	Camada de controle - endpoints REST
    • EnvioController -> CRUD de envios
    • UsuarioController -> gerenciamento de usuários
    • AuthController -> login e registro

dto/
	Data Transfer Objects - objetos de transferência
	• EnvioDTO -> dados de entrada/saída de envios
	• UsuarioDTO -> dados do usuário sem informações sensíveis
	• LoginRequestDTO -> credenciais de login
	• LoginResponseDTO -> token JWT de resposta

exception/
	Tratamento de exceções
	• GlobalExceptionHandler -> captura e trata erros globalmente
	• CustomExceptions -> exceções personalizadas do negócio

filter/
	Filtros HTTP
	• JwtAuthenticationFilter -> intercepta requisições e valida tokens JWT

messaging/
	Mensageria com RabbitMQ
	• producer/ -> publicadores de mensagens
	• consumer/ -> consumidores de mensagens (listeners)
	• config/ -> configuração de filas, exchanges e bindings

model/ 
	Entidades JPA - mapeamento do banco de dados
	• Usuario -> tabela de usuários
	• Envio -> tabela de envios
	• Endereco -> endereços de origem/destino

repository/
	Camada de persistência - acesso ao banco de dados
	• UsuarioRepository -> operações com usuários
	• EnvioRepository -> operações com envios

security/
	Componentes de segurança
	• JwtUtil -> geração e validação de tokens JWT
	• CustomUserDetailsService -> carrega dados do usuário para autenticação
	• SecurityFilter -> filtro customizado de segurança

service/
	Camada de negócio - regras e lógica da aplicação
	• EnvioService -> lógica de criação e gerenciamento de envios
	• UsuarioService -> gerenciamento de usuários
	• AuthService -> autenticação e autorização
	• FreteService -> cálculo de frete e integração com APIs

util/
	Classes utilitárias
	• DateUtils -> manipulação de datas
	• ValidationUtils -> validações customizadas
	• Constants -> constantes da aplicação
	
### A estrutura segue o padrão MVC, com DTOs intermediando entre Controller e Model.

## Como rodar o projeto localmente

### Pré-requisitos
- JDK 21+
- Maven 3.8+
- MySQL Server rodando na porta padrão (3306)
- RabbitMQ rodando na porta padrão (5672)

### Para rodar
1. Clone o repositório:
   ```bash
   git clone https://gitlab.com/seuusuario/envio-rapido-api.git
   cd envio-rapido-api

2. Configure o banco de dados no arquivo:
	src/main/resources/application.properties

Properties:
spring.datasource.url=jdbc:mysql://localhost:3306/envio_rapido?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=senha_aqui
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

3. Execute o projeto

4. Acesse o Swagger
	http://localhost:8080/swagger-ui.html
	Crie um usuário e senha 
	Faça a autenticação o usuário e copie o token no body response 
	Cole o token no começo da página, em "Authorize"
	
## Documentação da API 
- A API está documentada com **Swagger** (Springdoc OpenAPI).
- URL de acesso ao Swagger: http://localhost:8080/swagger-ui/index.html

## Integrações externas

## Melhor Envio API
- Endpoint usado: `https://sandbox.melhorenvio.com.br/api/v2/me/shipment/calculate`
- Autenticação: Bearer Token configurado via `application.properties`

## RabbitMQ
- Fila: `fila_calculo_frete`
- Publica mensagem de confirmação de cálculo de frete

## Autor 
- Marcelo Bianco de Carvalho
Desenvolvedor Estagiário Java 
email: meih@gft.com
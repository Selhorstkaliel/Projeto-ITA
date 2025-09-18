# Conversor de Temperatura - ITA

Este é um projeto desenvolvido para exercitar a criação de páginas dinâmicas com Servlets e testes utilizando Selenium.

## Funcionalidades

- **Interface Web**: Formulário HTML com dropdown para seleção do tipo de conversão e campo de entrada para temperatura
- **Conversões Suportadas**:
  - Celsius para Fahrenheit
  - Fahrenheit para Celsius
- **Fórmulas Utilizadas**:
  - C para F: `F = ((C × 9) ÷ 5) + 32`
  - F para C: `C = ((F - 32) × 5) ÷ 9`

## Tecnologias Utilizadas

- **Java 11**
- **Maven** para gerenciamento de dependências
- **Servlets 3.1** (javax.servlet-api)
- **Jetty 9.4** como servidor de aplicação
- **Selenium WebDriver** para testes automatizados
- **JUnit 5** para framework de testes

## Estrutura do Projeto

```
src/
├── main/
│   ├── java/com/ita/servlet/
│   │   └── TemperatureConverterServlet.java
│   └── webapp/
│       ├── index.html
│       └── WEB-INF/
│           └── web.xml
└── test/java/com/ita/selenium/
    ├── TemperatureConverterSeleniumTest.java
    └── TemperatureConverterSimpleTest.java
```

## Como Executar

### 1. Compilar o projeto
```bash
mvn clean compile
```

### 2. Executar a aplicação
```bash
mvn jetty:run
```

A aplicação estará disponível em: http://localhost:8080

### 3. Executar os testes Selenium
```bash
# Teste completo com JUnit
mvn test -Dtest=TemperatureConverterSeleniumTest

# Teste simples
mvn exec:java -Dexec.mainClass="com.ita.selenium.TemperatureConverterSimpleTest" -Dexec.classpathScope=test
```

## Testes Realizados

Os testes Selenium verificam:

1. ✅ **Conversão 100°C → 212°F**
2. ✅ **Conversão 212°F → 100°C**
3. Validação de formulário (tipos de entrada e campos obrigatórios)

## Capturas de Tela

- `temperature-conversion-form.png`: Formulário inicial da aplicação
- `temperature-conversion-result.png`: Exemplo de resultado de conversão

## Requisitos Funcionais Atendidos

- [x] Página HTML com formulário de conversão de temperatura
- [x] Dropdown para seleção entre Celsius↔Fahrenheit e Fahrenheit↔Celsius  
- [x] Campo de texto para entrada do valor da temperatura
- [x] Servlet que processa os parâmetros e realiza a conversão
- [x] Resposta em HTML com o valor convertido
- [x] Testes Selenium validando as conversões específicas solicitadas
- [x] Sem uso de frameworks adicionais (apenas Servlets puros)

## Arquivos de Entrega

- **Projeto Maven completo** (pode ser importado no Eclipse/NetBeans)
- **Código dos testes Selenium** (.java)
- **Capturas de tela** da execução dos testes
- **Arquivo WAR** para deploy (target/temperature-converter-1.0.0.war)

## Autor

Desenvolvido como parte da tarefa do ITA (Instituto Tecnológico de Aeronáutica).
# EstudoJavaFX

**Repositório para estudos de JavaFX no Eclipse, com exemplos e exercícios práticos.**  
**Repository for studying JavaFX in Eclipse, with examples and practical exercises.**

## 📋 Índice / Table of Contents

- [Sobre / About](#sobre--about)
- [Pré-requisitos / Prerequisites](#pré-requisitos--prerequisites)
- [Instalação / Installation](#instalação--installation)
- [Estrutura do Projeto / Project Structure](#estrutura-do-projeto--project-structure)
- [Exemplos / Examples](#exemplos--examples)
- [Exercícios Práticos / Practical Exercises](#exercícios-práticos--practical-exercises)
- [Como Executar / How to Run](#como-executar--how-to-run)
- [Configuração no Eclipse / Eclipse Setup](#configuração-no-eclipse--eclipse-setup)
- [Recursos Adicionais / Additional Resources](#recursos-adicionais--additional-resources)

## 📖 Sobre / About

Este repositório contém uma coleção abrangente de exemplos e exercícios práticos para aprender JavaFX. O projeto está estruturado de forma didática, progredindo de conceitos básicos até implementações mais avançadas.

*This repository contains a comprehensive collection of examples and practical exercises for learning JavaFX. The project is structured pedagogically, progressing from basic concepts to more advanced implementations.*

## ⚙️ Pré-requisitos / Prerequisites

- **Java 17** ou superior / or higher
- **Maven 3.6+**
- **Eclipse IDE** (recomendado / recommended) ou qualquer IDE Java / or any Java IDE
- **JavaFX 21** (incluído nas dependências Maven / included in Maven dependencies)

## 🚀 Instalação / Installation

### 1. Clonar o repositório / Clone the repository
```bash
git clone https://github.com/fernandoathaide/EstudoJavaFX.git
cd EstudoJavaFX
```

### 2. Compilar o projeto / Build the project
```bash
mvn clean compile
```

### 3. Executar um exemplo / Run an example
```bash
mvn javafx:run
```

## 📁 Estrutura do Projeto / Project Structure

```
src/main/java/com/estudojavafx/
├── fundamentos/           # Conceitos básicos / Basic concepts
│   ├── HelloWorld.java           # Primeira aplicação JavaFX
│   ├── ControlesBasicos.java     # TextField, Button, Label
│   └── EventosBasicos.java       # Manipulação de eventos
├── intermediarios/        # Conceitos intermediários / Intermediate concepts  
│   ├── LayoutsExemplo.java       # VBox, HBox, GridPane, BorderPane
│   └── TabelasEListas.java       # TableView e ListView
├── avancados/            # Conceitos avançados / Advanced concepts
│   ├── GraficosECharts.java      # Charts e gráficos
│   └── EstilosCSS.java           # Estilos e temas CSS
└── exercicios/           # Exercícios práticos / Practical exercises
    ├── Calculadora.java          # Calculadora funcional
    └── ListaTarefas.java         # Gerenciador de tarefas
```

## 💡 Exemplos / Examples

### 🌟 Fundamentos / Fundamentals

#### 1. HelloWorld.java
- Estrutura básica de uma aplicação JavaFX
- Conceitos de Stage, Scene e Node
- *Basic JavaFX application structure*

#### 2. ControlesBasicos.java  
- TextField, Button, Label
- Manipulação básica de eventos
- *Basic controls and event handling*

#### 3. EventosBasicos.java
- Diferentes tipos de eventos (clique, mouse, seleção)
- CheckBox, RadioButton, ToggleGroup
- *Different event types and controls*

### 🔧 Intermediários / Intermediate

#### 1. LayoutsExemplo.java
- **VBox**: Layout vertical
- **HBox**: Layout horizontal  
- **GridPane**: Layout em grade
- **BorderPane**: Layout com 5 regiões
- *Complete layout managers demonstration*

#### 2. TabelasEListas.java
- **ListView**: Lista simples com dados
- **TableView**: Tabela com múltiplas colunas
- Manipulação de dados dinâmicos
- *Lists and tables with dynamic data*

### 🎨 Avançados / Advanced

#### 1. GraficosECharts.java
- **LineChart**: Gráfico de linhas
- **BarChart**: Gráfico de barras
- **PieChart**: Gráfico de pizza
- *Different chart types and data visualization*

#### 2. EstilosCSS.java
- Aplicação de estilos CSS dinâmicos
- ColorPicker e controles de aparência
- Temas personalizados
- *Dynamic CSS styling and custom themes*

## 🏋️ Exercícios Práticos / Practical Exercises

### 🧮 1. Calculadora.java
**Funcionalidades / Features:**
- ✅ Operações básicas (+, -, ×, ÷)
- ✅ Interface similar às calculadoras modernas
- ✅ Tratamento de erros (divisão por zero)
- ✅ Botões com estilos personalizados

### 📝 2. ListaTarefas.java
**Funcionalidades / Features:**
- ✅ Adicionar/remover tarefas
- ✅ Marcar tarefas como concluídas
- ✅ Estatísticas em tempo real
- ✅ Interface intuitiva

## ▶️ Como Executar / How to Run

### Método 1: Maven JavaFX Plugin
```bash
# Executar HelloWorld (padrão)
mvn javafx:run

# Executar exemplo específico
mvn javafx:run -Djavafx.mainClass="com.estudojavafx.fundamentos.ControlesBasicos"
mvn javafx:run -Djavafx.mainClass="com.estudojavafx.exercicios.Calculadora"
```

### Método 2: Java Diretamente
```bash
# Compilar primeiro
mvn compile

# Executar com classpath do Maven
java -cp "target/classes:$(mvn dependency:build-classpath -Dmdep.outputFile=/dev/stdout)" com.estudojavafx.fundamentos.HelloWorld
```

### Método 3: IDE (Eclipse/IntelliJ)
1. Importar como projeto Maven
2. Clicar com botão direito na classe desejada
3. Selecionar "Run As" → "Java Application"

## 🌙 Configuração no Eclipse / Eclipse Setup

### 1. Importar Projeto / Import Project
1. **File** → **Import** → **Existing Maven Projects**
2. Selecionar a pasta do projeto clonado
3. Aguardar o download das dependências

### 2. Configurar JavaFX (se necessário)
1. **Window** → **Preferences** → **Java** → **Build Path** → **User Libraries**
2. Adicionar JavaFX se não estiver configurado automaticamente

### 3. Executar Exemplos
1. Navegar até a classe desejada no Package Explorer
2. **Right-click** → **Run As** → **Java Application**

## 📚 Recursos Adicionais / Additional Resources

### Documentação Oficial / Official Documentation
- [JavaFX Documentation](https://openjfx.io/)
- [Oracle JavaFX Tutorial](https://docs.oracle.com/javafx/2/)
- [OpenJFX Documentation](https://openjfx.io/openjfx-docs/)

### Tutoriais Recomendados / Recommended Tutorials
- [JavaFX Tutorial - Jenkov](http://tutorials.jenkov.com/javafx/index.html)
- [CodeJava JavaFX Tutorials](https://www.codejava.net/java-desktop-applications/javafx)

### Referências de Layout / Layout References
- **VBox**: Organização vertical de componentes
- **HBox**: Organização horizontal de componentes  
- **GridPane**: Layout em grade (linhas e colunas)
- **BorderPane**: Layout com 5 regiões (top, bottom, left, right, center)
- **StackPane**: Empilhamento de componentes

## 🤝 Contribuições / Contributions

Contribuições são bem-vindas! Sinta-se à vontade para:
- Adicionar novos exemplos
- Melhorar a documentação
- Reportar bugs
- Sugerir melhorias

*Contributions are welcome! Feel free to:*
- *Add new examples*
- *Improve documentation*  
- *Report bugs*
- *Suggest improvements*

## 📄 Licença / License

Este projeto está licenciado sob a GNU General Public License v3.0 - veja o arquivo [LICENSE](LICENSE) para detalhes.

*This project is licensed under the GNU General Public License v3.0 - see the [LICENSE](LICENSE) file for details.*

---

**Desenvolvido com ❤️ para a comunidade JavaFX**  
**Developed with ❤️ for the JavaFX community**
# Fundamentos JavaFX / JavaFX Fundamentals

Esta pasta contém os exemplos mais básicos de JavaFX, ideais para quem está começando.

*This folder contains the most basic JavaFX examples, ideal for beginners.*

## 📚 Conceitos Abordados / Concepts Covered

- **Estrutura básica** de uma aplicação JavaFX
- **Stage, Scene e Node** - hierarquia fundamental
- **Controles básicos**: Label, TextField, Button
- **Manipulação de eventos** simples
- **Layouts básicos**: VBox, StackPane

## 📖 Exemplos Incluídos / Examples Included

### 1. HelloWorld.java
**O que aprende / What you learn:**
- Como criar uma aplicação JavaFX mínima
- Conceito de Stage (janela) e Scene (conteúdo)
- Como exibir um componente simples (Label)

**Principais conceitos:**
```java
Stage primaryStage;        // Janela principal
Scene scene;              // Conteúdo da janela  
StackPane root;           // Layout container
Label label;              // Componente de texto
```

### 2. ControlesBasicos.java  
**O que aprende / What you learn:**
- TextField para entrada de texto
- Button para interação do usuário
- Event handling básico com setOnAction()
- Layout vertical com VBox

**Principais conceitos:**
```java
TextField txtNome;        // Campo de entrada
Button btnSaudar;         // Botão de ação
VBox root;               // Layout vertical
```

### 3. EventosBasicos.java
**O que aprende / What you learn:**
- Diferentes tipos de eventos (click, mouse enter/exit)
- CheckBox para seleções booleanas
- RadioButton e ToggleGroup para seleções mutuamente exclusivas
- Listeners para mudanças de propriedades

**Principais conceitos:**
```java
setOnAction()            // Evento de clique
setOnMouseEntered()      // Mouse entrou no componente
setOnMouseExited()       // Mouse saiu do componente
ToggleGroup             // Agrupa RadioButtons
addListener()           // Escuta mudanças de propriedades
```

## ▶️ Como Executar / How to Run

```bash
# HelloWorld - Exemplo mais básico
mvn javafx:run -Djavafx.mainClass="com.estudojavafx.fundamentos.HelloWorld"

# Controles Básicos - Interação simples
mvn javafx:run -Djavafx.mainClass="com.estudojavafx.fundamentos.ControlesBasicos"

# Eventos Básicos - Diferentes tipos de eventos
mvn javafx:run -Djavafx.mainClass="com.estudojavafx.fundamentos.EventosBasicos"
```

## 🎯 Próximos Passos / Next Steps

Depois de dominar estes conceitos básicos, você estará pronto para:

1. **Layouts mais complexos** (pasta `intermediarios/`)
2. **Tabelas e listas** com dados dinâmicos
3. **Gráficos e estilos** avançados

*After mastering these basic concepts, you'll be ready for:*
1. *More complex layouts (intermediarios/ folder)*
2. *Tables and lists with dynamic data*  
3. *Advanced graphics and styling*

## 💡 Dicas de Estudo / Study Tips

1. **Execute cada exemplo** e observe o comportamento
2. **Modifique o código** para experimentar variações
3. **Leia os comentários** no código para entender cada parte
4. **Pratique criando** suas próprias variações

*1. Run each example and observe the behavior*
*2. Modify the code to experiment with variations*
*3. Read the comments in the code to understand each part*  
*4. Practice creating your own variations*
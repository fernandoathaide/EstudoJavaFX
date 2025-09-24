# Exercícios Práticos JavaFX / JavaFX Practical Exercises

Esta pasta contém exercícios práticos completos que combinam vários conceitos JavaFX.

*This folder contains complete practical exercises that combine various JavaFX concepts.*

## 🎯 Objetivos / Objectives

- Aplicar conceitos aprendidos em projetos reais
- Desenvolver aplicações funcionais completas
- Praticar boas práticas de desenvolvimento
- Integrar múltiplos componentes e layouts

## 💼 Exercícios Disponíveis / Available Exercises

### 🧮 1. Calculadora.java - Calculadora Funcional

**Descrição / Description:**
Uma calculadora completa com interface gráfica similar às calculadoras modernas, implementando as quatro operações básicas com tratamento de erros.

*A complete calculator with graphical interface similar to modern calculators, implementing the four basic operations with error handling.*

**Conceitos Aplicados / Applied Concepts:**
- ✅ **Layouts**: BorderPane, GridPane
- ✅ **Eventos**: setOnAction para cada botão  
- ✅ **Lógica de negócio**: Operações matemáticas
- ✅ **Tratamento de erros**: Divisão por zero
- ✅ **Estilos CSS**: Aparência customizada dos botões
- ✅ **Controle de estado**: Gerenciamento de operações

**Funcionalidades / Features:**
- Operações básicas: +, -, ×, ÷
- Botão de limpar (C)
- Alternar sinal (±)  
- Cálculo de porcentagem (%)
- Ponto decimal
- Interface responsiva
- Tratamento de divisão por zero

**Como usar / How to use:**
```bash
mvn javafx:run -Djavafx.mainClass="com.estudojavafx.exercicios.Calculadora"
```

**Pontos de aprendizado / Learning points:**
- Como estruturar uma aplicação JavaFX complexa
- Gerenciamento de estado em aplicações GUI
- Tratamento de eventos em múltiplos componentes
- Aplicação de estilos CSS dinâmicos

---

### 📝 2. ListaTarefas.java - Gerenciador de Tarefas  

**Descrição / Description:**
Um sistema completo de gerenciamento de tarefas (To-Do List) com funcionalidades avançadas de organização e acompanhamento de progresso.

*A complete task management system (To-Do List) with advanced organization and progress tracking features.*

**Conceitos Aplicados / Applied Concepts:**
- ✅ **Collections**: ObservableList para dados dinâmicos
- ✅ **ListView**: Exibição de lista personalizada
- ✅ **Classe personalizada**: Modelo de dados Tarefa
- ✅ **Listeners**: Atualização automática de estatísticas
- ✅ **Alert dialogs**: Mensagens de feedback
- ✅ **Layouts complexos**: BorderPane com múltiplas regiões
- ✅ **Filtros**: Sistema de filtragem de dados

**Funcionalidades / Features:**
- ➕ Adicionar novas tarefas
- ✅ Marcar tarefas como concluídas/pendentes
- 🗑️ Remover tarefas individuais
- 🧹 Limpar todas as tarefas concluídas
- 📊 Estatísticas em tempo real (total, concluídas, pendentes, %)
- 🔍 Filtros para visualização
- ⌨️ Suporte a tecla Enter para adicionar tarefas
- 💾 Persistência durante a sessão

**Como usar / How to use:**
```bash
mvn javafx:run -Djavafx.mainClass="com.estudojavafx.exercicios.ListaTarefas"
```

**Pontos de aprendizado / Learning points:**
- Trabalhar com ObservableList e listeners
- Criar modelos de dados personalizados (classe Tarefa)
- Implementar funcionalidades CRUD básicas
- Integrar múltiplos componentes de interface
- Gerenciar atualizações automáticas de dados

---

## 🚀 Como Executar Todos / How to Run All

```bash
# Calculadora
mvn javafx:run -Djavafx.mainClass="com.estudojavafx.exercicios.Calculadora"

# Lista de Tarefas  
mvn javafx:run -Djavafx.mainClass="com.estudojavafx.exercicios.ListaTarefas"
```

## 🎓 Desafios de Extensão / Extension Challenges

### Para a Calculadora / For the Calculator:
1. **Histórico de cálculos** - Manter lista das operações realizadas
2. **Operações científicas** - Adicionar sin, cos, tan, log, etc.
3. **Memória** - Botões M+, M-, MR, MC
4. **Temas** - Modo claro/escuro

### Para a Lista de Tarefas / For the Task List:
1. **Persistência** - Salvar tarefas em arquivo
2. **Categorias** - Organizar tarefas por categoria  
3. **Datas** - Adicionar datas de vencimento
4. **Prioridades** - Sistema de alta/média/baixa prioridade
5. **Busca** - Campo de busca por descrição

## 💡 Dicas de Desenvolvimento / Development Tips

1. **Analise o código completo** antes de modificar
2. **Teste todas as funcionalidades** para entender o fluxo
3. **Experimente quebrar e corrigir** para aprender debugging
4. **Documente suas modificações** para referência futura
5. **Compare com aplicações reais** para inspiração

*1. Analyze the complete code before modifying*
*2. Test all features to understand the flow*
*3. Try breaking and fixing to learn debugging*
*4. Document your modifications for future reference*
*5. Compare with real applications for inspiration*

## 🏆 Próximos Níveis / Next Levels

Após completar estes exercícios, considere:
- **Integração com banco de dados** (SQLite, H2)
- **Aplicações multi-janela** com Stage secundárias  
- **Internacionalização** (i18n) para múltiplos idiomas
- **Testes unitários** para lógica de negócio
- **Empacotamento** como aplicação standalone
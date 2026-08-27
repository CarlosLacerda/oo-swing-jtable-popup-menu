# 🎓 Exercício 3 – Cadastro de Cidades com Menu de Contexto

![Java](https://img.shields.io/badge/Java-8%2B-orange?style=for-the-badge&logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/GUI-Swing-blueviolet?style=for-the-badge&logo=java&logoColor=white)
![JTable](https://img.shields.io/badge/Componente-JTable-yellow?style=for-the-badge)
![Status](https://img.shields.io/badge/status-conclu%C3%ADdo-brightgreen?style=for-the-badge)
![License](https://img.shields.io/badge/license-MIT-lightgrey?style=for-the-badge)
![OO](https://img.shields.io/badge/Paradigma-Orienta%C3%A7%C3%A3o%20a%20Objetos-9cf?style=for-the-badge)
![Nível](https://img.shields.io/badge/N%C3%ADvel-Exerc%C3%ADcio%20mais%20completo-red?style=for-the-badge)

Repositório de exercícios da disciplina de **Orientação a Objetos — PPOO**, com foco em interfaces gráficas utilizando a biblioteca **Swing** do Java.

> Aula 04 PPOO 

---

## 📚 Sobre a aula

Este é o **exercício mais completo da aula**, reunindo praticamente todo o conteúdo estudado até aqui sobre `JTable`: edição de células com `JComboBox`, seleção múltipla, manipulação de linhas via `DefaultTableModel` e, como novidade, a criação de um **menu de contexto (popup)** vinculado diretamente às linhas da tabela. São abordados:

- `JPopupMenu` + `JMenuItem`, para criar um menu que aparece sob demanda ao clique direito, assim como no exercício de menu popup da Aula 02, mas agora **acoplado a uma tabela**;
- `MouseAdapter` + `MouseEvent` + `isPopupTrigger()`, para detectar o clique com o botão direito de forma multiplataforma (tratando tanto `mousePressed` quanto `mouseReleased`, já que o sistema operacional define em qual dos dois eventos o botão direito realmente dispara o popup);
- `rowAtPoint(Point)`, para descobrir **sobre qual linha da tabela** o clique com o botão direito ocorreu;
- `setRowSelectionInterval(...)`, para selecionar automaticamente a linha clicada antes de exibir o menu — garantindo que a ação do menu afete a linha correta, mesmo que o usuário não tivesse clicado nela antes com o botão esquerdo;
- `insertRow(index, Object[])`, para inserir a linha duplicada **imediatamente após** a linha original;
- Reaproveitamento de `getColumnCount()`, `getValueAt()` e `removeRow()`, já vistos nos exercícios anteriores, agora combinados em uma funcionalidade de duplicação de registro.

## 🎯 Objetivo

Criar uma aplicação para cadastro de cidades contendo:

- UF (com `JComboBox` como editor de célula)
- Cidade
- População

A tabela deve permitir:

- Inclusão de cidades;
- Exclusão de várias linhas;
- Edição dos valores;
- Seleção de linhas;
- **Duplicação de uma linha**;
- **Exclusão através de menu de contexto**.

Ao clicar com o botão direito sobre uma linha, deve aparecer o menu:

```
┌──────────────────────┐
│ Duplicar linha         │
├──────────────────────┤
│ Excluir linha          │
└──────────────────────┘
```

### Regras — Duplicar linha
1. Obter a quantidade de colunas com `getColumnCount()`;
2. Criar um vetor `Object[] temp`;
3. Obter a linha selecionada com `getSelectedRow()`;
4. Utilizar um `for` para copiar os valores das células com `getValueAt()`;
5. Inserir a nova linha logo depois da original utilizando `insertRow()`.

### Regras — Excluir linha
1. Obter a linha com `getSelectedRow()`;
2. Remover com `removeRow()`.

### Recursos exigidos no popup
`JPopupMenu` · `JMenuItem` · `ActionListener` · `MouseAdapter` · `MouseEvent` · `isPopupTrigger()` · `rowAtPoint()` · `setRowSelectionInterval()`.

## 🗂 Estrutura do projeto

```
swing-jtable-popup/
├── Program.java   # Código-fonte da aplicação
└── README.md      # Este arquivo
```

## ▶️ Como executar

1. Certifique-se de ter o **JDK** instalado (Java 8 ou superior).
2. Compile o código:
   ```bash
   javac Program.java
   ```
3. Execute a aplicação:
   ```bash
   java Program
   ```

## 🖥️ Funcionamento

- A janela **"Cadastro cidade"** é dividida via `BorderLayout`:
  - **NORTE**: `JComboBox` de UFs, campos **Cidade** e **População**, e botões **Cadastrar** e **Excluir**;
  - **CENTRO**: a `JTable` de cidades, dentro de um `JScrollPane`.
- **Cadastrar**: adiciona uma nova linha com UF, cidade e população informados, e limpa os campos de texto.
- **Excluir (botão)**: remove todas as linhas selecionadas na tabela (múltipla seleção suportada), percorrendo os índices de trás para frente.
- **Edição direta na tabela**: a coluna UF usa o `JComboBox` como editor (`DefaultCellEditor`); Cidade e População são editáveis como texto simples.
- **Menu de contexto (botão direito do mouse)**:
  - Ao clicar com o botão direito sobre uma linha, o `MouseAdapter` identifica a linha correspondente com `rowAtPoint(e.getPoint())` e a seleciona com `setRowSelectionInterval(linha, linha)`, garantindo que o menu sempre opere sobre a linha efetivamente clicada;
  - **Duplicar linha**: copia todos os valores da linha selecionada para um vetor temporário (`getColumnCount()` + `getValueAt()` em loop) e insere uma cópia logo abaixo com `insertRow(linha + 1, temp)`;
  - **Excluir linha**: remove a linha selecionada com `removeRow(linha)`.
- O tratamento do popup cobre tanto `mousePressed` quanto `mouseReleased`, já que a forma como o botão direito dispara `isPopupTrigger()` varia entre sistemas operacionais (Windows dispara no `mouseReleased`, por exemplo).

## 🧩 Componentes e conceitos utilizados

| Componente / Método | Finalidade |
|---|---|
| `JTable` + `DefaultTableModel` | Exibição e manipulação dos dados das cidades |
| `JComboBox` + `DefaultCellEditor` | Editor customizado da coluna UF |
| `JPopupMenu` + `JMenuItem` | Menu de contexto com as ações Duplicar/Excluir |
| `MouseAdapter` + `MouseEvent` | Captura do clique do botão direito do mouse |
| `isPopupTrigger()` | Confirma se o evento de mouse deve abrir o popup |
| `rowAtPoint(Point)` | Identifica a linha clicada a partir da posição do mouse |
| `setRowSelectionInterval(...)` | Seleciona a linha clicada antes de abrir o menu |
| `getColumnCount()` | Quantidade de colunas, usada para montar o vetor de duplicação |
| `getValueAt(linha, coluna)` | Leitura dos valores da linha a ser duplicada |
| `insertRow(index, Object[])` | Insere a linha duplicada logo após a original |
| `removeRow(int)` | Remove a linha (via botão ou via menu de contexto) |

## 🛠 Tecnologias utilizadas

- ☕ Java (Swing)
- 🧩 Programação Orientada a Objetos
- 📊 Manipulação avançada de `JTable` / `DefaultTableModel`
- 🖱️ Menus de contexto vinculados a componentes de dados

## ✅ Checklist do exercício

- [x] Colunas: UF, Cidade, População
- [x] JComboBox como editor da coluna UF
- [x] Inclusão de cidades
- [x] Exclusão de várias linhas (via botão)
- [x] Edição direta dos valores na tabela
- [x] Seleção de linhas (simples e múltipla)
- [x] Duplicação de linha (menu de contexto)
- [x] Exclusão de linha via menu de contexto
- [x] Uso de `JPopupMenu`, `JMenuItem`, `ActionListener`
- [x] Uso de `MouseAdapter`, `MouseEvent`, `isPopupTrigger()`
- [x] Uso de `rowAtPoint()` e `setRowSelectionInterval()`

## ✍️ Autor

Exercício desenvolvido como parte das atividades práticas da disciplina de Orientação a Objetos — Aula 04 PPOO

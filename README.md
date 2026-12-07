# 📞 Agenda de Contatos — Prosa Code

> *"Conectando pessoas, ideias e histórias através do código."* ☕📖

**Startup:** Prosa Code<br>
**Disciplina:** Programação Orientada a Objetos (POO) — IFCE<br>
**Docente:** Prof. Roger Moura Sarmento

![Java](https://img.shields.io/badge/Java-21-47232C?style=for-the-badge&logo=openjdk&logoColor=D2E7AA)
![Interface](https://img.shields.io/badge/Interface-Java_Swing-66997B?style=for-the-badge&logo=java&logoColor=white)
![JDBC](https://img.shields.io/badge/Persist%C3%AAncia-JDBC-66997B?style=for-the-badge)
![MySQL](https://img.shields.io/badge/Banco_de_Dados-MySQL-A4CA8B?style=for-the-badge&logo=mysql&logoColor=27081D)
![License](https://img.shields.io/badge/Licen%C3%A7a-MIT-27081D?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Em_Desenvolvimento-66997B?style=for-the-badge)

---

## 👥 Equipe e Responsabilidades

| Integrante | Escopo e Entregas |
| :--- | :--- |
| **Rayssa** | Desenvolvimento completo da base do sistema desde a `v0.0.0` até a `v5.1.0` (arquitetura MVC, padrão DAO e persistência em arquivo TXT), além da criação do modelo visual e estrutural (wireframes/mockups) da interface da Agenda de Contatos. |
| **Felipe Chen Fan** | Implementação da `v6.0.0`, evolução da `v6.1.0` e desenvolvimento das interfaces Swing das versões `v7.0.0` e `v7.1.0`, mantendo MVC, DAO e JDBC/MySQL. |

---

## 📝 Descrição

A **Agenda de Contatos** é um módulo desktop de gestão de contatos pessoais e profissionais desenvolvido como parte do ecossistema de sistemas da **Prosa Code**, além de atuar como um projeto didático incremental para acompanhar a evolução dos conceitos trabalhados na disciplina de **Programação Orientada a Objetos (POO)**.

O sistema acompanha a evolução dos conceitos de programação — desde a utilização de variáveis e estruturas de dados em console até a aplicação de orientação a objetos, organização em camadas, persistência relacional e uma interface desktop em Java Swing com identidade retrô neo-brutalista em tons de verde.

Na `v6.0.0`, a aplicação Java de terminal permite cadastrar, listar, pesquisar, atualizar e excluir contatos armazenados no MySQL. Categorias, favoritos e navegação alfabética aparecem nos materiais de UI/UX como protótipo e planejamento visual; esses recursos não fazem parte da aplicação Java desta versão.

Na `v7.0.0`, a aplicação passa a iniciar por uma interface gráfica desktop em Swing, com telas de boas-vindas e agenda. A camada MVC + DAO e a persistência JDBC/MySQL permanecem compartilhadas; a interface de terminal `AgendaView` é mantida como legado da `v6.1.0`.

Na `v7.1.0`, a agenda aprimora os filtros e a navegação da tabela, permite marcar e excluir vários contatos em lote com confirmação explícita e oferece um botão próprio para fechar a janela.

---

## 🎯 Objetivos

- 📇 **Gestão de Contatos:** Cadastrar, listar, pesquisar, atualizar e excluir contatos (atributos: **Nome**, **Celular** e **E-mail**), além de apresentar informações sobre o sistema.

- 💾 **Persistência de Dados:** Armazenar os contatos no MySQL por meio de JDBC. O arquivo `contatos.txt` permanece no projeto como registro legado e não é importado automaticamente.

- 🗂️ **Organização dos Contatos:** Usar categorias (*Geral*, *Família*, *Amigos* e *Trabalho*) e favoritos para facilitar a localização e priorização dos registros.

- 🔍 **Busca e Navegação Ágil:** Pesquisar por ID ou nome, localizar nomes em tempo real na interface Swing e filtrar a listagem por favoritos ou categoria.

- 🎨 **Interface Desktop Retrô:** Oferecer uma experiência Java Swing com componentes próprios, caixas com sombra sólida e a paleta verde da Prosa Code.

- 🧩 **Evolução Incremental em POO:** Aplicar classes e objetos, coleções tipadas, encapsulamento, construtores, injeção de dependências e os padrões arquiteturais (**DAO** e **MVC**). A aplicação atual usa **Java Swing** e **JDBC/MySQL**.

---

## 🚀 Evolução do Projeto

### 📌 Base anterior: `v5.1.0` — MVC Completo
Nesta versão, consolidamos a implementação do padrão arquitetural **MVC (Model-View-Controller)** introduzido na `v5.0.0`. Anteriormente, a classe `Principal` ainda controlava o menu e coordenava as chamadas entre View e Controller; agora, toda a interação com o usuário foi centralizada em `AgendaView` (absorvendo as responsabilidades da antiga classe `Uteis`), simplificando `Principal` e aprimorando o desacoplamento entre as camadas.

- **Principais Alterações:**
  - Transferência do controle do menu e das interações de apresentação de `Uteis` e `Principal` para `AgendaView` (remoção de métodos e classes obsoletas);
  - Associação entre `AgendaView` e `AgendaController` via construtor e criação de métodos dedicados para executar cada operação do CRUD na View;
  - Refinamento dos métodos de `AgendaController` com reutilização da pesquisa nas operações de atualização e exclusão;
  - Manutenção da persistência em arquivos TXT utilizando `ContatoDAO`, validando a separação de responsabilidades e testes de regressão.
- **Conceitos Trabalhados:** Padrão arquitetural MVC, separação de responsabilidades, princípio da responsabilidade única, baixo acoplamento, associação entre objetos, injeção de dependências por construtor, encapsulamento, compartilhamento de referências, reutilização de métodos, refatoração, integração entre MVC e DAO, persistência em arquivos, tratamento de exceções, testes de regressão e validação arquitetural.

#### Organização MVC (`v5.1.0`)

| Componente | Responsabilidade | Implementação |
| :--- | :--- | :--- |
| **Model** | Representar os dados da aplicação | `Contato` |
| **View** | Receber informações, controlar o menu e apresentar resultados | `AgendaView` |
| **Controller** | Executar as operações sobre os contatos | `AgendaController` |

| Classe | Responsabilidade |
| :--- | :--- |
| **`Principal`** | Inicializar e conectar os componentes da aplicação |
| **`Contato`** | Representar os dados de um contato (`nome`, `celular`, `email`) — *Model* |
| **`AgendaView`** | Controlar o menu, receber informações e apresentar resultados — *View* |
| **`AgendaController`** | Executar as operações do CRUD e coordenar a persistência — *Controller* |
| **`ContatoDAO`** | Realizar a leitura e gravação dos contatos em arquivo (`contatos.txt`) — *DAO* |

```java
// Inicialização e conexão dos componentes na classe Principal
List<Contato> contatos = new ArrayList<>();

ContatoDAO dao = new ContatoDAO("contatos.txt");
dao.carregarContatos(contatos);

AgendaController controller = new AgendaController(contatos, dao);

Scanner sc = new Scanner(System.in);
AgendaView view = new AgendaView(sc, controller);

view.iniciar();
sc.close();
```

```java
// Exemplo de fluxo na AgendaView (Inclusão)
public void executarInclusao() {
    Contato contato = lerContato();
    controller.adicionarContato(contato);
    mostrarMensagem("Contato adicionado com sucesso!");
}
```

#### Persistência dos Dados (`contatos.txt`)
Os contatos são armazenados no arquivo `contatos.txt` (criado automaticamente durante a gravação, caso ainda não exista) utilizando `;` como separador. Ao iniciar, os registros são carregados para a memória; ao selecionar sair, `AgendaView` solicita ao `AgendaController` a gravação, que encaminha ao `ContatoDAO` — caso ocorra erro, uma mensagem é exibida e a aplicação permanece em execução.

```text
Maria;85999999999;maria@email.com
João;85988888888;joao@email.com
```

### Base concluída: `v6.0.0` — JDBC + MySQL

A versão `v6.0.0`, implementada por **Felipe Chen Fan**, substitui o DAO de arquivo por acesso JDBC ao banco MySQL e mantém a organização MVC. O sistema verifica a existência do banco `dbAgenda` e da tabela `tbContato`; quando necessário, solicita autorização no terminal antes de criá-los.

O CRUD utiliza consultas parametrizadas. A busca por nome aceita correspondências parciais, e a atualização e a exclusão identificam o registro pelo ID. `contatos.txt` é mantido intacto como arquivo legado e não é importado automaticamente.

O banco contém `tbContato` com `id INT AUTO_INCREMENT PRIMARY KEY`, `nome VARCHAR(100) NOT NULL`, `cel VARCHAR(20)` e `email VARCHAR(100)`. O campo Java `celular` corresponde à coluna `cel`.

#### Configuração local do MySQL

O projeto lê as variáveis de ambiente `DB_URL`, `DB_USER` e `DB_PASSWORD`. Para execução local sem configuração adicional, os valores padrão são `jdbc:mysql://localhost:3306/`, `root` e senha vazia. Configure credenciais próprias na configuração de execução do Eclipse; não registre senhas reais no repositório.

O projeto usa Java 21 no Eclipse e inclui o MySQL Connector/J em `lib/mysql-connector-j-26.10.0.jar`, registrado no Build Path.

Na estrutura da v6.0.0, `Conexao` e `InicializadorBanco` ficam em `src/br/edu/conexao/`; o driver fica em `lib/`. A estrutura visual e os recursos de UI/UX documentados mais adiante continuam separados do aplicativo de terminal.

A validação final da versão depende de compilação no Eclipse e de uma conexão com um servidor MySQL configurado.

### 📜 Histórico Completo de Versões

| Versão | Descrição |
| :--- | :--- |
| **`v0.0.0`** | Introdução às variáveis e cadastro de um contato |
| **`v0.1.0`** | Utilização de arrays para armazenar contatos |
| **`v0.2.0`** | Introdução a `List` e `ArrayList` |
| **`v0.3.0`** | Implementação das operações do CRUD |
| **`v1.0.0`** | Modularização das funcionalidades em métodos |
| **`v1.1.0`** | Organização dos métodos em classes |
| **`v1.1.1`** | Correção do funcionamento da opção de saída |
| **`v2.0.0`** | Introdução à manipulação de arquivos |
| **`v2.1.0`** | Persistência dos contatos em arquivo TXT |
| **`v3.0.0`** | Introdução aos conceitos de classe e objeto |
| **`v3.1.0`** | Utilização de `ArrayList<Contato>` |
| **`v3.2.0`** | CRUD utilizando objetos |
| **`v3.3.0`** | Encapsulamento e aprimoramento da classe `Contato` |
| **`v4.0.0`** | Introdução ao padrão DAO e organização em pacotes |
| **`v4.1.0`** | DAO orientado a objetos, com construtor e métodos de instância |
| **`v5.0.0`** | Introdução ao padrão MVC e separação entre Model, View e Controller |
| **`v5.1.0`** | Consolidação do MVC, centralização das interações na View e simplificação da classe `Principal` |
| **`v6.0.0`** | Persistência JDBC/MySQL, busca por ID ou nome e atualização/exclusão pelo ID |
| **`v6.1.0`** | Campos complementares do contato, migração segura do schema, favoritos, filtro por categoria, listagem tabular e confirmação visual nos fluxos de edição e exclusão |
| **`v7.0.0`** | Interface gráfica desktop em Java Swing com identidade retrô Prosa Code, mantendo MVC, DAO e MySQL |
| **`v7.1.0`** | Filtro automático por categoria, ordenação A–Z, seleção múltipla e exclusão em lote confirmada, além de botão para fechar a agenda |

`AgendaView` permanece disponível como interface de terminal legada da `v6.1.0`; a execução principal a partir da `v7.0.0` abre a interface Swing.

### 🏷️ Controle de Versões
O histórico abaixo registra as versões do produto documentadas pela equipe; a lista não afirma que cada versão possua uma tag Git. Tags de release devem corresponder a entregas concluídas no repositório do produto.

```text
- v0
  - v0.0.0
  - v0.1.0
  - v0.2.0
  - v0.3.0
- v1
  - v1.0.0
  - v1.1.0
  - v1.1.1
- v2
  - v2.0.0
  - v2.1.0
- v3
  - v3.0.0
  - v3.1.0
  - v3.2.0
  - v3.3.0
- v4
  - v4.0.0
  - v4.1.0
- v5
  - v5.0.0
  - v5.1.0
- v6
  - v6.0.0
  - v6.1.0
- v7
  - v7.0.0
  - v7.1.0
```

---

## ▶️ Como Executar

1. Instalar o **Java JDK 21**.
2. Abrir o projeto em uma IDE Java (como o Eclipse).
3. Instalar e iniciar o **MySQL Server**.
4. Conferir se `lib/mysql-connector-j-26.10.0.jar` está no Build Path do Eclipse.
5. Opcionalmente, configurar `DB_URL`, `DB_USER` e `DB_PASSWORD` nas variáveis de ambiente da configuração Run.
6. Localizar `Principal`, no pacote `br.edu.principal`, e executar `main()` para abrir a tela inicial Swing.

> *Nota:* Na primeira execução, o aplicativo solicita autorização para criar o banco ou a tabela quando estiverem ausentes. O arquivo `contatos.txt` é legado e não é carregado pela versão MySQL.

---

## 🛠️ Tecnologias Utilizadas

| Categoria | Tecnologia | Descrição |
| :--- | :--- | :--- |
| **Linguagem** | Java 21 | Linguagem principal orientada a objetos (POO, pacotes, encapsulamento, construtores) |
| **Arquitetura** | Padrões MVC e DAO | Separação completa entre Model, View, Controller e persistência desacoplada |
| **Coleções** | Java Collections Framework | Estruturas dinâmicas (`List` e `ArrayList`) |
| **Persistência legada** | Java I/O (`java.io`) | Arquivo `contatos.txt` preservado; não utilizado pela v6.0.0 |
| **Interface atual** | Java Swing | Interface desktop da v7.1.0, com componentes visuais personalizados |
| **Interface legada** | Terminal | `AgendaView`, mantida para referência e execução do fluxo CLI da v6.1.0 |
| **Banco de Dados** | MySQL | Armazenamento relacional dos contatos em `dbAgenda.tbContato` |
| **Persistência Relacional** | JDBC / MySQL Connector/J | Conexão e execução de operações SQL parametrizadas |
| **Design visual** | Swing customizado, wireframes, mockups e protótipo HTML | Componentes retrô da Prosa Code integrados à aplicação; os demais materiais documentam referências e planejamento UI/UX |
| **Controle de Versão** | Git / GitHub | Gestão do histórico de código-fonte e documentação do repositório |

---

## 📂 Organização do Projeto

```text
02-Agenda-de-contatos-v6/
├── .classpath
├── .gitignore
├── .project
├── .settings/                         # Preferências locais do Eclipse
├── LICENSE
├── README.md
├── contatos.txt                       # Arquivo legado; não usado pela v6.0.0
├── bin/                               # Saída de compilação, gerada pelo Eclipse
├── database/
│   ├── README.md
│   ├── DER/.gitkeep
│   ├── DL/.gitkeep
│   └── scripts/.gitkeep
├── docs/
│   ├── README.md
│   ├── diagrams/.gitkeep
│   ├── presentations/.gitkeep
│   ├── uml/.gitkeep
│   └── ui-ux/
│       ├── README.md
│       ├── mockups/
│       │   ├── README.md
│       │   ├── agenda-contatos-v1.png
│       │   └── agenda-contatos-v2.png
│       ├── prototypes/
│       │   ├── README.md
│       │   ├── .gitkeep
│       │   └── prosa_code_agenda_de_contatos_16_bit.html
│       └── wireframes/
│           ├── README.md
│           └── esboco-agenda.jpeg
├── lib/
│   └── mysql-connector-j-26.10.0.jar
├── resources/
│   ├── README.md
│   ├── icons/.gitkeep
│   └── images/.gitkeep
├── src/br/edu/
│   ├── conexao/
│   │   ├── Conexao.java
│   │   └── InicializadorBanco.java
│   ├── controle/AgendaController.java
│   ├── dao/ContatoDAO.java
│   ├── modelo/Contato.java
│   ├── principal/Principal.java
│   └── visao/
│       ├── AgendaView.java             # Interface CLI legada da v6.1.0
│       ├── AgendaFrame.java            # Agenda desktop Swing
│       ├── TelaInicialFrame.java       # Boas-vindas e status do banco
│       └── componentes/
│           ├── PaletaProsa.java
│           ├── FundoFaixasVerdesPanel.java
│           ├── CartaoRetroPanel.java
│           ├── BotaoRetro.java
│           ├── CampoTextoRetro.java
│           ├── ComboRetro.java
│           └── TituloProsaLabel.java
└── support/
    ├── README.md
    ├── documents/.gitkeep
    ├── references/.gitkeep
    ├── tutorials/.gitkeep
    └── videos/.gitkeep
```

O diretório `.git/` contém metadados do controle de versão e não faz parte dos arquivos do produto. `bin/` contém classes compiladas; `.settings/` guarda preferências locais do Eclipse.

## Base anterior — v6.1.0

A versão `v6.1.0` amplia os dados de cada contato com categoria, indicador de favorito, endereço/cidade e observações. O cadastro, a edição, as consultas e a listagem persistem esses campos em MySQL por JDBC.

A tabela principal exibe ID, favorito, nome, celular, e-mail e categoria em colunas alinhadas, com textos longos reduzidos para caber na tela. A opção de detalhes mostra também endereço e observações. O menu inclui listagem de favoritos, filtro pelas categorias Geral, Família, Amigos e Trabalho, e alternância de favorito por ID.

Na inicialização, o sistema cria a tabela com as novas colunas quando ela ainda não existe. Se a tabela da v6.0.0 já existir, consulta INFORMATION_SCHEMA.COLUMNS e adiciona somente colunas ausentes por ALTER TABLE, sem remover nem substituir os registros existentes. Essa migração depende das permissões de alteração de schema do usuário MySQL configurado.

A v6.1.0 mantém Java 21, MVC, DAO, JDBC e MySQL. Antes de publicar uma release, compile o projeto e valide a conexão e as operações com um servidor MySQL configurado.

Na exclusão, a aplicação busca o contato pelo ID, apresenta todos os dados e só remove o registro após confirmação com `S` ou `SIM`. Nas edições, os valores atuais são exibidos entre colchetes; pressionar Enter mantém cada valor, e `-` limpa os campos opcionais de endereço e observações.

### Recursos e correções da v6.1.0

- Persistência dos campos `categoria`, `favorito`, `endereco` e `observacoes` em `dbAgenda.tbContato`, com migração automática e não destrutiva das colunas ausentes.
- Listagem tabular alinhada, filtro por favoritos e categoria, detalhes completos por ID e pré-visualização com confirmação explícita antes da exclusão.
- Edição com exibição dos valores atuais; Enter conserva o valor correspondente. Endereço e observações podem ser limpos digitando `-`.
- Foram corrigidas falhas de validação herdadas de versões anteriores: nome obrigatório com pelo menos dois caracteres e que não seja formado somente por números; celular obrigatório com 8 a 15 dígitos e máscara permitida; e-mail opcional validado quando preenchido; categoria limitada às opções numeradas de 1 a 4; favorito limitado a S/SIM/N/NAO/NÃO. Entradas inválidas são recusadas e solicitadas novamente.
- Ajuste do alinhamento das caixas do console, reorganização do menu com a opção `0` para sair e leitura de entrada sem bloqueio antes da exibição do menu.

## v7.0.0 — Interface Gráfica Desktop (Java Swing)

A `v7.0.0` substitui a interface principal de linha de comando por uma interface gráfica desktop nativa em Java Swing. As camadas de modelo, Controller, DAO e persistência JDBC/MySQL são reutilizadas: a GUI acessa `Contato` por `AgendaController` e `ContatoDAO`, mantendo o armazenamento em `dbAgenda.tbContato`. A classe `AgendaView.java` permanece como interface CLI legada da `v6.1.0`.

### Identidade visual Prosa Code

A identidade retrô neo-brutalista usa quatro faixas horizontais verdes, cartões cinza-claro com contorno preto e sombra sólida deslocada, tipografia monoespaçada e o título `PROSA CODE` com sombra. Os componentes próprios são `FundoFaixasVerdesPanel`, `CartaoRetroPanel`, `BotaoRetro`, `CampoTextoRetro`, `ComboRetro`, `TituloProsaLabel` e a paleta compartilhada `PaletaProsa`, todos no pacote `br.edu.visao.componentes`.

### Fluxos e funcionalidades da GUI

- A tela inicial identifica o operador opcionalmente, consulta o status do MySQL e verifica `dbAgenda` e `tbContato` antes de abrir a agenda. Se o banco ou a tabela não existir, solicita confirmação gráfica; tabelas existentes passam pela migração aditiva das colunas da `v6.1.0`.
- O formulário permite cadastrar e editar contatos com validação de nome, celular e e-mail, além de categoria, favorito, endereço e observações.
- A tabela interativa exibe ID, favorito, nome, celular, e-mail, categoria e endereço. Selecionar uma linha carrega os dados no formulário; a busca por nome filtra enquanto o usuário digita, e os filtros mostram todos, favoritos ou uma categoria.
- A ação rápida alterna o favorito. A exclusão apresenta todos os campos do contato e exige confirmação antes de removê-lo.

### Execução e pacotes

No Eclipse, atualize o projeto e execute `src/br/edu/principal/Principal.java`. O `main()` agenda a criação da interface em `SwingUtilities.invokeLater(...)`; o driver MySQL permanece em `lib/mysql-connector-j-26.10.0.jar`. A nova organização de pacotes está listada em [Organização do Projeto](#-organização-do-projeto), incluindo `br.edu.visao.AgendaFrame`, `br.edu.visao.TelaInicialFrame` e `br.edu.visao.componentes`.

## v7.1.0 — Filtros, seleção múltipla e navegação

A `v7.1.0` aprimora a tela Swing sem substituir as camadas MVC + DAO nem a persistência MySQL:

- O combo de categoria filtra a lista assim que uma categoria é escolhida. `TODOS` limpa a busca e restaura a categoria padrão.
- A lista abre e recarrega em ordem alfabética A–Z, ignorando maiúsculas e minúsculas, e inclui o botão `ORDENAR A-Z`.
- Uma coluna de checkboxes permite selecionar contatos e solicitar exclusão em lote. O diálogo mostra cada ID e nome e oferece `Sim, excluir` ou `Não, cancelar`; a operação em lote usa transação para evitar remoção parcial.
- A exclusão individual também mostra ID e nome e exige confirmação explícita. O botão `FECHAR AGENDA` e o controle de fechar da janela pedem confirmação antes de encerrar.
- O campo de busca exibe a dica `Buscar contato por nome...` quando está vazio.

As telas inicial e principal identificam a versão como `v7.1.0`. A estrutura de pacotes continua em `br.edu.visao` e `br.edu.visao.componentes`; a interface CLI `AgendaView.java` permanece como legado da `v6.1.0`.

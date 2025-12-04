# Sistema de Curadoria e Compartilhamento de Recursos sobre IA Responsável e Cibersegurança

Um sistema de gerenciamento de usuários e recursos (posts) desenvolvido em Java e persistência de dados via JDBC com MySQL.

---

## Funcionalidades Principais

* **Autenticação:** Login para Administrador e Usuário comum.
* **Gerenciamento de Usuários (Admin):** CRUD (Criar, Ler, Editar, Excluir) de usuários, incluindo controle de status (Ativo/Inativo).
* **Gerenciamento de Recursos (Colaborador/Admin):** Criação, visualização e exclusão de postagens.
* **Filtragem de postagens:** Filtragem de posts por Título, Autor, Categoria e Interesses do usuário logado.

---

## Instalação e Configuração

Siga os passos abaixo para configurar e executar o projeto em sua máquina local.

### 1. Pré-requisitos

Certifique-se de ter instalado:

* **Java Development Kit (JDK) 17+ (ajustar a sua versão do JDK no pom.xml)**
* **MySQL Server e Workbench**
* **IDE Java** (IntelliJ IDEA ou VS Code)

### 2. Configuração do Banco de Dados

#### Criação do Esquema

Crie o banco de dados e as tabelas necessárias, executando o script de mysql.txt no MySQL Workbench

#### Configuração da Conexão

Localize a classe 'ConnectionFactory', responsável pela conexão com o banco de dados, e atualize os detalhes de conexão.
caminho da classe ConnectionFactory: src\main\java\org\example\Model\ConnectionFactory.java

### 3. Execução do Projeto

### Clonagem do Repositório
* Crie uma nova pasta no seu sistema e clone o repositório
* Carregue o arquivo **pom.xml** para baixar as dependências do projeto
* execute o arquivo **Main.java** para iniciar a aplicação

# Funcionalidades Principais do Sistema

Esta sessão lista e descreve as principais funcionalidades do sistema, separadas por módulo e nível de acesso.

Para acessar as interfaces de usuário comum e administrador, use as seguintes credenciais após a execução do script do BD:
**Usuário Comum:** 
* nome de usuário: usuario
* senha: usuario

**Administrador:**
* nome de usuário: admin
* senha: admin
  
---

## 1. Módulo de Autenticação e Acesso

Responsável pela entrada segura e segmentação das permissões do usuário.

* **Login Seguro:** Autenticação baseada em credenciais (nome de usuário e senha).
* **Controle de Status:** Verificação de que o usuário está **Ativo** antes de permitir o acesso. Contas inativas são bloqueadas.
* **Perfis de Acesso:** Separação clara entre as interfaces de **Administrador** e **Usuário Comum**.

---

## 2. Módulo de Gerenciamento de Recursos (Postagens)

Foco na criação, visualização e manipulação do conteúdo (posts).

### 2.1. Criação de Conteúdo
* **Criação de Postagens:** Formulário dedicado para criação de novos recursos com campos como Título, Autor, Descrição, Categoria e Link.
* **Registro de Autoria:** O sistema registra automaticamente o `user_id` do criador, garantindo rastreabilidade.

### 2.2. Visualização e Interação
* **Listagem Centralizada:** Exibição de todas as postagens em um painel unificado (feed).
* **Visualização Detalhada:** Painéis individuais para cada postagem, exibindo Título, Autor (nome digitado), Criador (usuário do sistema) e Data.
* **Ação Rápida:** Funcionalidade **"Copiar Link"** para copiar rapidamente o URL do recurso para a área de transferência do sistema.
* **Exclusão Própria:** Usuários (Colaboradores/Admin) podem **excluir apenas as postagens que criaram**, após confirmação de segurança.

### 2.3. Filtragem Avançada
A listagem de postagens permite a aplicação de filtros encadeados:
* **Filtro por Título, Autor e Criador (usuário do sistema).**
* **Filtro por Categoria:** Seleção de categorias específicas (e.g., 'ciberseguranca').
* **Filtro Pessoal:** Opção **"Somente Minhas Postagens"** para listar apenas o conteúdo do usuário logado.
* **Filtro por Interesses:** Opção de visualizar postagens que correspondem às categorias definidas como `Interesse 1` e `Interesse 2` do perfil.

---

## 3. Módulo de Administração (Admin Exclusivo)

Funções de alto nível para gerenciar contas de usuários e postagens.

* **Gerenciamento de Usuários (CRUD):**
    * **Cadastro:** Criar novas contas de usuário (Colaborador ou Admin).
    * **Edição:** Alterar Nome, Nível de Acesso e Interesses de qualquer usuário.
* **Controle de Status:** Capacidade de **Ativar** ou **Inativar** contas de usuário para controle de acesso.
* **Visualização de Posts:** Acesso ao painel de controle de postagens para visualização e exclusão de posts.

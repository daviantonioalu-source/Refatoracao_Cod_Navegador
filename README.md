# 🌐 FireFosco Premium - Histórico de Navegação

## 📖 Descrição

Este projeto foi desenvolvido em Java com o objetivo de simular um sistema de histórico de navegação de um navegador web.

O sistema permite ao usuário:

- Adicionar páginas ao histórico;
- Inserir páginas no início, meio ou final da lista;
- Remover páginas do histórico;
- Visualizar todas as páginas armazenadas;
- Navegar através de uma estrutura de lista duplamente encadeada.

O projeto foi desenvolvido para fins acadêmicos, visando o estudo de Estruturas de Dados, especialmente Listas Duplamente Encadeadas.

---

## 🎯 Objetivos

Implementar uma estrutura capaz de:

- Avançar entre páginas;
- Voltar páginas;
- Visualizar o histórico completo;
- Remover páginas do histórico;

Utilizando uma lista duplamente encadeada para permitir navegação em ambas as direções.

---

## 🛠️ Tecnologias Utilizadas

- Java
- IntelliJ IDEA
- Scanner (entrada de dados)
- Programação Orientada a Objetos (POO)

---

## 📂 Estrutura do Projeto

```text
src/
├── Main.java
├── Navegador.java
└── Pagina.java
```

---

## 📄 Classe Pagina

Representa uma página acessada pelo navegador.

### Atributos

| Atributo | Tipo |
|-----------|--------|
| titulo | String |
| url | String |
| horario | String |
| anterior | Pagina |
| proximo | Pagina |

### Responsabilidades

- Armazenar informações da página;
- Manter referências para a página anterior e próxima;
- Exibir informações formatadas através do método `toString()`.

---

## 📄 Classe Navegador

Responsável por gerenciar o histórico de navegação.

### Principais Métodos

| Método | Função |
|----------|----------|
| inserirNoInicio() | Insere página no início |
| inserirNoFinal() | Insere página no final |
| inserirNoMeio() | Insere página em posição específica |
| removerDoInicio() | Remove primeira página |
| removerDoFinal() | Remove última página |
| removerDoMeio() | Remove página por posição |
| listar() | Exibe todo o histórico |

---

## 📄 Classe Main

Responsável pela interação com o usuário através do terminal.

### Funcionalidades

- Exibição do menu principal;
- Leitura das entradas do usuário;
- Chamada dos métodos da classe Navegador;
- Controle do fluxo da aplicação.

---

## 🔄 Funcionamento da Lista Duplamente Encadeada

Cada página possui duas referências:

```text
Anterior ← Página → Próximo
```

Exemplo:

```text
Google <--> YouTube <--> GitHub <--> ChatGPT
```

Isso permite percorrer a estrutura tanto para frente quanto para trás.

---

## 🚀 Como Executar

### 1. Clonar o repositório

```bash
git clone URL_DO_REPOSITORIO
```

### 2. Abrir no IntelliJ IDEA

Abra a pasta do projeto pelo IntelliJ.

### 3. Executar

Execute a classe:

```text
Main.java
```

---

## 📋 Exemplo de Uso

```text
===== FireFosco Premium =====

1 - Inserir página no início
2 - Inserir página no final
3 - Inserir página no meio
4 - Remover página do início
5 - Remover página do final
6 - Remover página do meio
7 - Listar histórico
8 - Sair
```

---

## ⚠️ Desafios Encontrados

Durante o desenvolvimento foram encontrados alguns desafios, como:

- Manipulação correta dos ponteiros `anterior` e `proximo`;
- Tratamento de listas vazias;
- Atualização correta dos ponteiros `inicio` e `fim`;
- Correção de erros de lógica em inserções e remoções;
- Prevenção de erros do tipo `NullPointerException`.

---

## 🔧 Possíveis Melhorias Futuras

- Implementar navegação real entre páginas;
- Adicionar busca por título ou URL;
- Utilizar `LocalTime` para horários;
- Persistir histórico em arquivo;
- Implementar interface gráfica com Swing ou JavaFX;
- Refatorar utilizando `LinkedList` da Java Collections Framework.

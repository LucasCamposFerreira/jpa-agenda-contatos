# 📇 Agenda de Contatos – Aplicativo Desktop

Este é um aplicativo simples e intuitivo para gerenciar contatos, com uma interface agradável e fácil de usar. Com ele é possível incluir, editar e remover contatos de forma prática.

---

## ✨ O que dá pra fazer

- ➕ Adicionar contatos
- 📝 Editar contatos já existentes
- ❌ Remover contatos com confirmação
- 👀 Visualizar tudo em uma lista organizada
- 🛑 Prevenção de campos vazios
- 🗃 Dados salvos no banco

---

## 🖥 Como usar

1. Abra o programa  
2. Clique no botão **+** para adicionar um contato  
3. Preencha Nome, Email e Telefone  
4. Clique em salvar  
5. O contato aparecerá automaticamente na tabela 👍  
6. Use ✏ para editar  
7. Use 🗑 para deletar  

---

## 🛠 Tecnologias

- Java
- JavaFX
- PostgreSQL
- JPA / Hibernate
- Maven

---

## 💾 Banco de dados

O sistema usa o PostgreSQL para armazenar os contatos.  
A tabela é:

```sql
CREATE TABLE contatos (
  id SERIAL PRIMARY KEY,
  nome VARCHAR(100) NOT NULL,
  email VARCHAR(120) NOT NULL,
  telefone VARCHAR(20) NOT NULL
);
```

## ■ Estrutura do projeto
```
src/
■■■ main/
■■■■■■ java /
■■■■■■■■■ org/
■■■■■■■■■■■■ controller/
■■■■■■■■■■■■■■■ ContatoController
■■■■■■■■■■■■■■■ AddContactController
■■■■■■■■■■■■■■■ EditContatoController
■■■■■■■■■■■■■■■ ConfirmDeleteController
■■■■■■■■■■■■ dao/
■■■■■■■■■■■■■■■ ContatoDAO
■■■■■■■■■■■■ model/
■■■■■■■■■■■■■■■ Contato
■■■■■■ resources/
■■■■■■■■■ jpaagendacontatos/
■■■■■■■■■■■■ add-contact-view.fxml
■■■■■■■■■■■■ edit-contact-view.fxml
■■■■■■■■■■■■ confirm-delete-view.fxml
```
---
## ■ Como rodar o projeto
1. Configure o banco e URL no persistence.xml
2. Inicie o projeto pela classe principal
3. A UI irá abrir mostrando a tabela de contatos
---
## 👨‍💻 Autor

Lucas Campos – Desenvolvedor & Estruturação do projeto

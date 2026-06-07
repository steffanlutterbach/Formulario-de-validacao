# Formulário de Validação

Projeto com formulário HTML com validações completas e backend Java Spring Boot para salvar cadastros em banco SQLite.

## Requisitos

- **Java 17+**
- **Maven 3.9+**
- Navegador web moderno (Chrome, Firefox, Edge)

## Funcionalidades

### Frontend (Form.html)
-  Validação de **CPF real** com algoritmo oficial
-  Máscaras automáticas para CPF, Telefone, CEP e RA
-  Validação de email com requisitos específicos
-  Validação de senha forte (mínimo 8 caracteres, maiúscula, minúscula e número)
-  Interface responsiva com design moderno
-  Mensagens de erro customizadas em tempo real

### Backend (Spring Boot)
-  API REST para salvar cadastros
-  Hash de senha com BCrypt (segurança)
-  CORS habilitado para aceitar requisições do frontend
-  Banco de dados SQLite local (sem dependências externas)

## Como executar

### 1. Rodar a API Java

No terminal, navegue até a pasta do projeto:

```powershell
cd C:\Users\ANDRE\Desktop\Formulario-de-validacao
```

Inicie o servidor Spring Boot:

```powershell
mvn spring-boot:run
```

Ou, se tiver Maven no PATH:

```powershell
mvn spring-boot:run
```

A API estará disponível em: **http://localhost:8080**

O banco SQLite será criado automaticamente em `dados/formulario.db`

### 2. Abrir o formulário no navegador

Abra o arquivo `Form.html` no navegador (duplo clique ou arraste para o navegador).

### 3. Testar o formulário

1. Preencha todos os campos com dados válidos
2. Use CPF válido (ex: 123.456.789-09 - só exemplo, use um real)
3. Senha deve ter: mínimo 8 caracteres, 1 maiúscula, 1 minúscula, 1 número
4. Clique em **"Cadastrar"**
5. Se bem-sucedido, verá mensagem de sucesso

## Banco de dados

As tabelas são criadas automaticamente pela aplicação na primeira execução.

### Verificar cadastros no DBeaver

1. Clique em `Nova Conexão`
2. Escolha `MySQL`
3. Configure com as mesmas credenciais do `application.properties`
4. Conecte

Para listar todos os cadastros:

```sql
SELECT id, nome, sobrenome, email, cpf, telefone, data_criacao FROM cadastro;
```

Para ver a senha (hash BCrypt):

```sql
O banco SQLite é criado automaticamente na primeira execução em:

```txt
dados/formulario.db
```

### Visualizar dados no DBeaver

1. Clique em `Nova Conexão`
2. Escolha `SQLite`
3. Caminho do arquivo: selecione `dados/formulario.db`
4. Conecte

Para listar todos os cadastros:

- Verifique o console da API para mensagens de erro

### Erro ao tentar conectar ao banco
- Certifique-se de que a pasta `dados/` existe
- Se não existir, crie-a manualmente
- Verifique se tem permissão de escrita na pasta

```sql
SELECT * `application.properties`
- Verifique se o banco `formulario_db` existe

### Validação não funciona
- Limpe o cache do navegador (Ctrl+Shift+Delete)
- Recarregue a página (Ctrl+R ou F5)
- Verifique o console do navegador (F12) para erros JavaScript

## Estrutura do projeto

```
Formulario-de-validacao/
├── Form.html                          # Formulário frontend
├── pom.xml                            # Dependências Maven
├── README.md                          # Este arquivo
├── dados/                             # Dados (criado automaticamente)
├── src/
│   ├── main/
│   │   ├── java/com/formulario/validacao/
│   │   │   ├── Cadastro.java          # Entidade do banco
│   │   │   ├── CadastroController.java # Controller REST
│   │   │   ├── CadastroRepository.java # Repository JPA
│   │   │   ├── CadastroRequest.java   # DTO de requisição
│   │   │   └── FormularioValidacaoApplication.java # Main
│   │   └── resources/
│   │       └── application.properties # Configurações
│   └── test/
└── target/                            # Build (gerado automaticamente)
```

## Exemplo de dados válidos para testar

| Campo | Valor Exemplo |
|-------|---|
| Nome | Fulano |
| Sobrenome | Siclano |
| RA | 123456 |
| Idade | 25 |
| CPF | 123.456.789-09 |
| Email | fulano@example.com |
| Telefone | (11) 99999-9999 |
| CEP | 12345-678 |
| Gênero | Masculino |
| Senha | Senha@123 |

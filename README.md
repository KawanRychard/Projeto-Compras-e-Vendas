# Sistema de Compras e Vendas

Aplicação desktop em Java Swing para cadastros e movimentações de compras e vendas. Usa Hibernate para persistência em PostgreSQL e Apache PDFBox para gerar relatórios em PDF.

## Funcionalidades

- Cadastro e consulta de usuários, clientes, fornecedores e produtos.
- Registro e consulta de compras e vendas, incluindo itens e pagamentos.
- Geração de relatórios PDF para os cadastros e movimentações.

## Requisitos

- JDK 17.
- Maven.
- PostgreSQL.

As dependências Java são declaradas no `pom.xml` e baixadas pelo Maven.

## Configuração do PostgreSQL

Edite `src/main/resources/hibernate.cfg.xml` para apontar para sua instalação do PostgreSQL:

- URL JDBC, incluindo host, porta e nome do banco.
- Usuário e senha do banco.

O arquivo vem com valores genéricos (`nome_do_banco`, `seu_usuario` e `sua_senha`); substitua-os localmente. Não publique credenciais reais no repositório.

O Hibernate não cria nem atualiza as tabelas automaticamente com a configuração atual. Antes de iniciar o aplicativo, o banco e o esquema compatível com os modelos da aplicação precisam existir.

## Compilar e executar

No PowerShell ou Prompt de Comando, a partir da pasta que contém o `pom.xml`:

```powershell
mvn clean package
mvn org.codehaus.mojo:exec-maven-plugin:3.5.0:java "-Dexec.mainClass=principal.FormMenu"
```

O nome da classe principal no comando é `principal.FormMenu`. O Maven pode precisar de acesso à internet na primeira execução para baixar dependências e o plugin.

Também é possível abrir a pasta como projeto Maven no Apache NetBeans e executar a ação **Run Project**.

## Estrutura

| Caminho | Conteúdo |
|---|---|
| `src/main/java/controller/` | Controladores da aplicação |
| `src/main/java/dao/` | Acesso a dados com Hibernate |
| `src/main/java/model/` | Entidades persistidas no PostgreSQL |
| `src/main/java/principal/` | Janela principal e inicialização |
| `src/main/java/relatorios/` | Geração e abertura dos relatórios PDF |
| `src/main/java/view/` | Telas e modelos de tabelas Swing |
| `src/main/java/util/` | Utilitários, incluindo inicialização do Hibernate |
| `src/main/resources/` | Configuração do Hibernate e imagens da interface |
| `pom.xml` | Dependências e configuração Maven |

## Arquivos gerados

`mvn clean package` gera arquivos de compilação em `target/`. Os relatórios PDF são gravados no diretório de trabalho do aplicativo, normalmente a pasta do projeto ao executá-lo pela raiz. Esses arquivos podem conter dados do banco; revise-os antes de compartilhá-los ou adicioná-los ao Git.

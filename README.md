# EcoColeta — Sistema de gerenciamento de coleta de materiais recicláveis

Projeto Extra de Programação Orientada a Objetos. Aplicação de console que registra pontos de coleta e materiais recebidos, com consulta de endereço via CEP e relatório de peso por tipo.

Pacote raiz: `br.edu.poo.m0001`. Projeto individual, desenvolvido com auxílio de IA na geração e revisão do código; o estudante deve estudar, conferir, testar e realizar seus próprios commits.

## Requisitos

- JDK 17 ou superior, IntelliJ IDEA, Maven (integrado ao IntelliJ), MySQL 8, MySQL Workbench (opcional).
- Internet para baixar a dependência Maven e consultar ViaCEP.
- MySQL Connector/J 9.5.0 no pom.xml. HttpClient e parser XML nativos do Java 17; configuração `.env` lida com Properties do Java (formato chave=valor, sem aspas).

## Instalação e execução

1. Baixe ou clone o repositório e abra a pasta EcoColeta no IntelliJ IDEA.
2. Inicie o MySQL Server e abra o MySQL Workbench como root.
3. Abra o arquivo `banco.sql` e execute todo o script para criar o banco, as tabelas e o usuário de demonstração.
4. Copie o arquivo `.env.example` e renomeie a cópia para `.env`.
5. O arquivo contém uma configuração de demonstração pronta para testes locais. Caso o usuário já exista com outra senha, ajuste o `.env` conforme necessário.
6. Configure o JDK 17 ou superior e sincronize as dependências do Maven.
7. Abra `src/main/java/br/edu/poo/m0001/Main.java` e execute o método main.
8. Verifique a mensagem "MySQL conectado!" e utilize as opções do menu.

A conta de demonstração destina-se exclusivamente a testes locais com dados fictícios. Nunca publique o arquivo `.env` particular ou utilize a senha de demonstração em produção.

## Entidades e relacionamento

- `PontoColeta`: ID, nome, CEP, endereço, cidade e UF.
- `Material`: ID, nome, tipo, peso em kg, data de recebimento e ponto de coleta.
- Relação 1:N. A chave estrangeira `material.ponto_id` impede excluir um ponto que tenha materiais associados. Exclua ou transfira os materiais antes de excluir o ponto.

## Menu

1–4: CRUD de pontos. 5–8: CRUD de materiais. 9: ViaCEP. 10: materiais por ponto. 11–12: buscas por ID. 13: relatório de peso por tipo. 14: exportar backup serializado. 0: sair.

## Conceitos de POO e implementação

- Encapsulamento: campos privados e getters em `model`.
- Herança e abstração: `Entidade` e `BaseDAO` abstratas.
- Polimorfismo: `resumo()` sobrescrito e chamado através de `Entidade`.
- Interface e generics: `CrudDAO<T>` e `BaseDAO<T>`; coleções `List`, `Optional`, `EnumMap`.
- Enum: `TipoMaterial`. Construtores validam os dados. Tratamento de exceções e try-with-resources.
- JDBC, PreparedStatement, chaves primária/estrangeira; DAO separado da interface de console.
- API: GET em https://viacep.com.br/ws/01001000/xml/; valida CEP, analisa XML e oferece entrada manual se a consulta falhar. Documentação: https://viacep.com.br/.
- Serialização: opção 14 salva a lista de entidades em arquivo `.ser` na pasta backup. É uma exportação de objetos, não uma restauração automática do banco. A pasta fica fora do Git.

## Entrega

Confirme o enunciado completo e os assuntos dados em aula. O arquivo HTML consultado é um diff parcial. Teste localmente as opções, revise o código e mantenha commits próprios com mensagens verdadeiras. Publique o repositório público antes do prazo. Não publique `.env`, credenciais pessoais ou arquivos gerados. Não há Docker.

## Solução de problemas

- Access denied: conferir usuário/senha local e execução do SQL; não alterar a senha do root sem necessidade.
- Communications link failure: verificar serviço MySQL80 e porta 3306.
- No suitable driver: sincronizar o Maven e conferir mysql-connector-j.
- Banco/tabela inexistente: executar `banco.sql` por inteiro como root.
- Erro de .env: conferir se o diretório de trabalho é a raiz e se o arquivo existe.

## Validação do sistema

Os testes funcionais foram realizados em 05/12/2026
no IntelliJ IDEA, utilizando Java e MySQL.

Todas as 17 verificações funcionais documentadas
foram aprovadas, incluindo:

- CRUD de pontos de coleta e materiais recicláveis.
- Integração com a API ViaCEP.
- Consultas por ID.
- Relacionamento entre entidades.
- Integridade referencial.
- Relatório de peso por tipo de material.
- Exportação de backup serializado.

Os resultados detalhados estão disponíveis em
[Validação local](docs/VALIDACAO_LOCAL.md).
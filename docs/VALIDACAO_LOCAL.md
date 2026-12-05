# Validação local — EcoColeta

## Data dos testes
05/12/2026

## Ambiente de execução
- Sistema operacional: Windows 11.
- IDE: IntelliJ IDEA 2026.2.1.
- Java: JDK 26.0.2.1, compatibilidade Java 17.
- Banco de dados: MySQL Server 8.0.46.
- Gerenciamento de dependências: Maven.
- Integração externa: API ViaCEP.

## Validação inicial
- Compilação dos arquivos Java: aprovada.
- Execução de TesteLocal: 11 verificações aprovadas no ambiente de geração.

## Testes realizados no computador do estudante

| Funcionalidade | Resultado |
|---|---|
| Conexão Java com MySQL | Aprovado |
| Menu interativo | Aprovado |
| Cadastro de ponto de coleta | Aprovado |
| Listagem de pontos de coleta | Aprovado |
| Atualização de ponto de coleta | Aprovado |
| Exclusão de ponto de coleta | Aprovado |
| Cadastro de material reciclável | Aprovado |
| Listagem de materiais | Aprovado |
| Atualização de material | Aprovado |
| Exclusão de material | Aprovado |
| Consulta de CEP pela API ViaCEP | Aprovado |
| Listagem de materiais por ponto | Aprovado |
| Busca de ponto por ID | Aprovado |
| Busca de material por ID | Aprovado |
| Relatório de peso por tipo | Aprovado |
| Exportação de backup serializado | Aprovado |
| Integridade referencial | Aprovado |

## Resultados observados

- Cadastro do Ecoponto Central com ID 1.
- Cadastro de Garrafas PET com peso de 25,50 kg.
- Atualização do peso para 35,50 kg.
- Relatório de peso recalculado corretamente.
- Consulta de endereço pela API ViaCEP.
- Exportação de backup em arquivo .ser.
- Bloqueio da exclusão de ponto com material vinculado.
- Exclusão do material e posteriormente do ponto.

## Conclusão

As 17 verificações funcionais registradas nesta tabela foram aprovadas nos testes manuais realizados no IntelliJ.

O sistema apresentou integração funcional entre Java, MySQL e ViaCEP, com persistência dos dados e proteção da integridade referencial.

A restauração do backup não foi testada. A conformidade integral com o enunciado da atividade ainda deve ser conferida.
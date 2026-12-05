# Roteiro de testes — EcoColeta

Use dados fictícios. Os IDs são gerados pelo banco: anote os valores exibidos, sem presumir que serão 1.

| Opção | Entrada / ação | Resultado esperado |
|---|---|---|
| Início | Executar Main | MySQL conectado |
| 9 | CEP 01001000 | Praça da Sé, São Paulo/SP |
| 1 | Ponto Central; CEP 01001000; Praça da Sé, 100; Enter cidade e UF | Ponto cadastrado, anote ID P |
| 2 e 11 | Listar; buscar P | Ponto Central |
| 3 | P; Ponto Central Revisado; repetir CEP/endereço | Operação realizada |
| 5 | Garrafas PET; PLASTICO; 2.5; Enter para hoje; P | Material registrado, anote ID M |
| 6 e 12 | Listar; buscar M | Material de 2.500 kg vinculado a P |
| 7 | M; Garrafas PET; PLASTICO; 3.25; Enter; P | Operação realizada |
| 10 | P | Material do ponto |
| 13 | Sem entrada | PLASTICO: 3.250 kg (em banco inicialmente vazio) |
| 14 | Sem entrada | Arquivo .ser criado em backup/ |
| 4 | P, s | Exclusão impedida por vínculo |
| 8 | M, s | Material excluído |
| 4 | P, s | Ponto excluído |
| 2 e 6 | Listar | Sem registros de teste |
| 9 | CEP 123 | Validação rejeita |
| 0 | Sair | Encerramento normal |

Registre os resultados que efetivamente observar. Testes offline não substituem os testes com MySQL e internet.

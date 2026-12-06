# Controle de Gastos — Trabalho Prático de Orientação a Objetos

Aplicação de console em Java para controle financeiro pessoal: registra receitas e
despesas, classifica cada uma em um plano de contas, mantém o saldo sempre atualizado
(sem nunca ficar negativo) e imprime o extrato.

## Integrantes

| Nome | Matrícula | Parte |
|------|-----------|-------|
| Nicole Pratis Meirelles | 252004174 | — Modelo do domínio |
| Cecília Muniz dos Santos| 252014199 | — Exceções e utilitários |
| João Vitor Barbosa Pereira | 252014330 | — Conta e regras de saldo |
| Jennifer Rufino Ricarte | 252014706 | — Aplicação, testes e documentação |

## Requisitos do Trabalho Prático

- JDK 17 ou superior (`java -version` e `javac -version` para conferir).
- Nenhuma biblioteca externa: só a biblioteca padrão do Java.

## Estrutura

```
src/
└── controlegastos/
    ├── app/        Main: roteiro de demonstração (seções 4.1 a 4.3 do enunciado)
    ├── modelo/     Transacao, Receita, Despesa, Categoria, TipoTransacao,
    │               Titular, Conta, Repositorio<T>, interface Imprimivel
    ├── excecoes/   ControleGastosException e as quatro exceções filhas
    └── servico/    FormatadorFinanceiro (formatação de valores e datas)
```

## Como compilar e executar

Os comandos abaixo são executados na pasta raiz do projeto (a que contém `src/`).

### Linux e macOS

```bash
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -Dfile.encoding=UTF-8 -cp out controlegastos.app.Main
```

### Windows (Prompt de Comando)

```bat
chcp 65001
dir /s /b src\*.java > fontes.txt
javac -encoding UTF-8 -d out @fontes.txt
java -Dfile.encoding=UTF-8 -cp out controlegastos.app.Main
```

### Windows (PowerShell)

```powershell
chcp 65001
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -Dfile.encoding=UTF-8 -cp out controlegastos.app.Main
```

O `-encoding UTF-8` evita erro de compilação ou texto corrompido nos acentos dos
arquivos-fonte, e o `chcp 65001` faz o terminal do Windows mostrar os acentos
corretamente.

## O que o programa mostra

O `Main` executa o roteiro de demonstração do enunciado:

1. **4.1** — insere as cinco transações de Maria Souza e imprime o extrato (saldo R$ 3.349,60);
2. **4.2** — atualiza a transação 3 para R$ 700,00, remove a transação 4 e imprime o extrato (saldo R$ 2.499,60);
3. **4.3** — tenta as sete operações inválidas (E1 a E7); cada exceção é capturada, a mensagem é exibida e o programa continua;
4. confere o saldo final com o esperado (R$ 2.499,60);
5. **bônus** — extratos filtrados por categoria e por período.

## Decisões de projeto (resumo)

- Valores monetários em `BigDecimal`, para evitar erros de arredondamento do `double`.
- A conta é atômica: toda operação valida e calcula o novo saldo antes de alterar
  qualquer coisa; se uma exceção é lançada, saldo e transações ficam como estavam.
- Ordem de validação do enunciado: nome e descrição → categoria → valor → saldo.

Os detalhes, o mapa de conceitos e o roteiro de testes estão no relatório.


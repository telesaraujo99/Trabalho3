# trabalho-2

**Trabalho de implementação 01 – Programação Orientada a Objetos**
Análise e Desenvolvimento de Sistemas – IFTO


## 1) Diagrama de classes UML

```mermaid
classDiagram
    direction LR

    class Condominio {
        -String nome
        -List~Imovel~ imoveis
        +Condominio(nome: String)
        +adicionarImovel(imovel: Imovel) void
        +buscarImovel(codigoRegistro: int) Imovel
        +getNome() String
        +getImoveis() List~Imovel~
    }

    class Imovel {
        +int MAXIMO_CONTAS = 12$
        -int codigoRegistro
        -List~ContaEnergia~ contas
        +Imovel(codigoRegistro: int)
        +adicionarConta(conta: ContaEnergia) void
        +calcularMediaContas() double
        +buscarContaMaisCara() ContaEnergia
        +calcularValorContaMaisCara() double
        +listarContasAcimaDaMedia() List~ContaEnergia~
        +gerarRelatorioContasAcimaDaMedia() String
        +gerarRelatorioAnual() String
        +getCodigoRegistro() int
        +getContas() List~ContaEnergia~
    }

    class ContaEnergia {
        +double TARIFA_KWH = 0.92$
        +double TAXA_ILUMINACAO = 0.025$
        +double TAXA_ICMS = 0.22$
        +int LIMITE_ISENCAO_KWH = 90$
        -String mesReferencia
        -int leituraAnterior
        -int leituraAtual
        +ContaEnergia(mesReferencia: String, leituraAnterior: int, leituraAtual: int)
        +calcularConsumo() int
        +calcularValorConsumo() double
        +isIsenta() boolean
        +calcularIluminacaoPublica() double
        +calcularIcms() double
        +calcularValorTotal() double
        +isMaisCaraQue(outra: ContaEnergia) boolean
        +maisCara(a: ContaEnergia, b: ContaEnergia)$ ContaEnergia
        +compareTo(outra: ContaEnergia) int
        +gerarResumo() String
        +getMesReferencia() String
        +getLeituraAnterior() int
        +getLeituraAtual() int
    }

    class Comparable~T~ {
        <<interface>>
        +compareTo(o: T) int
    }

    class Moeda {
        <<utility>>
        +formatar(valor: double)$ String
    }

    class App {
        +main(args: String[])$ void
    }

    Condominio "1" o-- "0..*" Imovel : possui
    Imovel "1" *-- "0..12" ContaEnergia : armazena
    ContaEnergia ..|> Comparable : implements
    ContaEnergia ..> Moeda : usa
    Imovel ..> Moeda : usa
    App ..> Condominio : cria
    App ..> Imovel : cria
    App ..> ContaEnergia : cria
```


## 2) Métodos pedidos

| Item | Método | Arquivo |
|---|---|---|
| a) valor a pagar de uma conta | `ContaEnergia.calcularValorTotal()` | [`src/ContaEnergia.java`](src/ContaEnergia.java) |
| b) relatório das contas acima da média | `Imovel.gerarRelatorioContasAcimaDaMedia()` | [`src/Imovel.java`](src/Imovel.java) |
| c) relatório das contas dos últimos 12 meses | `Imovel.gerarRelatorioAnual()` | [`src/Imovel.java`](src/Imovel.java) |
| d) classe App com o cadastro simulado | `App.main()` | [`src/App.java`](src/App.java) |

Também estão implementados: valor médio das contas (`calcularMediaContas()`), conta mais cara
(`buscarContaMaisCara()` / `calcularValorContaMaisCara()`) e comparação entre duas contas
(`isMaisCaraQue()`, `maisCara()`, `compareTo()`).

A `App` cadastra dois imóveis (101 e 102) com 12 meses de leituras cada e mostra:
o resumo anual, a média, a conta mais cara, as contas acima da média, o detalhamento
do cálculo de uma conta, a comparação entre duas contas, o descarte da conta mais antiga
ao adicionar o 13º mês e a validação de leituras inválidas.

### Trecho da saída

```
=== Resumo anual - Imóvel 101 ===
Mês: 01/2026 | Consumo:  150 KWh | Valor: R$ 172,57
Mês: 02/2026 | Consumo:  140 KWh | Valor: R$ 161,06
...
Mês: 12/2026 | Consumo:  150 KWh | Valor: R$ 172,57
--------------------------------------------------
Consumo total: 1580 KWh
Valor total:   R$ 1.780,85
Valor médio:   R$ 148,40
Conta mais cara: Mês: 11/2026 | Consumo:  170 KWh | Valor: R$ 195,58

=== Contas acima da média - Imóvel 101 ===
Média do período: R$ 148,40
Mês: 01/2026 | Consumo:  150 KWh | Valor: R$ 172,57
...
```

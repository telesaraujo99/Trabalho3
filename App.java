public class App {
    private static final String[] MESES = {
        "01/2026", "02/2026", "03/2026", "04/2026", "05/2026", "06/2026",
        "07/2026", "08/2026", "09/2026", "10/2026", "11/2026", "12/2026"
    };

    public static void main(String[] args) {
        Condominio condominio = new Condominio("Residencial Palmas");

        Imovel imovel101 = criarImovel(101, new int[] {
            1000, 1150, 1290, 1440, 1520, 1600, 1710, 1840, 1960, 2100, 2260, 2430, 2580
        });
        Imovel imovel102 = criarImovel(102, new int[] {
            500, 560, 640, 710, 790, 850, 930, 1000, 1080, 1150, 1230, 1300, 1380
        });

        condominio.adicionarImovel(imovel101);
        condominio.adicionarImovel(imovel102);

        System.out.println("Condomínio: " + condominio.getNome());
        System.out.println();

        for (Imovel imovel : condominio.getImoveis()) {
            System.out.println(imovel.gerarRelatorioAnual());
            System.out.println("Valor médio das contas: " + Moeda.formatar(imovel.calcularMediaContas()));
            System.out.println("Conta mais cara: " + Moeda.formatar(imovel.calcularValorContaMaisCara()));
            System.out.println();
            System.out.println(imovel.gerarRelatorioContasAcimaDaMedia());
        }

        demonstrarCalculoDeUmaConta();
        demonstrarComparacao(imovel101);
        demonstrarHistoricoDe12Meses(imovel101);
        demonstrarValidacao();
    }

    private static Imovel criarImovel(int codigo, int[] leituras) {
        Imovel imovel = new Imovel(codigo);
        for (int i = 1; i < leituras.length; i++) {
            imovel.adicionarConta(new ContaEnergia(MESES[i - 1], leituras[i - 1], leituras[i]));
        }
        return imovel;
    }

    private static void demonstrarCalculoDeUmaConta() {
        System.out.println("=== Detalhamento do cálculo de uma conta ===");
        ContaEnergia conta = new ContaEnergia("12/2026", 2430, 2580);
        System.out.println("Consumo:             " + conta.calcularConsumo() + " KWh");
        System.out.println("Valor do consumo:    " + Moeda.formatar(conta.calcularValorConsumo()));
        System.out.println("Iluminação pública:  " + Moeda.formatar(conta.calcularIluminacaoPublica()));
        System.out.println("ICMS:                " + Moeda.formatar(conta.calcularIcms()));
        System.out.println("Valor a pagar:       " + Moeda.formatar(conta.calcularValorTotal()));

        ContaEnergia isenta = new ContaEnergia("12/2026", 1300, 1380);
        System.out.println("Conta com " + isenta.calcularConsumo() + " KWh (isenta): "
                + Moeda.formatar(isenta.calcularValorTotal()));
        System.out.println();
    }

    private static void demonstrarComparacao(Imovel imovel) {
        System.out.println("=== Comparação entre duas contas ===");
        ContaEnergia janeiro = imovel.getContas().get(0);
        ContaEnergia abril = imovel.getContas().get(3);
        System.out.println(janeiro);
        System.out.println(abril);
        System.out.println("Mais cara: " + ContaEnergia.maisCara(janeiro, abril).getMesReferencia());
        System.out.println();
    }

    private static void demonstrarHistoricoDe12Meses(Imovel imovel) {
        System.out.println("=== Nova conta: o imóvel mantém só os 12 últimos meses ===");
        imovel.adicionarConta(new ContaEnergia("01/2027", 2580, 2700));
        System.out.println("Quantidade de contas: " + imovel.getContas().size());
        System.out.println("Conta mais antiga agora: " + imovel.getContas().get(0).getMesReferencia());
        System.out.println();
    }

    private static void demonstrarValidacao() {
        System.out.println("=== Validação de leituras ===");
        try {
            new ContaEnergia("02/2027", 2700, 2650);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}

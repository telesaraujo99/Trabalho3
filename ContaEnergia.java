public class ContaEnergia implements Comparable<ContaEnergia> {
    public static final double TARIFA_KWH = 0.92;
    public static final double TAXA_ILUMINACAO = 0.025;
    public static final double TAXA_ICMS = 0.22;
    public static final int LIMITE_ISENCAO_KWH = 90;

    private String mesReferencia;
    private int leituraAnterior;
    private int leituraAtual;

    public ContaEnergia(String mesReferencia, int leituraAnterior, int leituraAtual) {
        if (leituraAnterior < 0) {
            throw new IllegalArgumentException("A leitura anterior não pode ser negativa.");
        }
        if (leituraAtual < leituraAnterior) {
            throw new IllegalArgumentException(
                    "A leitura do mês atual (" + leituraAtual
                    + ") não pode ser inferior à leitura do mês anterior (" + leituraAnterior + ").");
        }
        this.mesReferencia = mesReferencia;
        this.leituraAnterior = leituraAnterior;
        this.leituraAtual = leituraAtual;
    }

    public int calcularConsumo() {
        return leituraAtual - leituraAnterior;
    }

    public double calcularValorConsumo() {
        return calcularConsumo() * TARIFA_KWH;
    }

    public boolean isIsenta() {
        return calcularConsumo() < LIMITE_ISENCAO_KWH;
    }

    public double calcularIluminacaoPublica() {
        if (isIsenta()) {
            return 0;
        }
        return calcularValorConsumo() * TAXA_ILUMINACAO;
    }

    public double calcularIcms() {
        if (isIsenta()) {
            return 0;
        }
        return (calcularValorConsumo() + calcularIluminacaoPublica()) * TAXA_ICMS;
    }

    public double calcularValorTotal() {
        return calcularValorConsumo() + calcularIluminacaoPublica() + calcularIcms();
    }

    public boolean isMaisCaraQue(ContaEnergia outra) {
        return this.compareTo(outra) > 0;
    }

    public static ContaEnergia maisCara(ContaEnergia a, ContaEnergia b) {
        return a.compareTo(b) >= 0 ? a : b;
    }

    @Override
    public int compareTo(ContaEnergia outra) {
        return Double.compare(this.calcularValorTotal(), outra.calcularValorTotal());
    }

    public String gerarResumo() {
        return String.format("Mês: %s | Consumo: %4d KWh | Valor: %s",
                mesReferencia, calcularConsumo(), Moeda.formatar(calcularValorTotal()));
    }

    @Override
    public String toString() {
        return gerarResumo();
    }

    public String getMesReferencia() {
        return mesReferencia;
    }

    public int getLeituraAnterior() {
        return leituraAnterior;
    }

    public int getLeituraAtual() {
        return leituraAtual;
    }
}

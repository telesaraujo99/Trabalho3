import java.util.ArrayList;
import java.util.List;

public class Imovel {
    public static final int MAXIMO_CONTAS = 12;

    private int codigoRegistro;
    private List<ContaEnergia> contas;

    public Imovel(int codigoRegistro) {
        this.codigoRegistro = codigoRegistro;
        this.contas = new ArrayList<>();
    }

    public void adicionarConta(ContaEnergia conta) {
        if (conta == null) {
            throw new IllegalArgumentException("A conta não pode ser nula.");
        }
        if (contas.size() == MAXIMO_CONTAS) {
            contas.remove(0);
        }
        contas.add(conta);
    }

    public double calcularMediaContas() {
        if (contas.isEmpty()) {
            return 0;
        }
        double soma = 0;
        for (ContaEnergia conta : contas) {
            soma += conta.calcularValorTotal();
        }
        return soma / contas.size();
    }

    public ContaEnergia buscarContaMaisCara() {
        ContaEnergia maisCara = null;
        for (ContaEnergia conta : contas) {
            if (maisCara == null || conta.isMaisCaraQue(maisCara)) {
                maisCara = conta;
            }
        }
        return maisCara;
    }

    public double calcularValorContaMaisCara() {
        ContaEnergia maisCara = buscarContaMaisCara();
        return maisCara == null ? 0 : maisCara.calcularValorTotal();
    }

    public List<ContaEnergia> listarContasAcimaDaMedia() {
        double media = calcularMediaContas();
        List<ContaEnergia> acimaDaMedia = new ArrayList<>();
        for (ContaEnergia conta : contas) {
            if (conta.calcularValorTotal() > media) {
                acimaDaMedia.add(conta);
            }
        }
        return acimaDaMedia;
    }

    public String gerarRelatorioContasAcimaDaMedia() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Contas acima da média - Imóvel ").append(codigoRegistro).append(" ===\n");
        sb.append("Média do período: ").append(Moeda.formatar(calcularMediaContas())).append('\n');

        List<ContaEnergia> acimaDaMedia = listarContasAcimaDaMedia();
        if (acimaDaMedia.isEmpty()) {
            sb.append("Nenhuma conta acima da média.\n");
        } else {
            for (ContaEnergia conta : acimaDaMedia) {
                sb.append(conta.gerarResumo()).append('\n');
            }
        }
        return sb.toString();
    }

    public String gerarRelatorioAnual() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== Resumo anual - Imóvel ").append(codigoRegistro).append(" ===\n");

        if (contas.isEmpty()) {
            sb.append("Nenhuma conta cadastrada.\n");
            return sb.toString();
        }

        int consumoTotal = 0;
        double valorTotal = 0;
        for (ContaEnergia conta : contas) {
            sb.append(conta.gerarResumo()).append('\n');
            consumoTotal += conta.calcularConsumo();
            valorTotal += conta.calcularValorTotal();
        }
        sb.append("--------------------------------------------------\n");
        sb.append("Consumo total: ").append(consumoTotal).append(" KWh\n");
        sb.append("Valor total:   ").append(Moeda.formatar(valorTotal)).append('\n');
        sb.append("Valor médio:   ").append(Moeda.formatar(calcularMediaContas())).append('\n');
        sb.append("Conta mais cara: ").append(buscarContaMaisCara().gerarResumo()).append('\n');
        return sb.toString();
    }

    public int getCodigoRegistro() {
        return codigoRegistro;
    }

    public List<ContaEnergia> getContas() {
        return new ArrayList<>(contas);
    }
}

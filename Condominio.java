import java.util.ArrayList;
import java.util.List;

public class Condominio {
    private String nome;
    private List<Imovel> imoveis;

    public Condominio(String nome) {
        this.nome = nome;
        this.imoveis = new ArrayList<>();
    }

    public void adicionarImovel(Imovel imovel) {
        if (buscarImovel(imovel.getCodigoRegistro()) != null) {
            throw new IllegalArgumentException(
                    "Já existe um imóvel com o código " + imovel.getCodigoRegistro() + ".");
        }
        imoveis.add(imovel);
    }

    public Imovel buscarImovel(int codigoRegistro) {
        for (Imovel imovel : imoveis) {
            if (imovel.getCodigoRegistro() == codigoRegistro) {
                return imovel;
            }
        }
        return null;
    }

    public String getNome() {
        return nome;
    }

    public List<Imovel> getImoveis() {
        return new ArrayList<>(imoveis);
    }
}

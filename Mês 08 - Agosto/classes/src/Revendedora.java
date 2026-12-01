import java.util.ArrayList;

public class Revendedora {

    private ArrayList<Carro> carros;

    public Revendedora() {
        carros = new ArrayList<>();
    }

    public void adicionarCarro(Carro carro) {
        if (carro == null) {
            throw new IllegalArgumentException("Carro inválido!");
        }

        carros.add(carro);
    }

    public Carro buscarPorPlaca(String placa) {

        for (Carro carro : carros) {
            if (carro.getPlaca().equalsIgnoreCase(placa)) {
                return carro;
            }
        } return null;
    }

    public Carro buscarMaisCaroPorAno(int ano) {

        Carro maisCaro = null;

        for (Carro carro : carros) {
            if (carro.getAno() == ano) {
                if (maisCaro == null || carro.getPreco() > maisCaro.getPreco()) {

                    maisCaro = carro;
                }
            }
        }return maisCaro;
    }

    public ArrayList<Carro> buscarPorMarcaEPreco(
            String marca, double valorX, double valorY) {

        if (marca == null || marca.isBlank()) {
            throw new IllegalArgumentException("Marca inválida!");
        }

        if (valorX < 0 || valorY < valorX) {
            throw new IllegalArgumentException("Intervalo de preço inválido!");
        }

        ArrayList<Carro> encontrados = new ArrayList<>();

        for (Carro carro : carros) {

            if (carro.getMarca().equalsIgnoreCase(marca) &&
                    carro.getPreco() >= valorX &&
                    carro.getPreco() <= valorY) {

                encontrados.add(carro);
            }
        }

        return encontrados;
    }
}

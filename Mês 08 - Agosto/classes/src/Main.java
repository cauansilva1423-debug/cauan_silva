import java.time.LocalDate;
import java.util.ArrayList;

public class Main  {

    public static void main(String[] args) {

        Revendedora revendedora = new Revendedora();

            Carro c1 = new Carro("Volkswagen", "Gol", "FTX2A45", 2010, 21000, LocalDate.of(2025, 3, 14));
            Carro c2 = new Carro("Chevrolet", "Onix", "JKM9B12", 2015, 38000, LocalDate.of(2025, 11, 29));
            Carro c3 = new Carro("Honda", "Civic", "LPR4C67", 2010, 34000, LocalDate.of(2024, 6, 7));
            Carro c4 = new Carro("Chevrolet", "Cruze", "QWE7D89", 2019, 79000, LocalDate.of(2026, 1, 18));
            Carro c5 = new Carro("Volkswagen", "Polo", "ZTR1F23", 2019, 58000, LocalDate.of(2025, 8, 25));

            revendedora.adicionarCarro(c1);
            revendedora.adicionarCarro(c2);
            revendedora.adicionarCarro(c3);
            revendedora.adicionarCarro(c4);
            revendedora.adicionarCarro(c5);

            Carro encontrado = revendedora.buscarPorPlaca("JKM9B12");

            if (encontrado != null) {
                System.out.println(encontrado + "\n");
            } else {
                System.out.println("Carro não encontrado!");
            }

            Carro caro = revendedora.buscarMaisCaroPorAno(2019);

            if (caro != null) {
                System.out.println(caro);
            } else {
                System.out.println(" Nenhum carro encontrado!");
            }

            ArrayList<Carro> lista = revendedora.buscarPorMarcaEPreco("Volkswagen", 20000, 60000);

            for (Carro carro : lista) {
                System.out.println("\n" + carro);
            }

            double novoPreco = c1.calcularDepreciacao(2030);

            System.out.printf("Preço depreciado do Gol em 2030: R$ %.2f%n", novoPreco);

    }
}
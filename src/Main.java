public class Main {
    public static void main(String[] args) {

        /*
        Fatura dezembro = new Fatura();
        dezembro.numero = "56530205303";
        dezembro.descricao = "Está é a fatura de dezembro";
        dezembro.quantidade = 50;
        dezembro.precoPorItem = 2.50;
       */

        Fatura novembro = new Fatura(
                "52512513",
                "Está é a fatura de novembro",
                50,
                2.1
        );
        System.out.println("Quantidade: " + novembro.quantidade);

        System.out.println("--- Dados da Fatura ---");
        System.out.println("Descrição: " + novembro.getDescricao());
        System.out.println("Quantidade: " + novembro.getQuantidade());
        System.out.println("Preço Unitário: R$ " + novembro.getPrecoPorItem());
        System.out.println("Total da Fatura: R$ " + novembro.getTotalFatura());


        Fatura erro = new Fatura("000", "Item Inválido", -10, -5.0);
        System.out.println("\n--- Teste de Negativo ---");
        System.out.println("Qtd ajustada: " + erro.getQuantidade());
        System.out.println("Total ajustado: R$ " + erro.getTotalFatura());

    }
}


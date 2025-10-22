package br.fastfood.facade;
 
import br.fastfood.model.*;
 
/**
* Classe Facade que simplifica o processo de criação e exibição de combos.
* Esconde a complexidade de criação dos itens individuais.
*/
public class ComboFacade {
 
    private Combo combo;
 
    /**
     * Cria um combo baseado no código fornecido.
     *
     * @param codigo número do combo (1, 2 ou 3)
     */
    public void criarCombo(int codigo) {
        switch (codigo) {
            case 1:
                combo = new Combo(
                        new Burger("Big Cheddar", 18.00),
                        new Bebida("Coca-Cola", 8.00),
                        new Sobremesa("Sundae", 9.90)
                );
                break;
            case 2:
                combo = new Combo(
                        new Burger("Mega Bacon", 16.00),
                        new Bebida("Guaraná", 7.50),
                        new Sobremesa("Torta de Maçã", 9.00)
                );
                break;
            case 3:
                combo = new Combo(
                        new Burger("Mini Burger", 12.00),
                        new Bebida("Suco Laranja", 6.00),
                        new Sobremesa("Sorvete", 4.90)
                );
                break;
            default:
                System.out.println("Código de combo inválido!");
                combo = null;
        }
    }
 
    /**
     * Exibe todos os itens do combo atual.
     */
    public void exibirItens() {
        if (combo == null) {
            System.out.println("Nenhum combo criado ainda!");
            return;
        }
 
        System.out.println("\n=== Detalhes do Pedido ===");
        exibirItem("Burger", combo.getBurger());
        exibirItem("Bebida", combo.getBebida());
        exibirItem("Sobremesa", combo.getSobremesa());
        System.out.printf("TOTAL     : R$ %.2f%n", combo.getPrecoTotal());
        System.out.println("==============================");
    }
 
    /**
     * Exibe um item formatado com nome e preço.
     *
     * @param tipo tipo do item (Burger, Bebida, Sobremesa)
     * @param item objeto que implementa ItemCombo
     */
    private void exibirItem(String tipo, ItemCombo item) {
        System.out.printf("%-10s: %-20s R$ %.2f%n", tipo, item.getNome(), item.getPreco());
    }
 
    /**
     * Retorna o preço total do combo atual.
     * @return preço total ou 0.0 se nenhum combo foi criado
     */
    public double getPrecoTotal() {
        if (combo == null) return 0.0;
        return combo.getPrecoTotal();
    }
}
package br.fastfood.facade;

import br.fastfood.model.*;

/**
 * Facade (Fachada) que simplifica a criação e manipulação de combos.
 * O cliente interage com esta classe em vez de criar cada item individualmente.
 */
public class ComboFacade {
    private Combo combo;

    /**
     * Cria um combo baseado no código fornecido.
     */
    public void criarCombo(int codigo) {
        switch (codigo) {
            case 1:
                // Criar Combo Master: Big Cheddar (R$ 18.00) + Coca-Cola (R$ 8.00) + Sundae (R$ 9.90)
                this.combo = new Combo(
                    new Burger("Big Cheddar", 18.00),
                    new Bebida("Coca-Cola", 8.00),
                    new Sobremesa("Sundae", 9.90)
                );
                break;
            case 2:
                // Criar Super Combo: Mega Bacon (R$ 16.00) + Guaraná (R$ 7.50) + Torta de Maçã (R$ 9.00)
                this.combo = new Combo(
                    new Burger("Mega Bacon", 16.00),
                    new Bebida("Guaraná", 7.50),
                    new Sobremesa("Torta de Maçã", 9.00)
                );
                break;
            case 3:
                // Criar Combo Kids: Mini Burger (R$ 12.00) + Suco Laranja (R$ 6.00) + Sorvete (R$ 4.90)
                this.combo = new Combo(
                    new Burger("Mini Burger", 12.00),
                    new Bebida("Suco Laranja", 6.00),
                    new Sobremesa("Sorvete", 4.90)
                );
                break;
            default:
                System.out.println("Código de combo inválido!");
                this.combo = null; // Garante que não haja um combo antigo selecionado
                break;
        }
    }

    /**
     * Exibe todos os itens do combo criado.
     */
    public void exibirItens() {
        if (combo == null) {
            // A mensagem de erro já é tratada em criarCombo e na Main, mas mantemos a verificação por segurança.
            return;
        }

        System.out.println("\n=== Detalhes do Pedido ===");
        System.out.println(combo.getBurger());
        System.out.println(combo.getBebida());
        System.out.println(combo.getSobremesa());
        System.out.println("==========================");
    }

    /**
     * Retorna o preço total do combo.     
     */
    public double getPrecoTotal() {
        if (this.combo != null) {
            return combo.getPrecoTotal();
        }
        return 0.0;
    }
}
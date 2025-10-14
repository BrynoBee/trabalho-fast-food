package br.fastfood.model;

/**
 * Agrega os três itens que formam um combo:
 * um sanduíche, uma bebida e uma sobremesa.
 */
public class Combo {
    private ItemCombo burger;
    private ItemCombo bebida;
    private ItemCombo sobremesa;

    public Combo(ItemCombo burger, ItemCombo bebida, ItemCombo sobremesa) {
        this.burger = burger;
        this.bebida = bebida;
        this.sobremesa = sobremesa;
    }

    public ItemCombo getBurger() {
        return burger;
    }

    public ItemCombo getBebida() {
        return bebida;
    }

    public ItemCombo getSobremesa() {
        return sobremesa;
    }

    /**
     * Calcula e retorna o preço total do combo somando os preços dos três itens.
     * @return A soma dos preços do burger, bebida e sobremesa.
     */
    public double getPrecoTotal() {
        return burger.getPreco() + bebida.getPreco() + sobremesa.getPreco();
    }
}

package br.fastfood.model;

/**
 * Interface que define o contrato para itens que podem compor um combo.
 * Garante que todos os itens tenham um nome e um preço.
 */
public interface ItemCombo {
    /**
     * Retorna o nome do item.
     * @return O nome do item.
     */
    String getNome();

    /**
     * Retorna o preço do item.
     * @return O preço do item.
     */
    double getPreco();
}

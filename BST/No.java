package BST;
/**
 * No.java
 * Representa UM nó (caixinha) da Árvore Binária de Busca.
 * Cada nó guarda um valor e aponta para no máximo dois filhos.
 */
public class No {
    int valor;      // o número guardado neste nó
    No esquerdo;    // filho da esquerda (só recebe valores MENORES)
    No direito;     // filho da direita  (só recebe valores MAIORES)

    // Todo nó novo nasce como folha: sem filhos (null = "não tem ninguém aqui")
    public No(int valor) {
        this.valor = valor;
        this.esquerdo = null;
        this.direito = null;
    }
}

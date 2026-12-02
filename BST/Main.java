package BST;
/**
 * Main.java
 * Demonstração da Árvore Binária de Busca (Estruturas de Dados 2 - UNIPÊ).
 * Valores base: 50, 30, 70, 20, 40, 60, 80
 */
public class Main {

    // Monta sempre a mesma árvore inicial (usada para "restaurar" entre os testes)
    private static ArvoreBST criarArvoreInicial() {
        ArvoreBST arvore = new ArvoreBST();
        int[] valores = {50, 30, 70, 20, 40, 60, 80};
        for (int v : valores) {
            arvore.inserir(v);
        }
        return arvore;
    }

    private static void titulo(String texto) {
        System.out.println();
        System.out.println("=== " + texto + " ===");
    }

    public static void main(String[] args) {

        // 1) CONSTRUÇÃO
        titulo("1) Construindo a árvore com 50, 30, 70, 20, 40, 60, 80");
        ArvoreBST arvore = criarArvoreInicial();
        arvore.exibir();
        System.out.println("Altura: " + arvore.altura() + " níveis");

        // 2) PERCURSOS
        titulo("2) Percursos");
        arvore.preOrdem();
        arvore.emOrdem();
        arvore.posOrdem();

        // 3) INSERÇÃO
        titulo("3) Inserindo o valor 65");
        arvore.setMostrarPassos(true);
        arvore.inserir(65);
        arvore.setMostrarPassos(false);
        arvore.exibir();

        titulo("3.1) Tentando inserir 40 (já existe)");
        arvore.setMostrarPassos(true);
        arvore.inserir(40);
        arvore.setMostrarPassos(false);

        // 4) BUSCA
        titulo("4) Buscas");
        arvore.setMostrarPassos(true);
        System.out.println("Buscando 60:");
        System.out.println("   Resultado: " + (arvore.buscar(60) ? "ENCONTRADO" : "NÃO ENCONTRADO"));
        System.out.println("Buscando 99:");
        System.out.println("   Resultado: " + (arvore.buscar(99) ? "ENCONTRADO" : "NÃO ENCONTRADO"));
        arvore.setMostrarPassos(false);

        // 5) REMOÇÕES (cada caso em uma árvore restaurada)
        titulo("5.1) Remoção CASO 1 - folha (remove 20)");
        arvore = criarArvoreInicial();
        arvore.setMostrarPassos(true);
        arvore.remover(20);
        arvore.setMostrarPassos(false);
        arvore.exibir();

        titulo("5.2) Remoção CASO 2 - um filho (insere 65 e remove 60)");
        arvore = criarArvoreInicial();
        arvore.inserir(65);                    // agora 60 tem só o filho direito 65
        System.out.println("Árvore antes:");
        arvore.exibir();
        arvore.setMostrarPassos(true);
        arvore.remover(60);
        arvore.setMostrarPassos(false);
        System.out.println("Árvore depois:");
        arvore.exibir();

        titulo("5.3) Remoção CASO 3 - dois filhos (remove a raiz 50)");
        arvore = criarArvoreInicial();
        arvore.setMostrarPassos(true);
        arvore.remover(50);
        arvore.setMostrarPassos(false);
        arvore.exibir();
        arvore.emOrdem();                      // continua ordenado!

        titulo("5.4) Remover valor inexistente (99)");
        arvore.setMostrarPassos(true);
        arvore.remover(99);
        arvore.setMostrarPassos(false);

        // 6) ÁRVORE VAZIA
        titulo("6) Árvore vazia");
        ArvoreBST vazia = new ArvoreBST();
        vazia.setMostrarPassos(true);
        vazia.exibir();
        System.out.println("Buscando 10 na árvore vazia:");
        vazia.buscar(10);
        vazia.remover(10);
        vazia.setMostrarPassos(false);
        vazia.emOrdem();

        // 7) CASO DEGENERADO
        titulo("7) Degenerada: inserindo 10, 20, 30, 40, 50 em ordem");
        ArvoreBST lista = new ArvoreBST();
        for (int v = 10; v <= 50; v += 10) {
            lista.inserir(v);
        }
        lista.exibir();
        System.out.println("Altura: " + lista.altura() + " níveis (5 valores, 5 níveis = parece lista!)");
        System.out.println("Comparação: a árvore balanceada de 7 valores tem altura "
                + criarArvoreInicial().altura());
    }
}

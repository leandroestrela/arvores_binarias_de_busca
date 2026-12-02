package BST;
/**
 * ArvoreBST.java
 * Árvore Binária de Busca (Binary Search Tree) para números inteiros.
 *
 * REGRA DE OURO (vale para TODO nó, recursivamente):
 *   - tudo na subárvore ESQUERDA é MENOR que o nó;
 *   - tudo na subárvore DIREITA  é MAIOR que o nó.
 * Neste código NÃO aceitamos valores repetidos.
 */
public class ArvoreBST {

    private No raiz;                       // ponto de entrada da árvore (null = árvore vazia)
    private boolean mostrarPassos = false; // se true, imprime o "raciocínio" de cada operação

    public void setMostrarPassos(boolean mostrar) {
        this.mostrarPassos = mostrar;
    }

    // Imprime uma mensagem de acompanhamento somente se mostrarPassos estiver ligado
    private void passo(String mensagem) {
        if (mostrarPassos) {
            System.out.println("   " + mensagem);
        }
    }

    public boolean estaVazia() {
        return raiz == null;
    }

    // ------------------------------------------------------------------
    // BUSCA: a cada nó, compara e descarta METADE do caminho (menor -> esquerda, maior -> direita)
    // ------------------------------------------------------------------
    public boolean buscar(int valor) {
        No atual = raiz;
        while (atual != null) {
            if (valor == atual.valor) {
                passo("Comparando " + valor + " com " + atual.valor + " -> ACHEI!");
                return true;
            } else if (valor < atual.valor) {
                passo("Comparando " + valor + " com " + atual.valor + " -> menor, vai para a ESQUERDA");
                atual = atual.esquerdo;
            } else {
                passo("Comparando " + valor + " com " + atual.valor + " -> maior, vai para a DIREITA");
                atual = atual.direito;
            }
        }
        passo("Chegou em null (posição vazia) -> o valor " + valor + " NÃO está na árvore");
        return false;
    }

    // Versão silenciosa da busca, usada internamente para validar inserção/remoção
    private boolean contem(int valor) {
        No atual = raiz;
        while (atual != null) {
            if (valor == atual.valor) return true;
            atual = (valor < atual.valor) ? atual.esquerdo : atual.direito;
        }
        return false;
    }

    // ------------------------------------------------------------------
    // INSERÇÃO: faz o mesmo caminho da busca; onde encontrar null, cria o nó
    // ------------------------------------------------------------------
    public boolean inserir(int valor) {
        if (contem(valor)) {
            passo("O valor " + valor + " já existe. Inserção ignorada (sem duplicatas).");
            return false;
        }
        raiz = inserirRec(raiz, valor);
        return true;
    }

    // Recebe o nó atual e devolve a raiz da subárvore já com o valor inserido
    private No inserirRec(No atual, int valor) {
        if (atual == null) {                       // caso base: achamos o lugar vazio
            passo("Posição vazia encontrada -> cria o nó " + valor);
            return new No(valor);
        }
        if (valor < atual.valor) {
            passo("Comparando " + valor + " com " + atual.valor + " -> menor, vai para a ESQUERDA");
            atual.esquerdo = inserirRec(atual.esquerdo, valor);
        } else {
            passo("Comparando " + valor + " com " + atual.valor + " -> maior, vai para a DIREITA");
            atual.direito = inserirRec(atual.direito, valor);
        }
        return atual;                              // mantém o nó no lugar
    }

    // ------------------------------------------------------------------
    // REMOÇÃO: 3 casos (folha, um filho, dois filhos)
    // ------------------------------------------------------------------
    public boolean remover(int valor) {
        if (raiz == null) {
            passo("A árvore está vazia, não há o que remover.");
            return false;
        }
        if (!contem(valor)) {
            passo("O valor " + valor + " não existe na árvore. Nada foi removido.");
            return false;
        }
        raiz = removerRec(raiz, valor);
        return true;
    }

    private No removerRec(No atual, int valor) {
        if (atual == null) {
            return null;
        }
        if (valor < atual.valor) {
            atual.esquerdo = removerRec(atual.esquerdo, valor);   // procura à esquerda
        } else if (valor > atual.valor) {
            atual.direito = removerRec(atual.direito, valor);     // procura à direita
        } else {
            // ENCONTRAMOS o nó a remover. Qual caso é?

            // CASO 1: folha (sem filhos) -> simplesmente some
            if (atual.esquerdo == null && atual.direito == null) {
                passo("Caso 1: " + valor + " é FOLHA -> basta removê-lo");
                return null;
            }
            // CASO 2: só tem filho direito -> o filho direito "sobe" no lugar
            if (atual.esquerdo == null) {
                passo("Caso 2: " + valor + " tem UM filho (" + atual.direito.valor + ") -> o filho ocupa o seu lugar");
                return atual.direito;
            }
            // CASO 2: só tem filho esquerdo -> o filho esquerdo "sobe" no lugar
            if (atual.direito == null) {
                passo("Caso 2: " + valor + " tem UM filho (" + atual.esquerdo.valor + ") -> o filho ocupa o seu lugar");
                return atual.esquerdo;
            }
            // CASO 3: dois filhos -> troca pelo SUCESSOR (menor valor da subárvore direita)
            No sucessor = minimo(atual.direito);
            passo("Caso 3: " + valor + " tem DOIS filhos -> sucessor em ordem = " + sucessor.valor
                    + " (menor da subárvore direita)");
            atual.valor = sucessor.valor;                                   // copia o valor do sucessor
            atual.direito = removerRec(atual.direito, sucessor.valor);      // remove o sucessor original
        }
        return atual;
    }

    // O menor valor de uma subárvore está sempre no nó mais à esquerda
    private No minimo(No no) {
        while (no.esquerdo != null) {
            no = no.esquerdo;
        }
        return no;
    }

    // ------------------------------------------------------------------
    // PERCURSOS (cada um visita todos os n nós -> O(n))
    // ------------------------------------------------------------------

    // Pré-ordem: RAIZ -> esquerda -> direita
    public void preOrdem() {
        StringBuilder sb = new StringBuilder();
        preOrdemRec(raiz, sb);
        System.out.println("Pré-ordem  (raiz, esq, dir): " + sb.toString().trim());
    }
    private void preOrdemRec(No no, StringBuilder sb) {
        if (no == null) return;               // caso base
        sb.append(no.valor).append(" ");      // visita a raiz ANTES
        preOrdemRec(no.esquerdo, sb);
        preOrdemRec(no.direito, sb);
    }

    // Em ordem: esquerda -> RAIZ -> direita (resultado SEMPRE ordenado na BST)
    public void emOrdem() {
        StringBuilder sb = new StringBuilder();
        emOrdemRec(raiz, sb);
        System.out.println("Em ordem   (esq, raiz, dir): " + sb.toString().trim());
    }
    private void emOrdemRec(No no, StringBuilder sb) {
        if (no == null) return;
        emOrdemRec(no.esquerdo, sb);
        sb.append(no.valor).append(" ");      // visita a raiz NO MEIO
        emOrdemRec(no.direito, sb);
    }

    // Pós-ordem: esquerda -> direita -> RAIZ
    public void posOrdem() {
        StringBuilder sb = new StringBuilder();
        posOrdemRec(raiz, sb);
        System.out.println("Pós-ordem  (esq, dir, raiz): " + sb.toString().trim());
    }
    private void posOrdemRec(No no, StringBuilder sb) {
        if (no == null) return;
        posOrdemRec(no.esquerdo, sb);
        posOrdemRec(no.direito, sb);
        sb.append(no.valor).append(" ");      // visita a raiz DEPOIS
    }

    // ------------------------------------------------------------------
    // ALTURA (em níveis): árvore vazia = 0; só a raiz = 1
    // ------------------------------------------------------------------
    public int altura() {
        return alturaRec(raiz);
    }
    private int alturaRec(No no) {
        if (no == null) return 0;
        return 1 + Math.max(alturaRec(no.esquerdo), alturaRec(no.direito));
    }

    // ------------------------------------------------------------------
    // EXIBIÇÃO VISUAL: árvore "deitada" (gire a cabeça 90° para a esquerda)
    // Direita fica em cima, esquerda fica embaixo, raiz à esquerda do desenho.
    // ------------------------------------------------------------------
    public void exibir() {
        if (raiz == null) {
            System.out.println("(árvore vazia)");
            return;
        }
        exibirRec(raiz, 0);
    }
    private void exibirRec(No no, int nivel) {
        if (no == null) return;
        exibirRec(no.direito, nivel + 1);                       // primeiro o lado direito (fica em cima)
        System.out.println("    ".repeat(nivel) + no.valor);    // recuo proporcional ao nível
        exibirRec(no.esquerdo, nivel + 1);                      // depois o lado esquerdo (fica embaixo)
    }
}

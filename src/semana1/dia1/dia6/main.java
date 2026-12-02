package semana1.dia1.dia6;

public class main {


    static int dobrar(int numero) {
        return numero * 2;
    }

    static void imprimir(Produto produto) {
        System.out.printf("Produto: %s\nEstoque: %d", produto.getNome(), produto.getEstoque());
    }
    static void main() {

        int res = dobrar(3);
        System.out.println(res);

        Produto camisa = new Produto("camisa", 3);
        imprimir(camisa);
    }
}

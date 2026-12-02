package semana1.dia1.dia6;

public class main {


    static void regressiva(int [] numeros) {
        for (int i = numeros.length -1  ; i >= 0 ; i--) {
            System.out.println(numeros[i]);

        }

    }
    static boolean ePar(int num) {
        if (num % 2 == 0){
            return true;
        } else {
            return false;
        }
    }
    static int dobrar(int numero) {
        return numero * 2;
    }

    static void imprimir(Produto produto) {
        System.out.printf("Produto: %s\nEstoque: %d", produto.getNome(), produto.getEstoque());
    }

    static int contarAcimaDaMedia(int[] numeros) {
        float media = 0;
        for (int i = 0; i < numeros.length ; i++) {
            media += numeros[i];
        }
        media = media/ numeros.length;
        int cont = 0;
        for (int na: numeros) {
            if (na > media) {
                cont++;
            }
        }
        return cont;
    }

    static void main() {
        System.out.println(ePar(2));
        int res = dobrar(3);
        System.out.println(res);

        Produto camisa = new Produto("camisa", 3);
        imprimir(camisa);
        System.out.println();
        int[] lista = {1,2,4,5,7};
        regressiva(lista);
        System.out.println("espaço");
        int [] l = {2, 4, 6, 8};

        System.out.println(contarAcimaDaMedia(l));
    }
}

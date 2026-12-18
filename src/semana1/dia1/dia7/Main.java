package semana1.dia1.dia7;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {

    static boolean aprovado (Aluno aluno) {
        if (aluno.getNota() >= 7) {
            return true;
        }
        else {
            return false;
        }
    }

    static double calcularMedia(Aluno[] alunos) {
        double total = 0;
        for (Aluno a : alunos) {
            total += a.getNota();

        }
        double media = total / alunos.length;
        return media;
    }

    static Aluno buscarPorNome(Aluno [] alunos, String nome) {
        for (Aluno a : alunos){
            if (nome == a.getNome()){
                return a;
            }
        }
        return null;
    }

    static int contarAprovados(List<Aluno> alunos){
        int cont = 0;
        for (Aluno a: alunos){
            if (a.getNota() >= 7) {
                cont++;
            }
        }
        return cont;
    }

    static Aluno buscarPorMatricula(Map<Integer, Aluno> alunos, int matricula) {
        if (alunos.get(matricula) != null){
            return alunos.get(matricula);
        }else {
            return null;
        }
    }

    static void main() {

        Aluno aluno1 = new Aluno("murilo", 7.3);
        Aluno aluno2 = new Aluno("pedro", 9);
        Aluno aluno3 = new Aluno("joão", 4);
        Aluno [] alunos = {aluno1, aluno2, aluno3};

        List<Aluno> alunos2 = new ArrayList<>();

        Map<Integer, Aluno> alunosPorMatricula = new HashMap<>();
        alunosPorMatricula.put(101, aluno1);
        alunosPorMatricula.put(102, aluno2);
        alunosPorMatricula.put(103, aluno3);
        alunosPorMatricula.put(104, new Aluno("Marianna", 9.3));

        alunos2.add(aluno1);
        alunos2.add(aluno2);
        alunos2.add(aluno3);
        System.out.println(alunos2);
        System.out.println(aprovado(aluno1));
        System.out.println(calcularMedia(alunos));
        System.out.println(buscarPorNome(alunos, "murilo"));

        System.out.println(contarAprovados(alunos2));

        System.out.println(buscarPorMatricula(alunosPorMatricula, 1042));

    }
}

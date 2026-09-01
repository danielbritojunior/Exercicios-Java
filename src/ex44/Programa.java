package ex44;
import java.util.ArrayList;
public class Programa {
    public static void main(String[] args){
        ArrayList<Aluno> listaAprovados = new ArrayList<>();
        String alunosVestibular = "Jose dos Santos,7,Sao Paulo;Sandra Silva,6.5,Sao Jose do Rio Preto;Augusto Soares,8,Sao Paulo;Vanderlei Azevedo,5.65,Santos;Vanessa Ferreira,9,Sao Paulo;Natan Cruz,10,Sao Paulo;Leandrinho,10,São Paulo";

        String[] alunoCria = alunosVestibular.split(";");
        for (String a: alunoCria){
            String[] info = a.split(",");
            if (Double.parseDouble(info[1]) >=7){
                Aluno albania = new Aluno();
                albania.setNome(info[0]);
                albania.setNota(Double.parseDouble(info[1]));
                albania.setCidade(info[2]);
                listaAprovados.add(albania);
            }

        }
        for(Aluno cleber : listaAprovados){
            System.out.println(cleber.getNome());
            System.out.println(cleber.getNota());
            System.out.println(cleber.getCidade());
        }


    }
}

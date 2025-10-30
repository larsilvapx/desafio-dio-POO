import br.com.dio.desafio.dominio.Curso;
import br.com.dio.desafio.dominio.Mentoria;

import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Curso curso1 = new Curso();
        curso1.setTitulo("Curso Python");
        curso1.setDescricao("Aprendizado na linguagem Python");
        curso1.setCargaHoraria(45);

        System.out.println(curso1);


        Mentoria mentoria1 = new Mentoria();
        mentoria1.setDescricao("Orientação metodica");
        mentoria1.setTitulo("Orientação");
        mentoria1.setData(LocalDate.now());

        System.out.println(mentoria1);
    }
}
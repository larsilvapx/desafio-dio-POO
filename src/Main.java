import br.com.dio.desafio.dominio.Bootcamp;
import br.com.dio.desafio.dominio.Curso;
import br.com.dio.desafio.dominio.Dev;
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

        Curso curso2 = new Curso();
        curso2.setTitulo("Curso Java");
        curso2.setDescricao("Aprendizado na linguagem Java");
        curso2.setCargaHoraria(45);


        Mentoria mentoria = new Mentoria();
        mentoria.setDescricao("metoria udemi");
        mentoria.setData(LocalDate.now());


        System.out.println(curso1);


        Bootcamp bootcamp = new Bootcamp();
        bootcamp.setNome("Java Development");
        bootcamp.setDescricao("Descrição Bootcamp java");
        bootcamp.getConteudos().add(curso1);
        bootcamp.getConteudos().add(curso2);
        bootcamp.getConteudos().add(mentoria);

        Dev devCarlos = new Dev();
        devCarlos.setNome("Carlos Arruda");
        devCarlos.inscreverBootcamp(bootcamp);
        devCarlos.progredir();
        System.out.println("------");
        System.out.println("Conteudos inscritos: " + devCarlos.getConteudosInscritos());
        System.out.println("Conteudos concluidos: " + devCarlos.getConteudosConcluidos());
        System.out.println("XP: " + devCarlos.calcularTotalXP());

        Dev devJoao = new Dev();
        devJoao.setNome("João");
        devJoao.inscreverBootcamp(bootcamp);
        System.out.println("Conteudos inscritos: " + devJoao.getConteudosInscritos());
        devJoao.progredir();
        System.out.println("------");
        System.out.println("Conteudos concluidos: " + devJoao.getConteudosConcluidos());
        System.out.println("XP: " + devJoao.calcularTotalXP());


    }
}
package com.example.ac1;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.ac1.models.Diretor;
import com.example.ac1.models.Filme;
import com.example.ac1.repositories.DiretorRepository;
import com.example.ac1.repositories.FilmeRepository;

@SpringBootApplication
public class Ac1Application {

    @Bean
    public CommandLineRunner init(
            @Autowired FilmeRepository filmeRepository,
            @Autowired DiretorRepository diretorRepository
    ) {
        return args -> {

            Diretor d1 = new Diretor(null, "Kaique Faria Romani", null);
            Diretor d2 = new Diretor(null, "Ulisses da Silva Gimenez", null);
            d1 = diretorRepository.save(d1);
            d2 = diretorRepository.save(d2);

            System.out.println(d1);
            System.out.println(d2);

            Filme f1 = new Filme(null, "Alvin e os Esquilos", 96, d1);
            Filme f2 = new Filme(null, "Alvin e os Esquilos II", 122, d1);
            Filme f3 = new Filme(null, "Quebrando regras", 90, d2);

            f1 = filmeRepository.save(f1);
            f2 = filmeRepository.save(f2);
            f3 = filmeRepository.save(f3);

            System.out.println(f1);
            System.out.println(f2);
            System.out.println(f3);

            System.out.println("*** FILMES COM DURACAO MAIOR QUE 100 MINUTOS ***");
            List<Filme> filmesMaiores = filmeRepository.findByMinutosGreaterThan(100);
            filmesMaiores.stream().forEach(f -> System.out.println(f.getTitulo()));
            System.out.println();

            System.out.println("*** FILMES COM DURACAO MENOR OU IGUAL A 100 MINUTOS ***");
            List<Filme> filmesMenores = filmeRepository.findByMinutosLessThanEqual(100);
            filmesMenores.stream().forEach(f -> System.out.println(f.getTitulo()));
            System.out.println();

            System.out.println("*** FILMES QUE COMCEÇAM COM 'Alvin' ***");
            List<Filme> filmesAlvin = filmeRepository.findByTituloStartingWith("Alvin");
            filmesAlvin.stream().forEach(f -> System.out.println(f.getTitulo()));
            System.out.println();

            System.out.println("*** DIRETORES QUE COMEÇAM COM 'Kaique' ***");
            List<Diretor> diretoresKaique = diretorRepository.findByNomeStartingWith("Kaique");
            diretoresKaique.stream().forEach(d -> System.out.println(d.getNome()));
			System.out.println();

            System.out.println("*** PRIMEIRO DIRETOR ***");
            System.out.println(diretorRepository.findDiretorFetchFilmes(d1.getId()));
			System.out.println();

            System.out.println("*** SEGUNDO DIRETOR ***");
            System.out.println(diretorRepository.findDiretorFetchFilmes(d2.getId()));
			System.out.println();

        };
    }

    public static void main(String[] args) {
        SpringApplication.run(Ac1Application.class, args);
    }

}

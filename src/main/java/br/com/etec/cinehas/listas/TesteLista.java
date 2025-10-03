package br.com.etec.cinehas.listas;

import br.com.etec.cinehas.entity.Sala;

import java.util.ArrayList;
import java.util.List;

public class TesteLista {
    public static void main(String[] args) {
            //tipo variavel
            int[] vet = new int[10]; //Vetor eu sou obrigado a passar o tamanho
            List<String> nomes = new ArrayList<>(); //Apenas declarei é necessario criar um objetivo do tipo list
            List<Sala> salas = new ArrayList<>();
            nomes.add("DylanJb");
            nomes.add("Miguel Santana");
            nomes.add("Heloisa");
            System.out.println(nomes);

        Sala sala = new Sala();
        sala.setId(1);
        sala.setNome("XD");
        sala.setPreco(30.0);

        salas.add(sala);
        System.out.println(salas.size());
    }
}
/*
* Class Personagem
* print int id;
* private String nome.
* @manyToMany
* @JoinTable(nome = "pns_hab"
* joinsColuns=@JoinColumn(nome="id.pns")
* inversJoinColuns = @JoinColumn(nome = "id_hab))
* private List<HABILIDADE>habilidade*/

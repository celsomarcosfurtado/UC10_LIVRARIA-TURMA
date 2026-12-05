package br.senac.sp.livraria.dto.request;

import br.senac.sp.livraria.model.Livro;

import java.time.LocalDate;

public record LivroRequestDTO(
        Integer id,
        String titulo,
        String autor,
        Integer editora,
        double preco,
        int anoEdicao,
        LocalDate dataLancamento
) {

    public LivroRequestDTO(Livro livro){
        this(
                livro.getId(),
                livro.getTitulo(),
                livro.getAutor(),
                livro.getEditora().getId(),
                livro.getPreco(),
                livro.getAnoEdicao(),
                livro.getDataLancamento()
        );
    }

}

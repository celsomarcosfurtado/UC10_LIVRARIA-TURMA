package br.senac.sp.livraria.dto.response;

import br.senac.sp.livraria.model.Livro;
import java.time.LocalDate;

public record LivroResponseDTO(
        Integer id,
        String titulo,
        String autor,
        String editora,
        double preco,
        int anoEdicao,
        LocalDate dataLancamento
) {

    public LivroResponseDTO(Livro livro){
        this(
                livro.getId(),
                livro.getTitulo(),
                livro.getAutor(),
                livro.getEditora().getNome(),
                livro.getPreco(),
                livro.getAnoEdicao(),
                livro.getDataLancamento()
        );
    }

}

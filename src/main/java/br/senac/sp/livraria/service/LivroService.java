package br.senac.sp.livraria.service;

import br.senac.sp.livraria.dto.request.LivroRequestDTO;
import br.senac.sp.livraria.dto.response.LivroResponseDTO;
import br.senac.sp.livraria.model.Livro;
import br.senac.sp.livraria.repository.LivroRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Service
public class LivroService {

    private LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository){
        this.livroRepository = livroRepository;
    }

//    public Livro salvar(Livro livro){
//        return livroRepository.save(livro);
//    }

    public LivroResponseDTO salvar(LivroRequestDTO livroRequestDTO){

        Livro livro = new Livro();

        try {
            BeanUtils.copyProperties(livroRequestDTO, livro);
            System.out.println(livro.getTitulo());
        } catch (Exception e){
            System.out.println("erro");
            e.printStackTrace();
        }

        Livro livroNovo = livroRepository.save(livro);
        System.out.println("Livro gravado com sucesso!");
        System.out.println(livroNovo.getEditora().getNome());

        // Obter a editora


        // Atribuir a editora ao livroNovo

        return new LivroResponseDTO(livroNovo);
    }

    public Page<Livro> listarLivros(Pageable paginacao){
        return livroRepository.findAll(paginacao);
    }

//    public Optional<Livro> buscarPorId(int id){
//        return livroRepository.findById(id);
//    }

    public LivroResponseDTO buscarPorId(int id){
        Optional<Livro> livroOptional = livroRepository.findById(id);

        if (livroOptional.isPresent()){
            return new LivroResponseDTO(livroOptional.get());
        } else {
            throw new RuntimeException("Livro não existe!");
        }
    }

    public boolean excluir(int id){

        // Verificar se o livro existe no banco de dados
        Optional<Livro> livroExcluir = livroRepository.findById(id);

        // Se o livro existir, ele será apagado, caso contrário, retornamos false
        if (livroExcluir.isPresent()){
            livroRepository.deleteById(id);
            return true;
        }

        return false;

    }

    public Livro atualizar(Livro novoLivro){

        Optional<Livro> livroAtual = livroRepository.findById(novoLivro.getId());

        if (livroAtual.isPresent()){
            return livroRepository.save(novoLivro);
        }

        return null;

    }

    public List<Livro> findByAnoEdicaoLessThan(int anoEdicao){
        return livroRepository.findByAnoEdicaoLessThan(anoEdicao);
    }

    public List<Livro> findByAutorStartingWith(String autor){
        return livroRepository.findByAutorStartingWith(autor);
    }

    public List<Livro> listarPrecoEntre(double valorIncial, double valorFinal){
        return livroRepository.listarPrecoEntre(valorIncial, valorFinal);
    }

}

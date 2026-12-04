package br.senac.sp.livraria.service;

import br.senac.sp.livraria.model.Livro;
import br.senac.sp.livraria.repository.LivroRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class LivroService {

    private LivroRepository livroRepository;

    public LivroService(LivroRepository livroRepository){
        this.livroRepository = livroRepository;
    }

    public Livro salvar(Livro livro){
        return livroRepository.save(livro);
    }

    public Page<Livro> listarLivros(Pageable paginacao){
        return livroRepository.findAll(paginacao);
    }

    public Optional<Livro> buscarPorId(int id){
        return livroRepository.findById(id);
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

package br.edu.ifpe.oxefood.api.produto;

import java.util.List;

import org.springframework.stereotype.Service;



@Service
public class CategoriaProdutoService {

    private final CategoriaProdutoRepository repository;

    public CategoriaProdutoService(CategoriaProdutoRepository repository) {
        this.repository = repository;
    }

    public List<CategoriaProduto> listar() {
        return repository.findAll();
    }

    public CategoriaProduto cadastrar(CategoriaProduto categoriaProduto) {
    return repository.save(categoriaProduto);
}
}
    


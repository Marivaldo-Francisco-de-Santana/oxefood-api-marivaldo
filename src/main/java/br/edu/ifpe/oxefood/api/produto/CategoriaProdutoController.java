package br.edu.ifpe.oxefood.api.produto;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/api/categoriaproduto")
@CrossOrigin
public class CategoriaProdutoController {

    private final CategoriaProdutoService categoriaProdutoService;

    public CategoriaProdutoController(CategoriaProdutoService categoriaProdutoService) {
        this.categoriaProdutoService = categoriaProdutoService;
    }

    @GetMapping
    public List<CategoriaProduto> listar() {
        return categoriaProdutoService.listar();
    }

    @PostMapping
    public CategoriaProduto cadastrar(@RequestBody CategoriaProduto categoriaProduto) {
        return categoriaProdutoService.cadastrar(categoriaProduto); // Ajuste para o nome do método de salvar do seu service, ex: cadastrar ou salvar
    }
}
    



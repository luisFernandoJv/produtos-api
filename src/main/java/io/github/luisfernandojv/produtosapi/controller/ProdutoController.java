package io.github.luisfernandojv.produtosapi.controller;
import io.github.luisfernandojv.produtosapi.model.Produto;
import io.github.luisfernandojv.produtosapi.repository.ProdutoRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("produtos")
public class ProdutoController {

    private ProdutoRepository produtoRepository;

    public ProdutoController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }


    @PostMapping
    public Produto salvar(@RequestBody Produto produto) {
        System.out.println("Salvando produto: " + produto);
        var id  = UUID.randomUUID().toString();
        produto.setId(id);
        produtoRepository.save(produto);

        return produto ;
    }

    @GetMapping("{id}")
    public Produto obterProdutoPorId(@PathVariable("id") String id) {
        return produtoRepository.findById(id).orElse(null);
    }

    @DeleteMapping("{id}")
    public void excluirProdutoPorId(@PathVariable String id) {
        produtoRepository.deleteById(id);
    }

    @PutMapping("{id}")
    public void atualizarProdutoPorId(@PathVariable String id,
                                      @RequestBody Produto produto) {
        produto.setId(id);
        produtoRepository.save(produto);

    }

    @GetMapping
    public List<Produto> buscar(@RequestParam("nome") String nome) {
        return produtoRepository.findByNome(nome);

    }
}

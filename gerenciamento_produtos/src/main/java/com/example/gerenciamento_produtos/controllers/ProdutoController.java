package com.example.gerenciamento_produtos.controllers;


import com.example.gerenciamento_produtos.models.Produto;
import com.example.gerenciamento_produtos.repositories.ProdutoRepository;
import com.example.gerenciamento_produtos.services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @PostMapping
    public ResponseEntity<Produto> criarProduto(@RequestBody Produto produto){
        Produto novo = produtoService.salvarProduto(produto);

        URI uri = URI.create("/api/produtos/"+novo.getId());

        return ResponseEntity.created(uri).body(novo);
    }

    @GetMapping
    public ResponseEntity<List<Produto>> listarProdutos(){
        return ResponseEntity.ok(produtoService.listarProdutos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarProduto(@PathVariable Long id){
        Produto lista = produtoService.buscarProduto(id);

        if(lista != null) {
            return ResponseEntity.ok(lista);
        }

        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produto> atualizarProduto(@PathVariable Long id, @RequestBody Produto produto){
        Produto atualizado = produtoService.atualizarProduto(id, produto);

        if(atualizado != null) {
            produtoService.salvarProduto(atualizado);
            return ResponseEntity.ok(atualizado);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> deletarProduto(@PathVariable Long id){
        Produto deletado = produtoService.buscarProduto(id);

        if(deletado != null) {
            produtoService.excluirProduto(id);
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}

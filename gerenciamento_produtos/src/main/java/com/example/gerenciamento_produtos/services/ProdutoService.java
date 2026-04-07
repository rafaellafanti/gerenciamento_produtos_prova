package com.example.gerenciamento_produtos.services;


import com.example.gerenciamento_produtos.models.Produto;
import com.example.gerenciamento_produtos.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public Produto salvarProduto(Produto produto){
        return produtoRepository.save(produto);
    }

    public List<Produto> listarProdutos(){
        return produtoRepository.findAll();
    }

    public Produto buscarProduto(Long id){
        Produto produto = produtoRepository.findById(id).orElse(null);

        if(produto != null){
            return produto;
        }
        return null;
    }

    public Produto atualizarProduto(Long id, Produto produto){
        Produto produtoAtualizado = produtoRepository.findById(id).orElse(null);

        if(produtoAtualizado != null){
            produtoAtualizado.setNome(produto.getNome());
            produtoAtualizado.setPreco(produto.getPreco());
            produtoAtualizado.setStatus(produto.getStatus());
            produtoAtualizado.setDescricao(produto.getDescricao());
            return produtoRepository.save(produtoAtualizado);
        }
        return null;
    }

    public void excluirProduto(Long id){
        Produto produto = produtoRepository.findById(id).orElse(null);

        if(produto != null){
            produtoRepository.delete(produto);
        }
    }
}

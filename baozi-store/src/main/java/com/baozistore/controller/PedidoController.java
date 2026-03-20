package com.baozistore.controller;

import com.baozistore.model.Pedido;
import com.baozistore.model.Cliente;
import com.baozistore.model.Produto;

import com.baozistore.repository.PedidoRepository;
import com.baozistore.repository.ClienteRepository;
import com.baozistore.repository.ProdutoRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoRepository repository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;

    // CONSTRUTOR
    public PedidoController(PedidoRepository repository,
                            ClienteRepository clienteRepository,
                            ProdutoRepository produtoRepository) {
        this.repository = repository;
        this.clienteRepository = clienteRepository;
        this.produtoRepository = produtoRepository;
    }

    // CREATE (POST)
    @PostMapping
    public Pedido criar(@RequestBody Pedido pedido) {

        Cliente cliente = clienteRepository
                .findById(pedido.getCliente().getId())
                .orElse(null);

        Produto produto = produtoRepository
                .findById(pedido.getProduto().getId())
                .orElse(null);

        pedido.setCliente(cliente);
        pedido.setProduto(produto);

        return repository.save(pedido);
    }

    // READ (GET ALL)
    @GetMapping
    public List<Pedido> listar() {
        return repository.findAll();
    }

    // READ (GET BY ID)
    @GetMapping("/{id}")
    public Pedido buscar(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
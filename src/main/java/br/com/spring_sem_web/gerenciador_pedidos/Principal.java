package br.com.spring_sem_web.gerenciador_pedidos;

import br.com.spring_sem_web.gerenciador_pedidos.Models.Categoria;
import br.com.spring_sem_web.gerenciador_pedidos.Models.Fornecedor;
import br.com.spring_sem_web.gerenciador_pedidos.Models.Pedidos;
import br.com.spring_sem_web.gerenciador_pedidos.Models.Produtos;
import br.com.spring_sem_web.gerenciador_pedidos.repositorios.CategoriaRepository;
import br.com.spring_sem_web.gerenciador_pedidos.repositorios.FornecedorRepository;
import br.com.spring_sem_web.gerenciador_pedidos.repositorios.PedidosRepository;
import br.com.spring_sem_web.gerenciador_pedidos.repositorios.ProdutosRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDate;
import java.util.List;

public class Principal {

    @Autowired
    private PedidosRepository pedidosRepository;

    @Autowired
    private ProdutosRepository produtosRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private FornecedorRepository fornecedorRepository;

    public Principal(ProdutosRepository produtosRepository, CategoriaRepository categoriaRepository, PedidosRepository pedidosRepository, FornecedorRepository fornecedorRepository) {
        this.produtosRepository = produtosRepository;
        this.categoriaRepository = categoriaRepository;
        this.pedidosRepository = pedidosRepository;
        this.fornecedorRepository = fornecedorRepository;
    }

    public void exibeMenu() {
        Categoria categoriaEletronicos = new Categoria("Eletrônicos");
        Categoria categoriaRoupas = new Categoria("Roupas");
        categoriaRepository.saveAll(List.of(categoriaEletronicos, categoriaRoupas));

        Fornecedor fornecedor1 = new Fornecedor("Tech");
        Fornecedor fornecedor2 = new Fornecedor("Vestuário");

        fornecedorRepository.saveAll(List.of(fornecedor1, fornecedor2));

        Produtos produto1 = new Produtos("Celular", 2000.00, categoriaEletronicos, fornecedor1);
        Produtos produto2 = new Produtos("Calça Jeans ", 180.00, categoriaRoupas, fornecedor2);
        produto1.setFornecedor(fornecedor1);
        produto2.setFornecedor(fornecedor2);
        produtosRepository.saveAll(List.of(produto1, produto2));

        Pedidos pedido1 = new Pedidos(LocalDate.now());
        pedido1.setProdutos(List.of(produto1));
        Pedidos pedido2 = new Pedidos(LocalDate.now());
        pedido1.setProdutos(List.of(produto2));
        pedidosRepository.saveAll(List.of(pedido1, pedido2));

//       categoriaEletronicos.setProdutos(List.of(produto1));
//       categoriaRoupas.setProdutos(List.of(produto2));
//        System.out.println("Categoria e seus produtos");
//
//        categoriaRepository.findAll().forEach(categoria -> {
//            System.out.println("Categoria: " + categoria.getNome());
//            categoria.getProdutos().forEach(produto -> {
//                System.out.println("Produto: " + produto.getNome());
//            });
//        });


    }
}

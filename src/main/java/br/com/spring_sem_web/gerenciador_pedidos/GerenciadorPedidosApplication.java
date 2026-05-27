package br.com.spring_sem_web.gerenciador_pedidos;

import br.com.spring_sem_web.gerenciador_pedidos.repositorios.CategoriaRepository;
import br.com.spring_sem_web.gerenciador_pedidos.repositorios.FornecedorRepository;
import br.com.spring_sem_web.gerenciador_pedidos.repositorios.PedidosRepository;
import br.com.spring_sem_web.gerenciador_pedidos.repositorios.ProdutosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GerenciadorPedidosApplication implements CommandLineRunner {
	@Autowired
	private PedidosRepository pedidosRepository;

	@Autowired
    private ProdutosRepository produtosRepository;

	@Autowired
	private CategoriaRepository categoriaRepository;

	@Autowired
	private FornecedorRepository fornecedorRepository;

	public static void main(String[] args) {
		SpringApplication.run(GerenciadorPedidosApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Principal p = new Principal(produtosRepository, categoriaRepository, pedidosRepository, fornecedorRepository);
		p.exibeMenu();
	}
}

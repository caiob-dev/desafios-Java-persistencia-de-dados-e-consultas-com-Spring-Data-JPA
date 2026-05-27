package br.com.spring_sem_web.gerenciador_pedidos.repositorios;

import br.com.spring_sem_web.gerenciador_pedidos.Models.Fornecedor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FornecedorRepository extends JpaRepository<Fornecedor, Long> {
}

package br.com.spring_sem_web.gerenciador_pedidos.repositorios;

import br.com.spring_sem_web.gerenciador_pedidos.Models.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}

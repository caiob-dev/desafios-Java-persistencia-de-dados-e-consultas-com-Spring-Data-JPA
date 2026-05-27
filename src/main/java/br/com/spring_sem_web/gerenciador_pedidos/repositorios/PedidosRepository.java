package br.com.spring_sem_web.gerenciador_pedidos.repositorios;

import br.com.spring_sem_web.gerenciador_pedidos.Models.Pedidos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface PedidosRepository extends JpaRepository<Pedidos, Long> {

    //5 - Crie uma consulta que retorne os pedidos feitos entre duas datas.
    @Query("select p from Pedidos p WHERE p.data BETWEEN :dataInicio AND :dataFim")
    List<Pedidos> buscarPedidoEntreDatas(@Param("dataInicio") LocalDate dataInicio, @Param("dataFim")LocalDate dataFim);
}

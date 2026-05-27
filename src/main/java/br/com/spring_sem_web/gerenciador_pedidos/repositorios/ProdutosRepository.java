package br.com.spring_sem_web.gerenciador_pedidos.repositorios;

import br.com.spring_sem_web.gerenciador_pedidos.Models.Categoria;
import br.com.spring_sem_web.gerenciador_pedidos.Models.Produtos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

public interface ProdutosRepository extends JpaRepository<Produtos, Long> {
    //Derived queries

    //1 - Retorne todos os produtos com o nome exato fornecido.
    List<Produtos> findByNome(String nome);

    //2 - Retorne todos os produtos associados a uma categoria específica.
    List<Produtos> findByCategoria(String categoria);

    //3 - Retorne produtos com preço maior que o valor fornecido.
    List<Produtos> findByPrecoGreaterThan(Double preco);

    //4 - Retorne produtos com preço menor que o valor fornecido.
    List<Produtos> findByPrecoLessThan(Double preco);

    //5 - Retorne produtos cujo nome contenha o termo especificado.
    List<Produtos> findByNomeContaining(String nome);

    //6 - Retorne pedidos que ainda não possuem uma data de entrega.
    List<Produtos> findByDataPedidoIsNull();

    //7 - Retorne pedidos com data de entrega preenchida.
    List<Produtos> findByDataPedidoIsNotNull();

    //8 - Retorne produtos de uma categoria ordenados pelo preço de forma crescente.
    List<Produtos> findByCategoriaOrderByPrecoAsc(String categoria);

    //9 - Retorne produtos de uma categoria ordenados pelo preço de forma decrescente.
    List<Produtos> findByCategoriaOrderByPrecoDesc(String categoria);

    //10 - Retorne a contagem de produtos em uma categoria específica);
    List<Produtos> countByCategoriaNome();

    //11 - Retorne a contagem de produtos cujo preço seja maior que o valor fornecido.
    List<Produtos> countByPrecoGreaterThan(Double preco);

    //12 - Retorne produtos com preço menor que o valor fornecido ou cujo nome contenha o termo especificado.
    List<Produtos> findByPrecoLessThanOrNomeContaining(Double preco, String termo);

    //13 - Retorne pedidos feitos após uma data específica.
    List<Produtos> findByDataPedidoAfter(LocalDate data);

    //14 - Retorne pedidos feitos antes de uma data específica.
    List<Produtos> findByDataPedidoBefore(LocalDate data);

    // 15 - Retorne pedidos feitos em um intervalo de datas.
    List<Produtos> findByDataPedidoBetween(LocalDate dataInicio, LocalDate dataFim);

    //16 - Retorne os três produtos mais caros.
    List<Produtos> findTop3MaisCarosByPrecoDesc();

    //17 - Retorne os cinco produtos mais baratos de uma categoria.
    List<Produtos> findTop5MaisBaratosByNomeCategoriaOrderByPrecoAsc();

    //consultas JPQL

    //1 - Crie uma consulta que retorne os produtos com preço maior que um valor
    @Query("select p from Produtos p WHERE p.preco >= :preco")
    List<Produtos> buscaComPrecoMaior(@Param("preco") Double preco);

    //2 - Crie uma consulta que retorne os produtos ordenados pelo preço crescente.
    @Query("select p from Produtos p ORDER BY p.preco ASC")
    List<Produtos> buscarProdutosOrdenadosPeloPrecoCres();

    //3 - Crie uma consulta que retorne os produtos ordenados pelo preço decrescente.
    @Query("select p from Produtos p ORDER BY p.preco DESC")
    List<Produtos> buscarProdutosOrdenadosPeloPrecoDesc();

    //4 - Crie uma consulta que retorne os produtos que comecem com uma letra específica.
    @Query("select p from Produtos p WHERE p.nome LIKE :letra%")
    List<Produtos> buscarProdutosPorUmaLetra(@Param("nome") String letra);

    //6 - Crie uma consulta que retorne a média de preços dos produtos.
    @Query("select AVG(p.preco) from Produtos p")
    Double calcularMediaPrecoProdutos();

    //7 - Crie uma consulta que retorne o preço máximo de um produto em uma categoria
    @Query("select MAX(p) from Produtos p WHERE p.categoria.nome = : categoria")
    List<Produtos> buscarProdutosPorPrecoMaximoEmUmaCategoria(@Param("categoria") String categoria);

    //8 - Crie uma consulta para contar o número de produtos por categoria.
    @Query("select c.nome, COUNT(p) from Produtos p JOIN p.categoria c GROUP BY c.nome")
    List<Object[]> contarNumerosDeProdutosPorCategoria();

    //9 - Crie uma consulta para filtrar categorias com mais de 10 produtos.
    @Query("select c.nome, COUNT (p) from Produtos p JOIN p.categoria c GROUP BY c.nome HAVING COUNT(p) > :quantidade")
    List<Object[]> filtrarCategoriaComMaisDe10Produtos(@Param("quantidade") long quantidade);

    //10 - Crie uma consulta para retornar os produtos filtrados por nome ou por categoria.
    @Query("select p from Produtos WHERE (:nome IS NULL OR p.nome =:nome) AND (:categoria IS NULL OR p.categoria.nome =:categoria)")
    List<Produtos> buscarProdutosFiltradosPorNomeOuCategoria(@Param("nome") String nome, @Param("categoria") String categoria);

    //11 - Crie uma consulta nativa para buscar os cinco produtos mais caros
    @Query(value = "select * from produtos ORDER BY valor DESC LIMIT 5", nativeQuery = true)
    List<Produtos> buscar5ProdutosMaisCaros();
}

package desafio.outsera.back_end.filme; 

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import desafio.outsera.back_end.produtor.VitoriaProdutor;

public interface FilmeRepository extends JpaRepository<Filme, Long> {

	@Query("""
			select new desafio.outsera.back_end.produtor.VitoriaProdutor(produtor, filme.ano)
			from Filme filme
			join filme.produtores produtor
			where filme.vencedor = true
			order by produtor, filme.ano
			""")
	List<VitoriaProdutor> buscarVitoriasOrdenadasPorProdutorEAno();

}

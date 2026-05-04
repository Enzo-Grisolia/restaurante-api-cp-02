package br.com.fiap.EnzoGrisolia555706.Repository;

import br.com.fiap.EnzoGrisolia555706.Model.Bebida;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BebidaRepository extends JpaRepository<Bebida, Long> {
}

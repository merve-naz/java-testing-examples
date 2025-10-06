package com.mervenaz.UnitTest.repository;
import com.mervenaz.UnitTest.entity.Adres;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface AdresRepository extends JpaRepository<Adres, Long> {

}

package com.mervenaz.UnitTest.repository;

import com.mervenaz.UnitTest.entity.Kisi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface KisiRepository extends JpaRepository<Kisi, Long> {
}

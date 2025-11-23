package com.example.demo.interfaceadapters.persistence;


import com.example.demo.interfaceadapters.persistence.entity.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface SpringDataAccountRepository extends JpaRepository<AccountEntity, Long> {

    @Query(value = "SELECT CONCAT(first_name, ' ', last_name) FROM account WHERE id = :id",
            nativeQuery = true)
    String findFullNameById(Long id);
}

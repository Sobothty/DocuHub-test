package com.testing.min_io.repository;

import com.testing.min_io.domain.Email;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface MailRepository extends JpaRepository<Email, Integer> {
}

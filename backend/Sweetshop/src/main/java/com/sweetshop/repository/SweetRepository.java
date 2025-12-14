package com.sweetshop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sweetshop.entity.Sweet;

public interface SweetRepository extends JpaRepository<Sweet, Long> {}

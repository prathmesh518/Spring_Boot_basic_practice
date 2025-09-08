package com.pms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pms.entity.Category;

public interface CategoryJpa extends JpaRepository<Category, Integer> {

}

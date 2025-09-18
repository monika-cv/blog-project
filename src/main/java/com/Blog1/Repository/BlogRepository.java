package com.Blog1.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Blog1.model.BlogInfo;

@Repository
public interface BlogRepository extends JpaRepository<BlogInfo, Long> {

}

// UserRepository.java
package com.example.socar_v1.repository;

import com.example.socar_v1.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends PagingAndSortingRepository<User, Long>, CrudRepository<User, Long> {
    // Pageable을 파라미터로 넣으면 스프링이 알아서 페이지를 계산해서 돌려줘!
    Page<User> findAll(Pageable pageable);
}
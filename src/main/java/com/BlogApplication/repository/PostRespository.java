/*package com.BlogApplication.repository;

import com.BlogApplication.model.post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface //PostRespository extends JpaRepository<post,Long> {
    List<post> id(Long id);
}*/


package com.BlogApplication.repository;

import com.BlogApplication.model.post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRespository extends JpaRepository<post, Long> {

}


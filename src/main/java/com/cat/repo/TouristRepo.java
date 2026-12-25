package com.cat.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cat.model.Tourist;

public interface TouristRepo extends JpaRepository<Tourist, Integer>
{
     
}

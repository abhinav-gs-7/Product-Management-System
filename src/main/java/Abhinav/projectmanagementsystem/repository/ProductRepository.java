package Abhinav.projectmanagementsystem.repository;

import Abhinav.projectmanagementsystem.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Component
public interface ProductRepository extends JpaRepository<Product,Long> {
}

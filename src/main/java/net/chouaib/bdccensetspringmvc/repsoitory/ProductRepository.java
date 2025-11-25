package net.chouaib.bdccensetspringmvc.repsoitory;

import net.chouaib.bdccensetspringmvc.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}

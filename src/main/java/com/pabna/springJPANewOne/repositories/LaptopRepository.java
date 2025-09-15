package com.pabna.springJPANewOne.repositories;

import com.pabna.springJPANewOne.models.Laptop;
import com.pabna.springJPANewOne.models.Phone;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LaptopRepository extends JpaRepository<Laptop,Long> {
}

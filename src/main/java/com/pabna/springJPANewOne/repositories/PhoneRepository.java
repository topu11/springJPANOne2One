package com.pabna.springJPANewOne.repositories;

import com.pabna.springJPANewOne.models.Phone;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PhoneRepository extends JpaRepository<Phone,Long> {
}

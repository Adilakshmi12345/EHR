package com.techpixe.ehr.uthistarepo;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.techpixe.ehr.uthista.Site_users;

public interface Site_UsersRepository extends JpaRepository<Site_users, Long> {
	Optional<Site_users> findByDateAndEmployeeId(LocalDate date, long employeeId);
}

package com.techpixe.ehr.uthistarepo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.techpixe.ehr.uthista.UthistaUsers;

public interface UthistaUsersRepository extends JpaRepository<UthistaUsers, Long> {
	UthistaUsers findByEmail(String email);
}

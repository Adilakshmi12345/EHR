package com.techpixe.ehr.uthistaservice;

import org.apache.coyote.BadRequestException;
import org.springframework.http.ResponseEntity;

public interface UthistaUsersService {
	ResponseEntity<?> loginByEmail(String email, String password)throws BadRequestException;

}

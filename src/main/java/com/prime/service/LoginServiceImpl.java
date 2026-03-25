package com.prime.service;

import com.prime.dto.LoginRequestDto;
import com.prime.entity.LoginTable;
import com.prime.repository.LoginRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class LoginServiceImpl implements LoginService{

    @Autowired
    private LoginRepository repository;
    @Override
    public ResponseEntity<?> login(LoginRequestDto login) {
        if(!repository.existsByUsername(login.getUserName())){
            return new ResponseEntity<>("Invalid UserName", HttpStatus.UNAUTHORIZED);
        }
        LoginTable user = repository.findByUsername(login.getUserName());
        if(!user.getPassword().equals(login.getPassword())){
            return new ResponseEntity<>("Invalid Password", HttpStatus.UNAUTHORIZED);

        }

        return new ResponseEntity<>("welcome!!",HttpStatus.OK );
    }
}

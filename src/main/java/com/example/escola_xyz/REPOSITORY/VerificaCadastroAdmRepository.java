package com.example.escola_xyz.REPOSITORY;

import org.springframework.data.repository.CrudRepository;

import com.example.escola_xyz.MODEL.VerificaCadastroAdm;



public interface VerificaCadastroAdmRepository extends CrudRepository<VerificaCadastroAdm, String>{
    VerificaCadastroAdm  findByCpf(String cpf);

    
}
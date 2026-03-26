package com.example.escola_xyz.REPOSITORY;

import com.example.escola_xyz.MODEL.Administrador;

import org.springframework.data.repository.CrudRepository;

public interface AdministradorRepository extends
CrudRepository<Administrador, String>{
    //se precisar criar algum método de busca no banco eu crio aqui

    Administrador findByCpf(String cpf); //busca pelo cpf no banco
}

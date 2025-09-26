package com.example.demo.repository;

import com.example.demo.model.TipoEmpresa;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Empresa;

import java.util.List;
import java.util.Optional;

public interface EmpresasRepository extends JpaRepository<Empresa, Long>{


    List<Empresa> findByNomeFantasiaContainingIgnoreCase(String nome);

    List<Empresa> findByCnpj(String cnpj);

    List<Empresa> findByRazaoSocialContainingIgnoreCase(String razao);

    List<Empresa> findAllByTipo(TipoEmpresa tipo);
}

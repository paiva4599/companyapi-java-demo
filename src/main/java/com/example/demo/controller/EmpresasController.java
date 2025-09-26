package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import com.example.demo.model.TipoEmpresa;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Empresa;
import com.example.demo.repository.EmpresasRepository;



@RestController
@RequestMapping("/empresas")
public class EmpresasController {
	
	@Autowired
	EmpresasRepository empresaRepository;
	
	@GetMapping
	public List<Empresa> getAll() {
		return empresaRepository.findAll();
	}

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id){
        if (!empresaRepository.existsById(id)) {
            return ResponseEntity
                    .status(404)
                    .body("{\"message\": \"Empresa não encontrada.\"}");
        }

        Optional<Empresa> empresa = empresaRepository.findById(id);
        return ResponseEntity
                .ok(empresa);
    }

    @GetMapping("/nome/{nome}")
    public ResponseEntity<?> getByNomeFantasia(@PathVariable String nome) {
        List<Empresa> empresas = empresaRepository.findByNomeFantasiaContainingIgnoreCase(nome);
        if (empresas.isEmpty()) {
            return ResponseEntity
                    .status(404)
                    .body("{\"message\": \"Nenhuma empresa encontrada com o nome informado.\"}");
        }
        return ResponseEntity.ok(empresas);
    }

    @GetMapping("/cnpj/{cnpj}")
    public ResponseEntity<?> getByCnpj(@PathVariable String cnpj) {
        List<Empresa> empresas = empresaRepository.findByCnpj(cnpj);
        if (empresas.isEmpty()) {
            return ResponseEntity
                    .status(404)
                    .body("{\"message\": \"Nenhuma empresa encontrada com o CNPJ informado.\"}");
        }
        return ResponseEntity.ok(empresas);
    }

    @GetMapping("/razao/{razao}")
    public ResponseEntity<?> getByRazaoSocial(@PathVariable String razao) {
        List<Empresa> empresas = empresaRepository.findByRazaoSocialContainingIgnoreCase(razao);
        if (empresas.isEmpty()) {
            return ResponseEntity
                    .status(404)
                    .body("{\"message\": \"Nenhuma empresa encontrada com a razão social informada.\"}");
        }
        return ResponseEntity.ok(empresas);
    }

    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<?> getByTipo(@PathVariable TipoEmpresa tipo) {
        List<Empresa> empresas = empresaRepository.findAllByTipo(tipo);
        if (empresas.isEmpty()) {
            return ResponseEntity
                    .status(404)
                    .body("{\"message\": \"Nenhuma empresa encontrada para o tipo informado.\"}");
        }
        return ResponseEntity.ok(empresas);
    }
	
	@PostMapping
	public ResponseEntity<Empresa> postEmpresa(@RequestBody Empresa empresa) {
		Empresa savedEmpresa = empresaRepository.save(empresa);
        return ResponseEntity
                .status(201)
                .body(savedEmpresa);
	}

    @PutMapping("/{id}")
    public ResponseEntity<?> updateEmpresa(@PathVariable Long id, @RequestBody Empresa newEmpresa) {
        if (!empresaRepository.existsById(id)) {
            return ResponseEntity
                    .status(404)
                    .body("{\"message\": \"Empresa não encontrada.\"}");
        }

        newEmpresa.setId(id);
        Empresa updatedEmpresa = empresaRepository.save(newEmpresa);

        return ResponseEntity
                .ok(updatedEmpresa);
    }

    @PatchMapping("/{id}/razao")
    public ResponseEntity<?> updateRazaoSocial(@PathVariable Long id, @RequestBody String newRazaoSocial){
        if (!empresaRepository.existsById(id)) {
            return ResponseEntity
                    .status(404)
                    .body("{\"message\": \"Empresa não encontrada.\"}");
        }

        Empresa newEmpresa = empresaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Empresa não encontrada"));

        newEmpresa.setRazaoSocial(newRazaoSocial);
        Empresa updatedEmpresa = empresaRepository.save(newEmpresa);

        return ResponseEntity
                .ok(updatedEmpresa);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmpresa(@PathVariable Long id){
        if (!empresaRepository.existsById(id)) {
            return ResponseEntity
                    .status(404)
                    .body("{\"message\": \"Empresa não encontrada.\"}");
        }

        empresaRepository.deleteById(id);

        return ResponseEntity
                .ok()
                .body("{\"message\": \"Empresa removida com sucesso.\"}");
    }
}

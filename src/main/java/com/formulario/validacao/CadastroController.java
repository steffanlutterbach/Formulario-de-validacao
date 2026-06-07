package com.formulario.validacao;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/cadastros")
public class CadastroController {

    private final CadastroRepository repository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public CadastroController(CadastroRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> salvar(@RequestBody CadastroRequest request) {
        if (request.getSenha() == null || request.getSenha().isBlank()) {
            return ResponseEntity.badRequest().body(Map.of(
                    "mensagem", "Senha obrigatoria"
            ));
        }

        Cadastro cadastro = new Cadastro();
        cadastro.setNome(request.getNome());
        cadastro.setSobrenome(request.getSobrenome());
        cadastro.setRa(request.getRa());
        cadastro.setIdade(request.getIdade());
        cadastro.setCpf(request.getCpf());
        cadastro.setEmail(request.getEmail());
        cadastro.setTelefone(request.getTelefone());
        cadastro.setCep(request.getCep());
        cadastro.setGenero(request.getGenero());
        cadastro.setSenhaHash(passwordEncoder.encode(request.getSenha()));

        Cadastro cadastroSalvo = repository.save(cadastro);

        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "mensagem", "Cadastro salvo com sucesso",
                "id", cadastroSalvo.getId()
        ));
    }

}

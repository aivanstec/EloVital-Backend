package com.br.elovital_backend.service;

import com.br.elovital_backend.config.JwtUtil;
import com.br.elovital_backend.dto.*;
import com.br.elovital_backend.entity.*;
import com.br.elovital_backend.exception.CredenciaisInvalidas;
import com.br.elovital_backend.exception.RecursoException;
import com.br.elovital_backend.exception.RegraNegocio;
import com.br.elovital_backend.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final MedicoRepository medicoRepository;
    private final PacienteRepository pacienteRepository;
    private final EspecialidadeRepository especialidadeRepository;
    private final UnidadeSaudeRepository unidadeSaudeRepository;
    private final EnderecoRepository enderecoRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public LoginResponse login(LoginRequest request) {
        Usuario usuario = usuarioRepository.findByEmail(request.login())
                .orElseGet(() -> usuarioRepository.findByCpf(request.login())
                        .orElseThrow(() -> new RecursoException("Usuário não encontrado")));

        if (!passwordEncoder.matches(request.senha(), usuario.getSenha())) {
            throw new CredenciaisInvalidas("Senha inválida!");
        }

        TipoUsuario tipo = medicoRepository.existsById(usuario.getId()) ? TipoUsuario.MEDICO : TipoUsuario.PACIENTE;
        String token = jwtUtil.gerarToken(usuario.getEmail(), tipo.name());

        return new LoginResponse(token, tipo, usuario.getNome());
    }

    public MedicoResponse cadastrarMedico(MedicoCadastroRequest request) {
        if (usuarioRepository.existsByEmail(request.email())) throw new RegraNegocio("E-mail já cadastrado!");
        if (usuarioRepository.existsByCpf(request.cpf())) throw new RegraNegocio("CPF já cadastrado!");
        if (medicoRepository.existsByCrm(request.crm())) throw new RegraNegocio("CRM já cadastrado!");

        Especialidade especialidade = especialidadeRepository.findById(request.especialidade())
                .orElseThrow(() -> new RecursoException("Especialidade não encontrada!"));

        UnidadeSaude unidadeSaude = (request.unidadeSaude() != null)
                ? unidadeSaudeRepository.findById(request.unidadeSaude()).orElse(null) : null;

        Endereco endereco = (request.endereco() != null) ? enderecoRepository.findById(request.endereco()).orElseThrow(() -> new RecursoException("Endereço não encontrado!"))
                : null;

        Medico medico = new Medico();
        medico.setNome(request.nome());
        medico.setCpf(request.cpf());
        medico.setEmail(request.email());
        medico.setSenha(passwordEncoder.encode(request.senha()));
        medico.setTelefone(request.telefone());
        medico.setDataNascimento(request.dataNascimento());
        medico.setCrm(request.crm());
        medico.setEspecialidade(especialidade);
        medico.setUnidadeSaude(unidadeSaude);
        medico.setEndereco(endereco);

        return MedicoResponse.fromEntity(medicoRepository.save(medico));
    }

    public PacienteResponse cadastrarPaciente(PacienteCadastroRequest request) {
        if (usuarioRepository.existsByEmail(request.email())) throw new RegraNegocio("E-mail já cadastrado!");
        if (usuarioRepository.existsByCpf(request.cpf())) throw new RegraNegocio("CPF já cadastrado!");

        Endereco endereco = (request.endereco() != null)
                ? enderecoRepository.findById(request.endereco())
                .orElseThrow(() -> new RecursoException("Endereço não encontrado!"))
                : null;

        Paciente paciente = new Paciente();
        paciente.setNome(request.nome());
        paciente.setCpf(request.cpf());
        paciente.setEmail(request.email());
        paciente.setSenha(passwordEncoder.encode(request.senha()));
        paciente.setTelefone(request.telefone());
        paciente.setDataNascimento(request.dataNascimento());
        paciente.setEndereco(endereco);

        return PacienteResponse.fromEntity(pacienteRepository.save(paciente));
    }

    public void alterarSenha(Long id, AlterarSenhaRequest request) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoException("Usuário não encontrado!"));

        if (!passwordEncoder.matches(request.senhaAtual(), usuario.getSenha())) {
            throw new CredenciaisInvalidas("Senha atual incorreta!");
        }

        usuario.setSenha(passwordEncoder.encode(request.novaSenha()));
        usuarioRepository.save(usuario);
    }
}
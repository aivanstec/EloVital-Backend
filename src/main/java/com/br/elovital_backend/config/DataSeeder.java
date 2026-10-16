package com.br.elovital_backend.config;

import com.br.elovital_backend.entity.*;
import com.br.elovital_backend.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final EspecialidadeRepository especialidadeRepository;
    private final EstadoRepository estadoRepository;
    private final CidadeRepository cidadeRepository;

    @Override
    public void run(String... args) throws Exception {
        seedEspecialidades();
        seedEstados();
        seedCidades();
    }

    private void seedEspecialidades() {
        if (especialidadeRepository.count() == 0) {
            especialidadeRepository.save(new Especialidade("CG001", "Clínico Geral"));
            especialidadeRepository.save(new Especialidade("CD001", "Cardiologia"));
            especialidadeRepository.save(new Especialidade("GN001", "Ginecologista"));
            especialidadeRepository.save(new Especialidade("NR001", "Neurologista"));
            especialidadeRepository.save(new Especialidade("PD001", "Pediatra"));
            especialidadeRepository.save(new Especialidade("PS001", "Psicólogo"));
            especialidadeRepository.save(new Especialidade("RD001", "Radiologista"));
            especialidadeRepository.save(new Especialidade("OT001", "Ortopedista"));
        }
    }

    private void seedEstados() {
        if (estadoRepository.count() == 0) {
            estadoRepository.save(new Estado(null, "SP", "São Paulo"));
            estadoRepository.save(new Estado(null, "RJ", "Rio de Janeiro"));
            estadoRepository.save(new Estado(null, "MG", "Minas Gerais"));
            estadoRepository.save(new Estado(null, "RS", "Rio Grande do Sul"));
            estadoRepository.save(new Estado(null, "PR", "Paraná"));
        }
    }

    private void seedCidades() {
        if (cidadeRepository.count() == 0) {
            Estado sp = estadoRepository.findByUf("SP").orElseThrow(() -> new RuntimeException("Estado SP não encontrado"));

            cidadeRepository.save(new Cidade(null, "São Paulo", sp));
            cidadeRepository.save(new Cidade(null, "Campinas", sp));
            cidadeRepository.save(new Cidade(null, "Assis", sp));
            cidadeRepository.save(new Cidade(null, "Santos", sp));
        }
    }
}

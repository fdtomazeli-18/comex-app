package br.com.alura.comex.service;

import br.com.alura.comex.dto.ClienteCreateDto;
import br.com.alura.comex.dto.ClienteResponseDto;
import br.com.alura.comex.exception.EntidadeNaoEncontradaException;
import br.com.alura.comex.exception.UsuarioJaExisteException; // Reutilizando a exceção
import br.com.alura.comex.mapper.ClienteMapper;
import br.com.alura.comex.model.Cliente;
import br.com.alura.comex.repository.ClienteRepository;
import br.com.alura.comex.repository.UsuarioRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private UsuarioRepository usuarioRepository; // Para verificar se o email já existe

    @Autowired
    private ClienteMapper clienteMapper;

    public ClienteResponseDto criar(ClienteCreateDto dto) {
        log.info("Iniciando cadastro de cliente para o email: {}", dto.getEmail());

        if (usuarioRepository.existsByEmail(dto.getEmail())) {
            throw new UsuarioJaExisteException("Já existe um usuário cadastrado com o email: " + dto.getEmail());
        }

        if (clienteRepository.existsByCpf(dto.getCpf())) {
            throw new RuntimeException("Já existe um cliente cadastrado com o CPF: " + dto.getCpf());
        }

        Cliente cliente = clienteMapper.toEntity(dto);
        Cliente clienteSalvo = clienteRepository.save(cliente);

        log.info("Cliente e usuário associado criados com sucesso. ID do Cliente: {}", clienteSalvo.getId());
        return clienteMapper.toResponseDto(clienteSalvo);
    }

    public List<ClienteResponseDto> listarTodos() {
        log.info("Listando todos os clientes ativos");
        return clienteRepository.findByAtivo(true).stream()
                .map(clienteMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    public ClienteResponseDto buscarPorId(Long id) {
        log.info("Buscando cliente por ID: {}", id);
        Cliente cliente = clienteRepository.findByIdAndAtivo(id, true)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Cliente não encontrado com ID: " + id));
        return clienteMapper.toResponseDto(cliente);
    }

}
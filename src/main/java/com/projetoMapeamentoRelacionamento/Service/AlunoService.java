package com.projetoMapeamentoRelacionamento.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.projetoMapeamentoRelacionamento.Entity.Aluno;
import com.projetoMapeamentoRelacionamento.Repository.AlunoRepository;

@Service
public class AlunoService {
	
	final private AlunoRepository alunoRepository;

	public AlunoService(AlunoRepository alunoRepository) {
		this.alunoRepository = alunoRepository;
	}

	public List<Aluno> buscarTodosAluno() {
		return alunoRepository.findAll();
	}

	public Aluno buscarAlunoPorId(Long id) {
		Optional<Aluno> Aluno = alunoRepository.findById(id);
		return Aluno.orElse(null);
	}

	public Aluno salvarAluno(Aluno atAluno) {
		return alunoRepository.save(atAluno);
	}

	public Aluno atualizarAluno(Long id, Aluno atAluno) {
		Optional<Aluno> exeAluno = alunoRepository.findById(id);
		if (exeAluno.isPresent()) {
			atAluno.setId(id);
			return alunoRepository.save(atAluno);
		} else {
			return null;
		}
	}

	public Boolean apagarAluno(Long id) {
		Optional<Aluno> exeAluno = alunoRepository.findById(id);
		if (exeAluno.isPresent()) {
			alunoRepository.deleteById(id);
			return true;
		}
		return false;
	}
	
	//Query Method 
	public List<Aluno> buscarAlunosPorCidade(String cidade) {
		return alunoRepository.findByCidade(cidade);
	}
}
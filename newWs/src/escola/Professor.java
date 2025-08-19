package escola;

import java.util.ArrayList;

public class Professor extends Pessoa {
	private String formacaoAcademica;
	private double salario;
	ArrayList<Disciplina> disciplinas;
	ArrayList<Turma> turmas;
	
	public Professor() {
		disciplinas = new ArrayList<Disciplina>();
	}
	public void adicionarDisciplina(Disciplina disciplina) {
		disciplinas.add(disciplina);
	}
	public int quantidadeDisciplina() {
		return disciplinas.size();
	}
	public void removerDisciplina(Disciplina disciplina) {
		disciplinas.remove(disciplina);
	}
	public Disciplina getDisciplina(int posicao) {
		return disciplinas.get(posicao);
		
	}
	
	public void setFormacaoAcademica(String formacaoAcademica) {
		this.formacaoAcademica = formacaoAcademica;
	}
	public String getFormacaoAcademica() {
		return formacaoAcademica;
	}
	public void setSalario(Double salario) {
		this.salario = salario;
	}
	public double getSalario() {
		return salario;
	}
	
	
	void aplicarAvaliacao() {
		
	}

}

package escola;

import java.util.Date;

public class Aluno extends Pessoa{
	private Date dataNascimento;
	private Turma turma;
	
	public void setDataNascimento(Date dataNascimento) {
		this.dataNascimento = dataNascimento;
	}
	public Date getDataNascimento() {
		return dataNascimento;
	}
	public void setTurma(Turma turma) {
		this.turma = turma;
	}
	public Turma getTurma() {
		return turma;
	}
	
	
	void realizarAvaliacao() {
		
	}
}



package newWs;

import java.util.Date;

import escola.Aluno;
import escola.Turma;

public class AssociacaoParaUm {

	public static void main(String[] args) {
		Turma turma1 = new Turma();
		turma1.setAno(1);
		turma1.setSigla("1A");
		
		Aluno aluno1 = new Aluno();
		aluno1.setNome("Paulin");
		aluno1.setMatricula(123);
		aluno1.setDataNascimento(new Date());
		aluno1.setTurma(turma1);
		turma1.adicionarAluno(aluno1);
		
		Aluno aluno2 = new Aluno();
		aluno2.setNome("Pedrin");
		aluno2.setMatricula(321);
		aluno2.setDataNascimento(new Date());
		aluno2.setTurma(turma1);
		turma1.adicionarAluno(aluno2);
		
		System.out.println(aluno1.getTurma().getSigla());

		System.out.println("Alunos da turma");
			for(int i = 0; i < turma1.quantidadeAlunos(); i++) {
				System.out.println(turma1.getAluno(i).getNome());
			}
		
	
	}

}

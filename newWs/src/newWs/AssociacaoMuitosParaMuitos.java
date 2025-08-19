package newWs;

import escola.Disciplina;
import escola.Professor;

public class AssociacaoMuitosParaMuitos {

	public static void main(String[] args) {
		
		Disciplina disciplina1 = new Disciplina();
		disciplina1.setCargaHoraria(80);
		disciplina1.setNome("Matemática");

		
		Disciplina disciplina2 = new Disciplina();
		disciplina2.setCargaHoraria(80);
		disciplina2.setNome("Gramática");
		
		Professor professor1 = new Professor();
		professor1.setNome("Ronan");
		professor1.setMatricula(132);
		professor1.setFormacaoAcademica("Licenciado");
		professor1.setSalario(10.00);
		
		Professor professor2 = new Professor();
		professor2.setNome("Gabriel");
		professor2.setMatricula(123);
		professor2.setFormacaoAcademica("Licenciado");
		professor2.setSalario(25.00);
		
		//Relacao Ronan com matematica
		professor1.adicionarDisciplina(disciplina1);
		disciplina1.adicionarProfessor(professor1);
		
		//Relacao Ronan com portugues
		professor1.adicionarDisciplina(disciplina2);
		disciplina2.adicionarProfessor(professor1);
		
		professor2.adicionarDisciplina(disciplina1);
		disciplina1.adicionarProfessor(professor2);
		
		professor2.adicionarDisciplina(disciplina2);
		disciplina2.adicionarProfessor(professor2);
		
		//Listar as disciplinas 
		
		System.out.println("Disciplinas professor Ronan: ");
		for(int i = 0; i < professor1.quantidadeDisciplina(); i++) {
				System.out.println( professor1.getDisciplina(i).getNome());
		}
		
		//Listar professores 
		System.out.println("Professores de Português: ");
		for(int i = 0; i < disciplina2.quantidadeProfessores(); i++ ) {
			System.out.println(disciplina2.getProfessor(i).getNome());
			
		}
	}

}

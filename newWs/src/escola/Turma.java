package escola;

import java.util.ArrayList;

public class Turma {

		private String sigla;
		private int ano;
		private ArrayList<Aluno> alunos;
		
		private ArrayList<Professor> professores;
		
		private ArrayList<Disciplina> disciplinas;
		
		public Turma() {
			alunos = new ArrayList<Aluno>();
		}
		
		public void setSigla(String sigla) {
			this.sigla = sigla;
		}
		public String getSigla() {
			return sigla;
		}
		public void setAno(int ano) {
			this.ano = ano;
		}
		public int getAno() {
			return ano;
		}
		
		
		
		public void adicionarAluno(Aluno aluno) {
			alunos.add(aluno);
		}
		public void removerAluno(Aluno aluno) {
			alunos.remove(aluno);
		}
		public int quantidadeAlunos() {
			return alunos.size();		
			}
		
		public Aluno getAluno(int posicao) {
			return alunos.get(posicao);
			
		}
}

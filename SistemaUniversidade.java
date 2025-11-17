import java.util.*;
import classes.*;
import dao.*;

public class SistemaUniversidade {
    private Scanner sc = new Scanner(System.in);
    private EstudanteDAO estudanteDao = new EstudanteDAO();
    private ProfessorDAO professorDAO = new ProfessorDAO();
    private CursoDAO cursoDAO = new CursoDAO();
    private MatriculaDAO matriculaDAO = new MatriculaDAO(); // novo

    public static void main(String[] args) {
        new SistemaUniversidade().run();
    }

    private void run() {
        while(true) {
            System.out.println("\n=== Sistema Universitário ===");
            System.out.println("1 - Gerenciar Alunos");
            System.out.println("2 - Gerenciar Professores");
            System.out.println("3 - Gerenciar Cursos");
            System.out.println("4 - Gerenciar Matrículas"); // novo
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            String opt = sc.nextLine();

            switch (opt) {
                case "1" : gerenciarEstudantes(); break;
                case "2" : gerenciarProfessores(); break;
                case "3" : gerenciarCursos(); break;
                case "4" : gerenciarMatriculas(); break; // novo
                case "0" : {System.out.println("Encerrando."); return;}
                default : System.out.println("Opção Inválida!"); break;
            }
        }
    }

    private void gerenciarEstudantes() {
        while(true) {
            System.out.println("\n=== Gerenciamento de Alunos ===");
            System.out.println("1 - Cadastrar ");
            System.out.println("2 - Listar");
            System.out.println("3 - Modificar");
            System.out.println("4 - Remover");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            String opc = sc.nextLine();

            switch (opc) {
                case "1" : {
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Matrícula: ");
                    String mat = sc.nextLine();
                    Estudante e = new Estudante(0, nome, email, mat);
                    estudanteDao.salvar(e);
                    System.out.println("Aluno cadastrado!");
                    break;
                }
                case "2" : {
                    System.out.println("\nAlunos cadastrados:");
                    List<Estudante> lista = estudanteDao.listar();
                    if (lista.isEmpty()) System.out.println("Nenhum aluno encontrado.");
                    for(Estudante a : lista) System.out.println(a);
                    break;
                }
                case "3" : {
                    System.out.print("ID do aluno a modificar: ");
                    int id = lerInt();
                    Estudante existente = findEstudanteById(id);
                    if (existente == null) { System.out.println("Aluno não encontrado."); break; }
                    System.out.print("Nome ("+existente.getNome()+"): ");
                    String nome = sc.nextLine();
                    if (nome.isBlank()) nome = existente.getNome();
                    System.out.print("Email ("+existente.getEmail()+"): ");
                    String email = sc.nextLine();
                    if (email.isBlank()) email = existente.getEmail();
                    System.out.print("Matrícula ("+existente.getMatricula()+"): ");
                    String mat = sc.nextLine();
                    if (mat.isBlank()) mat = existente.getMatricula();
                    Estudante e = new Estudante(id, nome, email, mat);
                    estudanteDao.atualizar(e);
                    System.out.println("Aluno atualizado.");
                    break;
                }
                case "4" : {
                    System.out.print("ID do aluno a remover: ");
                    int id = lerInt();
                    Estudante existente = findEstudanteById(id);
                    if (existente == null) { System.out.println("Aluno não encontrado."); break; }
                    estudanteDao.deletar(id);
                    System.out.println("Aluno removido.");
                    break;
                }
                case "0" : return;
                default : System.out.println("Opção inválida!"); break;
            }
        }
    }

    private void gerenciarProfessores() {
        while(true) {
            System.out.println("\n=== Gerenciamento de Professores ===");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("3 - Modificar");
            System.out.println("4 - Remover");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            String opc = sc.nextLine();

            switch (opc) {
                case "1": {
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Departamento: ");
                    String dept = sc.nextLine();
                    Professor p = new Professor(0, nome, email, dept);
                    professorDAO.salvar(p);
                    System.out.println("Professor cadastrado.");
                    break;
                }
                case "2": {
                    System.out.println("\nProfessores cadastrados:");
                    List<Professor> lista = professorDAO.listar();
                    if (lista.isEmpty()) System.out.println("Nenhum professor encontrado.");
                    for (Professor p : lista) System.out.println(p);
                    break;
                }
                case "3": {
                    System.out.print("ID do professor a modificar: ");
                    int id = lerInt();
                    Professor existente = findProfessorById(id);
                    if (existente == null) { System.out.println("Professor não encontrado."); break; }
                    System.out.print("Nome ("+existente.getNome()+"): ");
                    String nome = sc.nextLine();
                    if (nome.isBlank()) nome = existente.getNome();
                    System.out.print("Email ("+existente.getEmail()+"): ");
                    String email = sc.nextLine();
                    if (email.isBlank()) email = existente.getEmail();
                    System.out.print("Departamento ("+existente.getDepartamento()+"): ");
                    String dept = sc.nextLine();
                    if (dept.isBlank()) dept = existente.getDepartamento();
                    Professor p = new Professor(id, nome, email, dept);
                    professorDAO.atualizar(p);
                    System.out.println("Professor atualizado.");
                    break;
                }
                case "4": {
                    System.out.print("ID do professor a remover: ");
                    int id = lerInt();
                    Professor existente = findProfessorById(id);
                    if (existente == null) { System.out.println("Professor não encontrado."); break; }
                    // opcional: checar se há cursos vinculados (não implementado aqui)
                    professorDAO.deletar(id);
                    System.out.println("Professor removido.");
                    break;
                }
                case "0": return;
                default: System.out.println("Opção inválida!"); break;
            }
        }
    }

    private void gerenciarCursos() {
        while(true) {
            System.out.println("\n=== Gerenciamento de Cursos ===");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("3 - Modificar");
            System.out.println("4 - Remover");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            String opc = sc.nextLine();

            switch (opc) {
                case "1": {
                    List<Professor> profs = professorDAO.listar();
                    if (profs.isEmpty()) {
                        System.out.println("Nenhum professor cadastrado. Cadastre um professor antes de criar um curso.");
                        break;
                    }
                    System.out.print("Código: ");
                    String codigo = sc.nextLine();
                    System.out.print("Nome do curso: ");
                    String nome = sc.nextLine();
                    System.out.println("\nProfessores disponíveis:");
                    for (Professor p : profs) System.out.println(p);
                    System.out.print("Digite o ID do professor responsável: ");
                    int pid = lerInt();
                    Professor prof = findProfessorById(pid);
                    if (prof == null) { System.out.println("Professor não encontrado. Operação cancelada."); break; }
                    Curso c = new Curso(0, codigo, nome, prof);
                    cursoDAO.salvar(c);
                    System.out.println("Curso cadastrado.");
                    break;
                }
                case "2": {
                    System.out.println("\nCursos cadastrados:");
                    List<Curso> lista = cursoDAO.listar();
                    if (lista.isEmpty()) System.out.println("Nenhum curso encontrado.");
                    for (Curso c : lista) System.out.println(c);
                    break;
                }
                case "3": {
                    System.out.print("ID do curso a modificar: ");
                    int id = lerInt();
                    Curso existente = findCursoById(id);
                    if (existente == null) { System.out.println("Curso não encontrado."); break; }
                    System.out.print("Código ("+existente.getCodigo()+"): ");
                    String codigo = sc.nextLine();
                    if (codigo.isBlank()) codigo = existente.getCodigo();
                    System.out.print("Nome ("+existente.getNome()+"): ");
                    String nome = sc.nextLine();
                    if (nome.isBlank()) nome = existente.getNome();
                    List<Professor> profs = professorDAO.listar();
                    if (profs.isEmpty()) { System.out.println("Nenhum professor cadastrado. Cadastre um professor primeiro."); break; }
                    System.out.println("\nProfessores disponíveis:");
                    for (Professor p : profs) System.out.println(p);
                    System.out.print("Digite o ID do professor responsável: ");
                    int pid = lerInt();
                    Professor prof = findProfessorById(pid);
                    if (prof == null) { System.out.println("Professor não encontrado. Operação cancelada."); break; }
                    Curso c = new Curso(id, codigo, nome, prof);
                    cursoDAO.atualizar(c);
                    System.out.println("Curso atualizado.");
                    break;
                }
                case "4": {
                    System.out.print("ID do curso a remover: ");
                    int id = lerInt();
                    Curso existente = findCursoById(id);
                    if (existente == null) { System.out.println("Curso não encontrado."); break; }
                    cursoDAO.deletar(id);
                    System.out.println("Curso removido.");
                    break;
                }
                case "0": return;
                default: System.out.println("Opção inválida!"); break;
            }
        }
    }

    private void gerenciarMatriculas() {
        while (true) {
            System.out.println("\n=== Gerenciamento de Matrículas ===");
            System.out.println("1 - Cadastrar matrícula");
            System.out.println("2 - Listar todas as matrículas");
            System.out.println("3 - Listar matrículas por estudante");
            System.out.println("4 - Listar matrículas por curso");
            System.out.println("5 - Remover matrícula por ID");
            System.out.println("6 - Remover matrícula por estudante e curso");
            System.out.println("0 - Voltar");
            System.out.print("Escolha: ");
            String opc = sc.nextLine();

            switch (opc) {
                case "1": {
                    List<Estudante> alunos = estudanteDao.listar();
                    List<Curso> cursos = cursoDAO.listar();
                    if (alunos.isEmpty()) { System.out.println("Nenhum aluno cadastrado."); break; }
                    if (cursos.isEmpty()) { System.out.println("Nenhum curso cadastrado."); break; }

                    System.out.println("\nAlunos:");
                    for (Estudante e : alunos) System.out.println(e);
                    System.out.print("ID do estudante: ");
                    int eid = lerInt();
                    Estudante est = findEstudanteById(eid);
                    if (est == null) { System.out.println("Estudante não encontrado."); break; }

                    System.out.println("\nCursos:");
                    for (Curso c : cursos) System.out.println(c);
                    System.out.print("ID do curso: ");
                    int cid = lerInt();
                    Curso cur = findCursoById(cid);
                    if (cur == null) { System.out.println("Curso não encontrado."); break; }

                    if (matriculaDAO.existeMatricula(eid, cid)) {
                        System.out.println("Matrícula já existe para esse estudante neste curso.");
                        break;
                    }

                    Matricula m = new Matricula(est, cur);
                    matriculaDAO.salvar(m);
                    System.out.println("Matrícula cadastrada. ID = " + m.getId());
                    break;
                }
                case "2": {
                    List<Matricula> lista = matriculaDAO.listar();
                    if (lista.isEmpty()) System.out.println("Nenhuma matrícula encontrada.");
                    for (Matricula m : lista) System.out.println(m);
                    break;
                }
                case "3": {
                    System.out.print("ID do estudante: ");
                    int eid = lerInt();
                    Estudante est = findEstudanteById(eid);
                    if (est == null) { System.out.println("Estudante não encontrado."); break; }
                    List<Matricula> lista = matriculaDAO.listarPorEstudante(eid);
                    if (lista.isEmpty()) System.out.println("Nenhuma matrícula encontrada para esse estudante.");
                    for (Matricula m : lista) System.out.println(m);
                    break;
                }
                case "4": {
                    System.out.print("ID do curso: ");
                    int cid = lerInt();
                    Curso cur = findCursoById(cid);
                    if (cur == null) { System.out.println("Curso não encontrado."); break; }
                    List<Matricula> lista = matriculaDAO.listarPorCurso(cid);
                    if (lista.isEmpty()) System.out.println("Nenhuma matrícula encontrada para esse curso.");
                    for (Matricula m : lista) System.out.println(m);
                    break;
                }
                case "5": {
                    System.out.print("ID da matrícula a remover: ");
                    int mid = lerInt();
                    Matricula existente = findMatriculaById(mid);
                    if (existente == null) { System.out.println("Matrícula não encontrada."); break; }
                    matriculaDAO.deletar(mid);
                    System.out.println("Matrícula removida.");
                    break;
                }
                case "6": {
                    System.out.print("ID do estudante: ");
                    int eid2 = lerInt();
                    System.out.print("ID do curso: ");
                    int cid2 = lerInt();
                    if (!matriculaDAO.existeMatricula(eid2, cid2)) { System.out.println("Matrícula não encontrada."); break; }
                    matriculaDAO.deletarPorEstudanteECurso(eid2, cid2);
                    System.out.println("Matrícula removida.");
                    break;
                }
                case "0": return;
                default: System.out.println("Opção inválida!"); break;
            }
        }
    }

    private int lerInt() {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (Exception ex) {
            return -1;
        }
    }

    private Estudante findEstudanteById(int id) {
        if (id <= 0) return null;
        for (Estudante e : estudanteDao.listar()) if (e.getId() == id) return e;
        return null;
    }

    private Professor findProfessorById(int id) {
        if (id <= 0) return null;
        for (Professor p : professorDAO.listar()) if (p.getId() == id) return p;
        return null;
    }

    private Curso findCursoById(int id) {
        if (id <= 0) return null;
        for (Curso c : cursoDAO.listar()) if (c.getId() == id) return c;
        return null;
    }

    private Matricula findMatriculaById(int id) {
        if (id <= 0) return null;
        for (Matricula m : matriculaDAO.listar()) if (m.getId() == id) return m;
        return null;
    }
}
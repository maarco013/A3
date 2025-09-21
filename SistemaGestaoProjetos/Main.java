import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

// ======================= ENUMS =======================

//  perfis de usuário
enum TipoPerfil {
    ADMINISTRADOR,
    GERENTE,
    COLABORADOR
}

//  status de projeto
enum StatusProjeto {
    PLANEJADO,
    EM_ANDAMENTO,
    CONCLUIDO,
    CANCELADO
}

// ======================= CLASSES =======================

// Classe do Usuário
class Usuario {
    private String nomeCompleto;
    private String cpf;
    private String email;
    private String login;
    private String senha;
    private TipoPerfil perfil;

    public Usuario(String nomeCompleto, String cpf, String email, String senha, TipoPerfil perfil) {
        this.nomeCompleto = nomeCompleto;
        this.cpf = cpf;
        this.email = email;
        this.senha = senha;
        this.perfil = perfil;
        this.login = gerarLogin(cpf);
    }

    private String gerarLogin(String cpf) {
        Random random = new Random();
        int numero = 10000 + random.nextInt(90000); // garante que o código de cada colaborador tenha 5 dígitos cada
        String ultimosCPF = cpf.substring(cpf.length() - 3);
        return numero + ultimosCPF;
    }

    public String getLogin() { return login; }
    public String getNomeCompleto() { return nomeCompleto; }
    public TipoPerfil getPerfil() { return perfil; }

    @Override
    public String toString() {
        return "Usuário{" +
                "Nome='" + nomeCompleto + '\'' +
                ", CPF='" + cpf + '\'' +
                ", Email='" + email + '\'' +
                ", Login='" + login + '\'' +
                ", Perfil=" + perfil +
                '}';
    }
}

//  gerenciar cadastro de usuários
class CadastroUsuario {
    private Scanner scanner = new Scanner(System.in);
    private List<Usuario> usuarios = new ArrayList<>();

    public Usuario cadastrarUsuario() {
        System.out.println("=== Cadastro de Usuário ===");

        System.out.print("Nome Completo: ");
        String nome = scanner.nextLine();

        System.out.print("CPF (somente números): ");
        String cpf = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        System.out.println("Selecione o tipo de perfil:");
        System.out.println("1 - Administrador");
        System.out.println("2 - Gerente");
        System.out.println("3 - Colaborador");

        int opcao = scanner.nextInt();
        scanner.nextLine(); 
        TipoPerfil perfil;
        switch (opcao) {
            case 1: perfil = TipoPerfil.ADMINISTRADOR; break;
            case 2: perfil = TipoPerfil.GERENTE; break;
            case 3: perfil = TipoPerfil.COLABORADOR; break;
            default:
                System.out.println("Opção inválida! Definido como COLABORADOR.");
                perfil = TipoPerfil.COLABORADOR;
        }

        Usuario usuario = new Usuario(nome, cpf, email, senha, perfil);
        usuarios.add(usuario);

        System.out.println("\nCadastro realizado com sucesso!");
        System.out.println(usuario);

        return usuario;
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    // usuários com perfil GERENTE
    public List<Usuario> getGerentes() {
        List<Usuario> gerentes = new ArrayList<>();
        for (Usuario u : usuarios) {
            if (u.getPerfil() == TipoPerfil.GERENTE) {
                gerentes.add(u);
            }
        }
        return gerentes;
    }
}

// ======================= CLASSES DE PROJETO =======================

// Projeto
class Projeto {
    private String nome;
    private String descricao;
    private String dataInicio;
    private String dataTermino;
    private StatusProjeto status;
    private Usuario gerenteResponsavel;

    public Projeto(String nome, String descricao, String dataInicio, String dataTermino, StatusProjeto status, Usuario gerenteResponsavel) {
        this.nome = nome;
        this.descricao = descricao;
        this.dataInicio = dataInicio;
        this.dataTermino = dataTermino;
        this.status = status;
        this.gerenteResponsavel = gerenteResponsavel;
    }

    @Override
    public String toString() {
        return "Projeto{" +
                "Nome='" + nome + '\'' +
                ", Descrição='" + descricao + '\'' +
                ", Início='" + dataInicio + '\'' +
                ", Término='" + dataTermino + '\'' +
                ", Status=" + status +
                ", Gerente='" + gerenteResponsavel.getNomeCompleto() + '\'' +
                '}';
    }
}

// Classe para gerenciar cadastro de projetos
class CadastroProjeto {
    private Scanner scanner = new Scanner(System.in);
    private List<Projeto> projetos = new ArrayList<>();

    public Projeto cadastrarProjeto(List<Usuario> gerentes) {
        System.out.println("=== Cadastro de Projeto ===");

        System.out.print("Nome do projeto: ");
        String nome = scanner.nextLine();

        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();

        System.out.print("Data de início (dd/mm/yyyy): ");
        String dataInicio = scanner.nextLine();

        System.out.print("Data de término prevista (dd/mm/yyyy): ");
        String dataTermino = scanner.nextLine();

        System.out.println("Selecione o status do projeto:");
        System.out.println("1 - Planejado");
        System.out.println("2 - Em andamento");
        System.out.println("3 - Concluído");
        System.out.println("4 - Cancelado");

        int opcaoStatus = scanner.nextInt();
        scanner.nextLine();
        StatusProjeto status;
        switch (opcaoStatus) {
            case 1: status = StatusProjeto.PLANEJADO; break;
            case 2: status = StatusProjeto.EM_ANDAMENTO; break;
            case 3: status = StatusProjeto.CONCLUIDO; break;
            case 4: status = StatusProjeto.CANCELADO; break;
            default: status = StatusProjeto.PLANEJADO;
        }

        System.out.println("Selecione o gerente responsável:");
        for (int i = 0; i < gerentes.size(); i++) {
            System.out.println((i + 1) + " - " + gerentes.get(i).getNomeCompleto());
        }
        int opcaoGerente = scanner.nextInt();
        scanner.nextLine();
        Usuario gerente = gerentes.get(opcaoGerente - 1);

        Projeto projeto = new Projeto(nome, descricao, dataInicio, dataTermino, status, gerente);
        projetos.add(projeto);

        System.out.println("\nProjeto cadastrado com sucesso!");
        System.out.println(projeto);

        return projeto;
    }

    public List<Projeto> getProjetos() {
        return projetos;
    }
}

// ======================= CLASSES DE EQUIPE =======================

// Classe Equipe
class Equipe {
    private String nome;
    private String descricao;
    private List<Usuario> membros = new ArrayList<>();

    public Equipe(String nome, String descricao, List<Usuario> membros) {
        this.nome = nome;
        this.descricao = descricao;
        this.membros = membros;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Equipe{Nome='" + nome + "', Descrição='" + descricao + "', Membros=[");
        for (Usuario u : membros) {
            sb.append(u.getNomeCompleto()).append(", ");
        }
        if (!membros.isEmpty()) sb.setLength(sb.length() - 2); // remove a última vírgula
        sb.append("]}");
        return sb.toString();
    }
}

// Classe para gerenciar cadastro de equipes
class CadastroEquipe {
    private Scanner scanner = new Scanner(System.in);
    private List<Equipe> equipes = new ArrayList<>();

    public Equipe cadastrarEquipe(List<Usuario> usuarios) {
        System.out.println("=== Cadastro de Equipe ===");

        System.out.print("Nome da equipe: ");
        String nome = scanner.nextLine();

        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();

        List<Usuario> membros = new ArrayList<>();
        System.out.println("Selecione os membros da equipe (digite 0 para finalizar):");
        for (int i = 0; i < usuarios.size(); i++) {
            System.out.println((i + 1) + " - " + usuarios.get(i).getNomeCompleto());
        }

        while (true) {
            int opcao = scanner.nextInt();
            scanner.nextLine();
            if (opcao == 0) break;
            if (opcao > 0 && opcao <= usuarios.size()) {
                membros.add(usuarios.get(opcao - 1));
            } else {
                System.out.println("Opção inválida!");
            }
        }

        Equipe equipe = new Equipe(nome, descricao, membros);
        equipes.add(equipe);

        System.out.println("\nEquipe cadastrada com sucesso!");
        System.out.println(equipe);

        return equipe;
    }

    public List<Equipe> getEquipes() {
        return equipes;
    }
}

// ======================= CLASSE PRINCIPAL =======================

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        CadastroUsuario cadastroUsuario = new CadastroUsuario();
        CadastroProjeto cadastroProjeto = new CadastroProjeto();
        CadastroEquipe cadastroEquipe = new CadastroEquipe();

        // Exemplo de fluxo
        boolean continuar = true;
        while (continuar) {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Cadastrar Usuário");
            System.out.println("2 - Cadastrar Projeto");
            System.out.println("3 - Cadastrar Equipe");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    cadastroUsuario.cadastrarUsuario();
                    break;
                case 2:
                    if (cadastroUsuario.getGerentes().isEmpty()) {
                        System.out.println("Não há gerentes cadastrados! Cadastre pelo menos um gerente primeiro.");
                    } else {
                        cadastroProjeto.cadastrarProjeto(cadastroUsuario.getGerentes());
                    }
                    break;
                case 3:
                    if (cadastroUsuario.getUsuarios().isEmpty()) {
                        System.out.println("Não há usuários cadastrados! Cadastre usuários primeiro.");
                    } else {
                        cadastroEquipe.cadastrarEquipe(cadastroUsuario.getUsuarios());
                    }
                    break;
                case 0:
                    continuar = false;
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }

        System.out.println("Programa encerrado.");
    }
}

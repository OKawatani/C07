package br.inatel.c07;

import br.inatel.c07.dao.*;
import br.inatel.c07.model.*;

import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static UsuarioDAO usuarioDAO = new UsuarioDAO();
    static RacaDAO racaDAO = new RacaDAO();
    static ClasseDAO classeDAO = new ClasseDAO();
    static TipoItemDAO tipoItemDAO = new TipoItemDAO();
    static PersonagemDAO personagemDAO = new PersonagemDAO();
    static ItemDAO itemDAO = new ItemDAO();
    static LojaDAO lojaDAO = new LojaDAO();
    static ItemDeInventarioDAO inventarioDAO = new ItemDeInventarioDAO();
    static ItemEmVendaDAO vendaDAO = new ItemEmVendaDAO();
    static ConsultasDAO consultasDAO = new ConsultasDAO();

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n=== Inventário RPG (Java + MySQL) ===");
            System.out.println("1. Usuários");
            System.out.println("2. Raças");
            System.out.println("3. Classes");
            System.out.println("4. Tipos de item");
            System.out.println("5. Personagens");
            System.out.println("6. Itens");
            System.out.println("7. Lojas");
            System.out.println("8. Inventário (Personagem x Item)");
            System.out.println("9. Itens à venda (Loja x Item)");
            System.out.println("10. Consultas com JOIN");
            System.out.println("0. Sair");
            opcao = lerInt("Opção: ");

            switch (opcao) {
                case 1 -> menuUsuario();
                case 2 -> menuRaca();
                case 3 -> menuClasse();
                case 4 -> menuTipoItem();
                case 5 -> menuPersonagem();
                case 6 -> menuItem();
                case 7 -> menuLoja();
                case 8 -> menuInventario();
                case 9 -> menuVenda();
                case 10 -> menuJoins();
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    // ---------------------------------------------------------------- menus

    static void menuUsuario() {
        switch (submenu("Usuários", null)) {
            case 1 -> mostrar(usuarioDAO.listar());
            case 2 -> mostrar(usuarioDAO.buscarPorNome(lerTexto("Nome de usuário (ou parte): ")));
            case 3 -> resultado(usuarioDAO.inserir(new Usuario(0, lerTexto("Nome de usuário: "),
                    lerTexto("E-mail: "), lerTexto("Senha: "), null)));
            case 4 -> resultado(usuarioDAO.atualizar(new Usuario(lerInt("ID do usuário: "),
                    lerTexto("Novo nome de usuário: "), lerTexto("Novo e-mail: "), lerTexto("Nova senha: "), null)));
            case 5 -> resultado(usuarioDAO.remover(lerInt("ID do usuário a remover: ")));
        }
    }

    static void menuRaca() {
        switch (submenu("Raças", null)) {
            case 1 -> mostrar(racaDAO.listar());
            case 2 -> mostrar(racaDAO.buscarPorNome(lerTexto("Nome (ou parte): ")));
            case 3 -> resultado(racaDAO.inserir(new Raca(0, lerTexto("Nome: "),
                    lerInt("Bônus de força: "), lerInt("Bônus de destreza: "))));
            case 4 -> resultado(racaDAO.atualizar(new Raca(lerInt("ID da raça: "), lerTexto("Novo nome: "),
                    lerInt("Novo bônus de força: "), lerInt("Novo bônus de destreza: "))));
            case 5 -> resultado(racaDAO.remover(lerInt("ID da raça a remover: ")));
        }
    }

    static void menuClasse() {
        switch (submenu("Classes", null)) {
            case 1 -> mostrar(classeDAO.listar());
            case 2 -> mostrar(classeDAO.buscarPorNome(lerTexto("Nome (ou parte): ")));
            case 3 -> resultado(classeDAO.inserir(new Classe(0, lerTexto("Nome: "),
                    lerTexto("Descrição: "), lerInt("Vida base: "))));
            case 4 -> resultado(classeDAO.atualizar(new Classe(lerInt("ID da classe: "), lerTexto("Novo nome: "),
                    lerTexto("Nova descrição: "), lerInt("Nova vida base: "))));
            case 5 -> resultado(classeDAO.remover(lerInt("ID da classe a remover: ")));
        }
    }

    static void menuTipoItem() {
        switch (submenu("Tipos de item", null)) {
            case 1 -> mostrar(tipoItemDAO.listar());
            case 2 -> mostrar(tipoItemDAO.buscarPorNome(lerTexto("Nome (ou parte): ")));
            case 3 -> resultado(tipoItemDAO.inserir(new TipoItem(0, lerTexto("Nome: "),
                    lerBoolean("Permite equipar? (s/n): "))));
            case 4 -> resultado(tipoItemDAO.atualizar(new TipoItem(lerInt("ID do tipo: "), lerTexto("Novo nome: "),
                    lerBoolean("Permite equipar? (s/n): "))));
            case 5 -> resultado(tipoItemDAO.remover(lerInt("ID do tipo a remover: ")));
        }
    }

    static void menuPersonagem() {
        switch (submenu("Personagens", null)) {
            case 1 -> mostrar(personagemDAO.listar());
            case 2 -> mostrar(personagemDAO.buscarPorNome(lerTexto("Nome (ou parte): ")));
            case 3 -> resultado(personagemDAO.inserir(new Personagem(0, lerInt("ID do usuário: "),
                    lerInt("ID da classe: "), lerInt("ID da raça: "), lerMentor(), lerTexto("Nome: "),
                    lerInt("Nível: "), 0, lerInt("Vida atual: "), lerDouble("Capacidade de carga: "), null)));
            case 4 -> resultado(personagemDAO.atualizar(new Personagem(lerInt("ID do personagem: "), 0, 0, 0, null,
                    lerTexto("Novo nome: "), lerInt("Novo nível: "), lerInt("Nova experiência: "),
                    lerInt("Nova vida atual: "), lerDouble("Nova capacidade de carga: "), null)));
            case 5 -> resultado(personagemDAO.remover(lerInt("ID do personagem a remover: ")));
        }
    }

    static void menuItem() {
        switch (submenu("Itens", "Reajustar o valor de TODOS os itens (UPDATE sem filtro)")) {
            case 1 -> mostrar(itemDAO.listar());
            case 2 -> mostrar(itemDAO.buscarPorRaridade(lerTexto("Raridade (comum, incomum, raro, epico, lendario): ")));
            case 3 -> resultado(itemDAO.inserir(new Item(0, lerInt("ID do tipo de item: "), lerTexto("Nome: "),
                    lerTexto("Descrição: "), lerDouble("Peso: "), lerTexto("Raridade: "), lerDouble("Valor base: "))));
            case 4 -> resultado(itemDAO.atualizar(new Item(lerInt("ID do item: "), lerInt("Novo ID do tipo: "),
                    lerTexto("Novo nome: "), lerTexto("Nova descrição: "), lerDouble("Novo peso: "),
                    lerTexto("Nova raridade: "), lerDouble("Novo valor base: "))));
            case 5 -> resultado(itemDAO.remover(lerInt("ID do item a remover: ")));
            case 6 -> System.out.println(itemDAO.reajustarTodosValores(lerDouble("Percentual (ex: 10 ou -5): "))
                    + " item(ns) atualizado(s).");
        }
    }

    static void menuLoja() {
        switch (submenu("Lojas", null)) {
            case 1 -> mostrar(lojaDAO.listar());
            case 2 -> mostrar(lojaDAO.buscarPorNome(lerTexto("Nome (ou parte): ")));
            case 3 -> resultado(lojaDAO.inserir(new Loja(0, lerTexto("Nome: "), lerTexto("Localização: "))));
            case 4 -> resultado(lojaDAO.atualizar(new Loja(lerInt("ID da loja: "), lerTexto("Novo nome: "),
                    lerTexto("Nova localização: "))));
            case 5 -> resultado(lojaDAO.remover(lerInt("ID da loja a remover: ")));
        }
    }

    static void menuInventario() {
        switch (submenu("Inventário", "Reparar TODOS os itens dos inventários (UPDATE sem filtro)")) {
            case 1 -> mostrar(inventarioDAO.listar());
            case 2 -> mostrar(inventarioDAO.buscarPorPersonagem(lerInt("ID do personagem: ")));
            case 3 -> resultado(inventarioDAO.inserir(new ItemDeInventario(lerInt("ID do personagem: "),
                    lerInt("ID do item: "), lerInt("Quantidade: "), lerBoolean("Equipado? (s/n): "),
                    lerInt("Durabilidade: "))));
            case 4 -> resultado(inventarioDAO.atualizar(new ItemDeInventario(lerInt("ID do personagem: "),
                    lerInt("ID do item: "), lerInt("Nova quantidade: "), lerBoolean("Equipado? (s/n): "),
                    lerInt("Nova durabilidade: "))));
            case 5 -> resultado(inventarioDAO.remover(lerInt("ID do personagem: "), lerInt("ID do item: ")));
            case 6 -> System.out.println(inventarioDAO.repararTodos() + " registro(s) atualizado(s).");
        }
    }

    static void menuVenda() {
        switch (submenu("Itens à venda", null)) {
            case 1 -> mostrar(vendaDAO.listar());
            case 2 -> mostrar(vendaDAO.buscarPorLoja(lerInt("ID da loja: ")));
            case 3 -> resultado(vendaDAO.inserir(new ItemEmVenda(lerInt("ID da loja: "), lerInt("ID do item: "),
                    lerDouble("Preço: "), lerInt("Quantidade em estoque: "))));
            case 4 -> resultado(vendaDAO.atualizar(new ItemEmVenda(lerInt("ID da loja: "), lerInt("ID do item: "),
                    lerDouble("Novo preço: "), lerInt("Novo estoque: "))));
            case 5 -> resultado(vendaDAO.remover(lerInt("ID da loja: "), lerInt("ID do item: ")));
        }
    }

    static void menuJoins() {
        System.out.println("\n--- Consultas com JOIN ---");
        System.out.println("1. Usuário e seu personagem (1:1)");
        System.out.println("2. Personagens com classe e raça (1:N)");
        System.out.println("3. Inventário dos personagens (N:M)");
        System.out.println("4. Itens à venda nas lojas (N:M)");
        System.out.println("0. Voltar");
        switch (lerInt("Opção: ")) {
            case 1 -> mostrar(consultasDAO.usuariosEPersonagens());
            case 2 -> mostrar(consultasDAO.personagensComClasseERaca());
            case 3 -> mostrar(consultasDAO.inventarioDosPersonagens());
            case 4 -> mostrar(consultasDAO.itensAVendaNasLojas());
        }
    }

    // ---------------------------------------------------------------- auxiliares

    // Submenu padrão do CRUD. "extra" é uma 6ª opção opcional (UPDATE sem filtro).
    static int submenu(String titulo, String extra) {
        System.out.println("\n--- " + titulo + " ---");
        System.out.println("1. Listar todos");
        System.out.println("2. Buscar por filtro");
        System.out.println("3. Inserir");
        System.out.println("4. Atualizar (por ID)");
        System.out.println("5. Remover (por ID)");
        if (extra != null) System.out.println("6. " + extra);
        System.out.println("0. Voltar");
        return lerInt("Opção: ");
    }

    static void mostrar(List<?> lista) {
        if (lista.isEmpty()) {
            System.out.println("Nenhum registro encontrado.");
        }
        for (Object o : lista) {
            System.out.println("  " + o);
        }
    }

    static void resultado(boolean ok) {
        System.out.println(ok ? "Operação realizada com sucesso." : "Nenhuma linha alterada (ID inexistente ou erro).");
    }

    static String lerTexto(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    static int lerInt(String msg) {
        while (true) {
            try {
                return Integer.parseInt(lerTexto(msg));
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro.");
            }
        }
    }

    static double lerDouble(String msg) {
        while (true) {
            try {
                return Double.parseDouble(lerTexto(msg).replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Digite um número.");
            }
        }
    }

    static boolean lerBoolean(String msg) {
        return lerTexto(msg).equalsIgnoreCase("s");
    }

    // Mentor é opcional: 0 significa "sem mentor" (NULL no banco).
    static Integer lerMentor() {
        int id = lerInt("ID do mentor (0 = nenhum): ");
        return id == 0 ? null : id;
    }
}

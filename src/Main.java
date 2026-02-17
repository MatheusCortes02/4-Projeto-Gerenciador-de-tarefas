import java.util.Scanner;
import java.util.ArrayList;
import java.util.Locale;

public class Main {


    static class Tarefa {
        String nome;
        int prazo;
        boolean concluida;

        public Tarefa(String nome, int prazo) {
            this.nome = nome;
            this.prazo = prazo;
            this.concluida = false;
        }
    }

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        ArrayList<Tarefa> tarefas = new ArrayList<>();

        int opcao = -1;

        while (opcao != 0) {

            System.out.println("\n====== GERENCIADOR DE TAREFAS ======");
            System.out.println("1 - Criar tarefa");
            System.out.println("2 - Listar tarefas");
            System.out.println("3 - Marcar como concluída");
            System.out.println("4 - Remover tarefa");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opcao: ");

            opcao = sc.nextInt();

            switch (opcao) {


                case 1:
                    System.out.println("\n====== Criar tarefa ======");

                    if (tarefas.size() < 100) {

                        sc.nextLine();

                        System.out.print("Nome da tarefa: ");
                        String nome = sc.nextLine();

                        System.out.print("Prazo (dias): ");
                        int prazo = sc.nextInt();

                        Tarefa nova = new Tarefa(nome, prazo);
                        tarefas.add(nova);

                        System.out.println("Tarefa criada com sucesso!");

                    } else {
                        System.out.println("Limite de tarefas atingido!");
                    }
                    break;


                case 2:

                    if (tarefas.isEmpty()) {
                        System.out.println("Nenhuma tarefa cadastrada.");
                    } else {
                        System.out.println("\n====== Listar tarefas ======");

                        for (int i = 0; i < tarefas.size(); i++) {

                            Tarefa t = tarefas.get(i);

                            System.out.println("ID: " + i);
                            System.out.println("Nome: " + t.nome);
                            System.out.println("Prazo: " + t.prazo + " dias");
                            System.out.println("Status: " +
                                    (t.concluida ? "Concluída" : "Pendente"));
                            System.out.println("-------------------------");
                        }
                    }
                    break;


                case 3:

                    if (tarefas.isEmpty()) {
                        System.out.println("Nenhuma tarefa cadastrada.");
                    } else {
                        System.out.println("\n====== Marcar como concluída ======");

                        System.out.print("Digite o ID: ");
                        int id = sc.nextInt();

                        if (id >= 0 && id < tarefas.size()) {
                            tarefas.get(id).concluida = true;
                            System.out.println("Tarefa marcada como concluída!");
                        } else {
                            System.out.println("ID inválido.");
                        }
                    }
                    break;


                case 4:

                    if (tarefas.isEmpty()) {
                        System.out.println("Nenhuma tarefa cadastrada.");
                    } else {
                        System.out.println("\n====== Remover tarefa ======");

                        System.out.print("Digite o ID para remover: ");
                        int idRemover = sc.nextInt();

                        if (idRemover >= 0 && idRemover < tarefas.size()) {
                            tarefas.remove(idRemover);
                            System.out.println("Tarefa removida!");
                        } else {
                            System.out.println("ID inválido.");
                        }
                    }
                    break;



                default:
                    System.out.println("Opcao invalida.");
            }
        }

        sc.close();
    }
}
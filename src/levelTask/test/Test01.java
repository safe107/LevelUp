package levelTask.test;

import levelTask.dominio.Task;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Test01 {
    public static void main(String[] args) {
        List<Task> atividade = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        boolean vamo = true;

        while (vamo) {
            System.out.println(
                    " \n ola oq gostaria de fazer \n" +
                            "1 - Criar tarefa\n" +
                            "2 - Listar tarefas\n" +
                            "3 - Sair \n"  );
            int alternativa = sc.nextInt();

            sc.nextLine();

        switch (alternativa){
            case 1:
                System.out.println("qual o nome da tarefa ");
                String tarefa = sc.nextLine();
                System.out.println(" e quanto de xp ela vale \n");
                int valorXp = sc.nextInt();
                Task task = new Task(tarefa, valorXp);
                atividade.add(task);
                System.out.println("tarefa criada \n");
                break;
            case 2:

                if (atividade.isEmpty()) {
                    System.out.println("Nenhuma tarefa cadastrada. \n");
                } else {
                    System.out.println("Seguintes tarefas cadastradas: \n");
                    int contador = 1;
                    for (Task atv : atividade) {
                        System.out.println(contador + " - " + atv.getNome() + " ( " + atv.getXp() + " XP " + " ) ");
                        contador++;
                    }
                }
                break;
            case 3: vamo = false;
                break;

            default:
                System.out.println("opcao invalida");




        }

        }



    }
}

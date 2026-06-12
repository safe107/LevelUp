package levelTask.test;

import levelTask.dominio.Task;
import levelTask.dominio.TipoTarefa;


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
                            "3 - Concluir tarefa\n"+
                            "4 - Sair \n"  );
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
                        System.out.println(contador + " - " + atv.getNome() + " ( " + atv.getXp() + " XP " + " ) "+ atv.getTipoTarefa()  );
                        contador++;
                    }
                }
                break;



                case 3:
                    System.out.println("qual tarefa deseja concluir ");
                    if(atividade.isEmpty()) {
                        System.out.println("Nenhuma tarefa cadastrada. \n");
                        }

                    else {
                        int contador = 1;
                        for (Task atv : atividade) {
                            System.out.println(contador + " - " + atv.getNome() + " ( " + atv.getXp() + " XP " + " ) ");
                            contador++;
                        }
                        int escolha = sc.nextInt();
                        Task escolhida = atividade.get(escolha - 1);
                        System.out.println("parabens vc concluiu " + escolhida.getNome());
                        escolhida.setTipoTarefa(TipoTarefa.Concluida);
                    }
                    break;

                case 4: vamo = false;
                break;

            default:
                System.out.println("opcao invalida");




        }

        }



    }
}

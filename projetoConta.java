import java.util.Scanner;

public class projetoConta {
    public static void main(String[] args) {
        int opcao = 0;
        double saldo = 2500.00;
        String extrato = """
                ***********************
                Nome: Leonardo R Santos
                Tipo conta: Corrente
                """
                + "Saldo inicial: R$" + 
                saldo + "\n***********************";
                String operacoes = """
                Operações:

                1- Consultar saldos
                2- Receber valor
                3- Transferir valor
                4- Sair

                Digite a opção desejada:
                """;
                Scanner teclado = new Scanner(System.in);
                Scanner confirmador = new Scanner(System.in);
                System.out.println(extrato);
                
                while (opcao != 4) {
                System.out.println(operacoes);
                opcao = teclado.nextInt();
                
                //CONSULTA DE VALOR
                if(opcao == 1 ) {
                    System.out.println("Seu saldo bancário é de " + saldo);
                }
                //RECEBER VALOR
                else if (opcao == 2){
                    System.out.println("Qual o valor que deseja receber? ");
                    double valorReceber = teclado.nextDouble();
                    saldo = saldo + valorReceber;
                    System.out.println("Seu saldo atualizado é de " + saldo);
                }
                //TRANSFERENCIA
                else if (opcao == 3) {
                    System.out.println("Qual valor deseja transferir ? ");
                    int valorParaTransferencia = teclado.nextInt();
                    System.out.println("Confirma que deseja transferir " + valorParaTransferencia + "? Você ficará com o saldo de " + (saldo - valorParaTransferencia) + ". (S/N)");
                    String confirmacao = confirmador.nextLine();
                    
                    //olhar se tem saldo para transferencia
                    if (saldo >= valorParaTransferencia) {
                        //CONFIRMAÇÃO DE TRANSFERENCIA
                        if (confirmacao == "S" || confirmacao == "s"){
                            System.out.println("Seu valor foi atualizado para " + saldo);
                        }else if (confirmacao == "N" || confirmacao == "n"){
                            System.out.println("Operação cancelada ");
                            saldo = saldo + valorParaTransferencia;
                        }else {
                            System.out.println("Você não digitou 'N' ou 'S' Operação Cancelada por motivos de segurança" );
                        }   
                }else {
                    System.out.println("Você não tem saldo suficiente para essa transferencia.");
                }

                }
                        
                else if ( opcao == 4){
                    System.out.println("Operação finalizada! ");
                }
                else {
                    System.out.println("Você não digito nenhuma opção. Digite uma das opções abaixo.");
                }
            }
    }
}
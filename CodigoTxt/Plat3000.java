package CodigoTxt;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Formatter;
import java.util.FormatterClosedException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Plat3000 {

    private static Formatter arqSaida;
    private static Scanner arqEnt;

    public static void main(String[] args) {

        abreArqEscrita();
        adicionaRegistro();
        fechaArqEsc();
        abreArqLeitura();
        leRegistro();
        fechaArqLei();
    }

    
    public static void abreArqEscrita() {
        try {
            arqSaida = new Formatter("jogos.txt");
        }
        catch (SecurityException securityException) {
            System.err.println("Permissao de escrita negada. Fechando...");
            System.exit(1);
        }
        catch (FileNotFoundException fileNotFoundException) {
            System.err.println("Erro ao abrir o arquivo. Fechando...");
            System.exit(1);
        }
    }

    public static void abreArqLeitura() {
        try {
            arqEnt = new Scanner(new File("jogos.txt"));
        }
        catch (FileNotFoundException fileNotFoundException) {
            System.err.println("Erro na abertura do arquivo.");
            System.exit(1);
        }
    }
    
    public static void adicionaRegistro() {
        Scanner entrada = new Scanner(System.in);

        int nmenu = -1, quantidade = 0;
        String[] nome = new String[100];
        String[] plataforma = new String[100];
        double[] horas = new double[100];
        int[] totalConquistas = new int[100];
        int[] conquistasObtidas = new int[100];
        String ver;
        while (nmenu != 0) {
            System.out.println();
            System.out.println("+==========================================+");
            System.out.println("|              PLATINUM 3000               |");
            System.out.println("|          CENTRAL DE CONQUISTAS           |");
            System.out.println("+==========================================+");
            System.out.println("  Jogos cadastrados: " + quantidade + "/100");
            System.out.println("--------------------------------------------");
            System.out.println("  1 - Cadastrar jogo    5 - Estatisticas");
            System.out.println("  2 - Listar jogos      6 - Ranking");
            System.out.println("  3 - Editar jogo       0 - Sair");
            System.out.println("  4 - Excluir jogo");
            System.out.println("--------------------------------------------");
            System.out.print("  Digite sua opcao: ");
            nmenu = entrada.nextInt();

            switch (nmenu) {
                case 1:
                    do {
                        if (quantidade == 100) {
                            System.out.println("Biblioteca cheia!");
                        }
                        else {
                            entrada.nextLine();
                            System.out.println("\n===== CADASTRO DE JOGO =====");
                            System.out.print("Nome do jogo: ");
                            nome[quantidade] = entrada.nextLine();
                            System.out.print("Plataforma: ");
                            plataforma[quantidade] = entrada.nextLine();
                            
                            System.out.print("Horas jogadas: ");
                            horas[quantidade] = entrada.nextDouble();
                            while (horas[quantidade] < 0) {
                                System.out.print("Valor invalido. Digite novamente: ");
                                horas[quantidade] = entrada.nextDouble();
                            }

                            System.out.print("Total de conquistas: ");
                            totalConquistas[quantidade] = entrada.nextInt();
                            while (totalConquistas[quantidade] <= 0) {
                                System.out.print("Valor invalido. Digite novamente: ");
                                totalConquistas[quantidade] = entrada.nextInt();
                            }

                            System.out.print("Conquistas obtidas: ");
                            conquistasObtidas[quantidade] = entrada.nextInt();
                            while (conquistasObtidas[quantidade] < 0 || conquistasObtidas[quantidade] > totalConquistas[quantidade]) {
                                System.out.print("Valor invalido. Digite  novamente (0 a " + totalConquistas[quantidade] + "): ");
                                conquistasObtidas[quantidade] = entrada.nextInt();
                            }

                            quantidade++;
                            System.out.println("[OK] CADASTRO CONCLUIDO!");
                        }
                        System.out.println("Digite (S) para continuar a cadastrar ou (N) para finalizar cadastro: ");
                        ver = entrada.next().toUpperCase();
                    } while ("S".equals(ver));
                    break;

                case 2:
                    do {
                        System.out.println("\n========== LISTA DE JOGOS ==========");
                        if (quantidade == 0) {
                            System.out.println("Nenhum jogo cadastrado.");
                        }

                        for (int i = 0; i < quantidade; i++) {
                            double progresso = conquistasObtidas[i] * 100.0 / totalConquistas[i];
                            int restante = totalConquistas[i] - conquistasObtidas[i];
                            int barra = conquistasObtidas[i] * 20 / totalConquistas[i];
                            System.out.println("\n[" + (i + 1) + "] " + nome[i]);
                            System.out.println("Plataforma: " + plataforma[i]);
                            System.out.printf("Horas jogadas: %.0f horas%n", horas[i]);
                            System.out.println("Conquistas: " + conquistasObtidas[i] + "/" + totalConquistas[i]);
                            System.out.print("Progresso: [");

                            for (int j = 0; j < 20; j++) {
                                if (j < barra) {
                                    System.out.print("#");
                                }
                                else {
                                    System.out.print("-");
                                }
                            }
                            System.out.printf("] %.2f%%%n", progresso);
                            System.out.println("Conquistas restantes: " + restante);
                            if (restante == 0) {
                                System.out.println("*** PARABENS! JOGO 100% CONCLUIDO! ***");
                            }
                            System.out.println("--------------------------------------------");
                        }
                        System.out.println("Digite (S) para continuar a ver a lista de jogos ou (N) para sair: ");
                        ver = entrada.next().toUpperCase();
                    } while ("S".equals(ver));
                    break;

                case 3:
                    do {
                        System.out.println("\n===== EDITAR JOGO =====");
                        if (quantidade == 0) {
                            System.out.println("Nenhum jogo cadastrado.");
                        }
                        else {
                            for (int i = 0; i < quantidade; i++) {
                                System.out.println((i + 1) + " - " + nome[i]);
                            }
                            System.out.print("Numero do jogo: ");
                            int posicao = entrada.nextInt() - 1;
                            if (posicao < 0 || posicao >= quantidade) {
                                System.out.println("Jogo inexistente.");
                            }
                            else {
                                entrada.nextLine();
                                System.out.print("Novo nome: ");
                                String novoNome = entrada.nextLine();
                                System.out.print("Nova plataforma: ");
                                String novaPlataforma = entrada.nextLine();
                                
                                System.out.print("Horas jogadas: ");
                                double novasHoras = entrada.nextDouble();
                                while (novasHoras < 0) {
                                    System.out.print("Valor invalido. Digite  novamente: ");
                                    novasHoras = entrada.nextDouble();
                                }

                                System.out.print("Total de conquistas: ");
                                int novoTotal = entrada.nextInt();
                                while (novoTotal <= 0) {
                                    System.out.print("Valor invalido. Digite novamente : ");
                                    novoTotal = entrada.nextInt();
                                }

                                System.out.print("Conquistas obtidas: ");
                                int novasObtidas = entrada.nextInt();
                                while (novasObtidas < 0 || novasObtidas > novoTotal) {
                                    System.out.print("Valor invalido. Digite  novamente de (0 a " + novoTotal + "): ");
                                    novasObtidas = entrada.nextInt();
                                }

                                nome[posicao] = novoNome;
                                plataforma[posicao] = novaPlataforma;
                                horas[posicao] = novasHoras;
                                totalConquistas[posicao] = novoTotal;
                                conquistasObtidas[posicao] = novasObtidas;
                                System.out.println("[OK] Jogo atualizado!");
                            }
                        }
                        System.out.println("Digite (S) para continuar a editar lista de jogos ou (N) para sair: ");
                        ver = entrada.next().toUpperCase();
                    } while ("S".equals(ver));
                    break;

                case 4:
                    do {
                        System.out.println("\n===== EXCLUIR JOGO =====");
                        if (quantidade == 0) {
                            System.out.println("Nenhum jogo cadastrado.");
                        }
                        else {
                            for (int i = 0; i < quantidade; i++) {
                                System.out.println((i + 1) + " - " + nome[i]);
                            }
                            System.out.print("Numero do jogo: ");
                            int excluir = entrada.nextInt() - 1;

                            if (excluir < 0 || excluir >= quantidade) {
                                System.out.println("Jogo inexistente.");
                            }
                            else {
                                for (int i = excluir; i < quantidade - 1; i++) {
                                    nome[i] = nome[i + 1];
                                    plataforma[i] = plataforma[i + 1];
                                    horas[i] = horas[i + 1];
                                    totalConquistas[i] = totalConquistas[i + 1];
                                    conquistasObtidas[i] = conquistasObtidas[i + 1];
                                }
                                quantidade--;
                                System.out.println("[OK] Jogo excluido!");
                            }
                        }
                        System.out.println("Digite (S) para continuar a excluir jogo ou (N) para sair: ");
                        ver = entrada.next().toUpperCase();
                    } while ("S".equals(ver));
                    break;

                case 5:
                    System.out.println("\n========== ESTATISTICAS ==========");
                    double totalHora = 0;
                    int totalConquistasTodos = 0;
                    int totalConquistasObtidos = 0;

                    for (int i = 0; i < quantidade; i++) {
                        totalHora += horas[i];
                        totalConquistasTodos += totalConquistas[i];
                        totalConquistasObtidos += conquistasObtidas[i];
                    }
                    System.out.println("Total de horas jogadas: " + totalHora);
                    System.out.println("Total de conquistas de todos os jogos: " + totalConquistasTodos);
                    System.out.println("Total de conquistas obtidas: " + totalConquistasObtidos);
                    break;

                case 6:
                    do {
                        System.out.println("\n========== RANKING HORAS ==========");

                        if (quantidade == 0) {
                            System.out.println("Nenhum jogo cadastrado.");
                        }
                        else {
                            String[] nomeAux = new String[quantidade];
                            String[] platAux = new String[quantidade];
                            double[] horasAux = new double[quantidade];
                            int[] obtidasAux = new int[quantidade];
                            int[] totalAux = new int[quantidade];

                            for (int i = 0; i < quantidade; i++) {
                                nomeAux[i] = nome[i];
                                platAux[i] = plataforma[i];
                                horasAux[i] = horas[i];
                                obtidasAux[i] = conquistasObtidas[i];
                                totalAux[i] = totalConquistas[i];
                            }

                            for (int i = 0; i < quantidade - 1; i++) {
                                for (int j = 0; j < quantidade - 1 - i; j++) {
                                    if (horasAux[j] < horasAux[j + 1]) {
                                        double tempHoras = horasAux[j];
                                        horasAux[j] = horasAux[j + 1];
                                        horasAux[j + 1] = tempHoras;
                                        String tempNome = nomeAux[j];
                                        nomeAux[j] = nomeAux[j + 1];
                                        nomeAux[j + 1] = tempNome;
                                        String tempPlat = platAux[j];
                                        platAux[j] = platAux[j + 1];
                                        platAux[j + 1] = tempPlat;
                                        int tempObt = obtidasAux[j];
                                        obtidasAux[j] = obtidasAux[j + 1];
                                        obtidasAux[j + 1] = tempObt;
                                        int tempTot = totalAux[j];
                                        totalAux[j] = totalAux[j + 1];
                                        totalAux[j + 1] = tempTot;
                                    }
                                }
                            }

                            for (int i = 0; i < quantidade; i++) {
                                double percConquistas = obtidasAux[i] * 100.0 / totalAux[i];
                                System.out.printf("%d. %s (%s)%n", (i + 1), nomeAux[i], platAux[i]);
                                System.out.printf("   Horas jogadas: %.2f h%n", horasAux[i]);
                                System.out.printf("   Conquistas: %d/%d (%.1f%%)%n",obtidasAux[i], totalAux[i], percConquistas);
                                System.out.println("--------------------------------------------");
                            }
                        }
                        System.out.println("Digite (S) para continuar a ver o ranking ou (N) para sair: ");
                        ver = entrada.next().toUpperCase();
                    } while ("S".equals(ver));
                    break;

                case 0:
                    System.out.println("Programa encerrado.");
                    break;
                default:
                    System.out.println("Opcao invalida!");
                    break;
            }
            
        }

        
        for (int i = 0; i < quantidade; i++) {
            try {
                arqSaida.format("%s%n%s%n%s%n%d%n%d%n",
                    nome[i],
                    plataforma[i],
                    Double.toString(horas[i]),
                    totalConquistas[i],
                    conquistasObtidas[i]);
            }
            catch (FormatterClosedException formatterClosedException) {
                System.err.println("Erro de escrita no arquivo.");
                break;
            }
        }
    }

    public static void leRegistro() {
        String nome, plataforma, horas;
        int totalConquistas, conquistasObtidas;

        System.out.println("\n========== JOGOS SALVOS NO ARQUIVO ==========");
        try {
            while (arqEnt.hasNextLine()) {

                nome = arqEnt.nextLine();
                plataforma = arqEnt.nextLine();
                horas = arqEnt.nextLine();
                totalConquistas = Integer.parseInt(arqEnt.nextLine());
                conquistasObtidas = Integer.parseInt(arqEnt.nextLine());
                System.out.println("\nJogo: " + nome);
                System.out.println("Plataforma: " + plataforma);
                System.out.println("Horas jogadas: " + horas);
                System.out.println("Total de conquistas: " + totalConquistas);
                System.out.println("Conquistas obtidas: " + conquistasObtidas);
                System.out.println("--------------------------------------------");
            }
        }
        catch (NoSuchElementException elementException) {
            System.err.println("Arquivo corrompido.");
            arqEnt.close();
            System.exit(1);
        }
        catch (IllegalStateException stateException) {
            System.err.println("Erro na leitura do arquivo.");
            System.exit(1);
        }
    }

    
    public static void fechaArqEsc() {
        if (arqSaida != null) {
            arqSaida.close();
        }
    }

    
    public static void fechaArqLei() {
        if (arqEnt != null) {
            arqEnt.close();
        }
    }
}
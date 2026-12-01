import java.util.ArrayList;
import java.util.Scanner;

/**
 * Sistema de Controle de Encomendas e Correspondências de Condomínio.
 * Projeto Integrador — Laboratório de Programação (ADS).
 *
 * Funcionalidades:
 *   1. Cadastrar nova encomenda
 *   2. Listar todas as encomendas
 *   3. Registrar retirada pelo morador
 *   4. Ordenar por Número do Apartamento (Selection Sort)
 *   5. Ordenar por Código de Rastreio (Bubble Sort)
 *   6. Buscar por Número do Apartamento (Busca Sequencial)
 *   7. Buscar por Código de Rastreio (Busca Binária)
 */
public class SistemaEncomendas {

    // Lista que armazena todas as encomendas em memória
    private static ArrayList<Encomenda> encomendas = new ArrayList<>();

    // Scanner global para leitura de dados do usuário via teclado
    private static Scanner scanner = new Scanner(System.in);

    // ================================================================
    //                          MÉTODO MAIN
    // ================================================================

    public static void main(String[] args) {

        // Carrega dados fictícios para demonstração imediata
        carregarDadosIniciais();

        int opcao = -1; // Variável de controle do menu

        // Loop principal: mantém o menu rodando até o usuário escolher sair (0)
        while (opcao != 0) {
            exibirMenu();

            // Trata entrada inválida (caso o usuário digite letra em vez de número)
            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine(); // Consumir quebra de linha residual do nextInt()
            } else {
                scanner.nextLine(); // Descartar entrada inválida
                opcao = -1;        // Força cair no default do switch
            }

            // Direciona para a funcionalidade escolhida
            switch (opcao) {
                case 1:
                    cadastrarEncomenda();
                    break;
                case 2:
                    listarEncomendas();
                    break;
                case 3:
                    registrarRetirada();
                    break;
                case 4:
                    ordenarPorApartamentoSelectionSort();
                    break;
                case 5:
                    ordenarPorCodigoBubbleSort();
                    break;
                case 6:
                    buscarPorApartamentoSequencial();
                    break;
                case 7:
                    buscarPorCodigoBinaria();
                    break;
                case 0:
                    System.out.println("\n>>> Sistema encerrado. Até logo!");
                    break;
                default:
                    System.out.println("\n[ERRO] Opção inválida. Tente novamente.");
            }
        }

        scanner.close();
    }

    // ================================================================
    //               DADOS INICIAIS (8 registros fictícios)
    // ================================================================

    /**
     * Preenche a lista com 8 encomendas fictícias, propositalmente fora
     * de ordem, para facilitar a demonstração das ordenações no vídeo.
     */
    private static void carregarDadosIniciais() {
        encomendas.add(new Encomenda(1050, 302, "B", "Ana Souza",       "Caixa Shopee",          "PENDENTE"));
        encomendas.add(new Encomenda(1023, 101, "A", "Carlos Lima",     "Envelope Banco",        "RETIRADO"));
        encomendas.add(new Encomenda(1071, 204, "C", "Mariana Costa",   "Pacote Amazon",         "PENDENTE"));
        encomendas.add(new Encomenda(1012, 302, "B", "Ana Souza",       "Revista Assinatura",    "PENDENTE"));
        encomendas.add(new Encomenda(1098, 501, "A", "Pedro Henrique",  "Caixa Mercado Livre",   "PENDENTE"));
        encomendas.add(new Encomenda(1037, 103, "B", "Fernanda Rocha",  "Envelope Documento",    "RETIRADO"));
        encomendas.add(new Encomenda(1085, 402, "C", "Lucas Martins",   "Pacote AliExpress",     "PENDENTE"));
        encomendas.add(new Encomenda(1004, 101, "A", "Carlos Lima",     "Caixa Magalu",          "PENDENTE"));
    }

    // ================================================================
    //                       MENU DO SISTEMA
    // ================================================================

    private static void exibirMenu() {
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║   SISTEMA DE CONTROLE DE ENCOMENDAS DO CONDOMÍNIO       ║");
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.println("║  1 - Cadastrar nova encomenda                           ║");
        System.out.println("║  2 - Listar todas as encomendas                         ║");
        System.out.println("║  3 - Registrar retirada de encomenda                    ║");
        System.out.println("║  4 - Ordenar por Número do Apartamento (Selection Sort) ║");
        System.out.println("║  5 - Ordenar por Código de Rastreio (Bubble Sort)       ║");
        System.out.println("║  6 - Buscar por Número do Apartamento (Busca Sequencial)║");
        System.out.println("║  7 - Buscar por Código de Rastreio (Busca Binária)      ║");
        System.out.println("║  0 - Sair                                               ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.print("Escolha uma opção: ");
    }

    // ================================================================
    //             1 — CADASTRAR NOVA ENCOMENDA
    // ================================================================

    /**
     * Solicita os dados ao porteiro/recepcionista e adiciona uma nova
     * encomenda à lista. O status sempre nasce como "PENDENTE".
     * Impede cadastro com código de rastreio já existente.
     */
    private static void cadastrarEncomenda() {
        System.out.println("\n--- CADASTRAR NOVA ENCOMENDA ---");

        // Lê o código de rastreio
        System.out.print("Código de rastreio (número inteiro): ");
        int codigo = lerInteiro();

        // Verifica se já existe encomenda com esse código (percorre a lista)
        for (int i = 0; i < encomendas.size(); i++) {
            if (encomendas.get(i).getCodigoRastreio() == codigo) {
                System.out.println("[ERRO] Já existe uma encomenda com o código " + codigo + ".");
                return; // Interrompe o cadastro
            }
        }

        // Lê os demais dados
        System.out.print("Número do apartamento: ");
        int apartamento = lerInteiro();

        System.out.print("Bloco (ex: A, B, C): ");
        String bloco = scanner.nextLine().trim().toUpperCase();

        System.out.print("Nome do morador: ");
        String nome = scanner.nextLine().trim();

        System.out.print("Descrição do pacote (ex: Caixa Shopee): ");
        String descricao = scanner.nextLine().trim();

        // Cria o objeto e adiciona à lista com status PENDENTE
        Encomenda nova = new Encomenda(codigo, apartamento, bloco, nome, descricao, "PENDENTE");
        encomendas.add(nova);

        System.out.println(">>> Encomenda cadastrada com sucesso!");
    }

    // ================================================================
    //             2 — LISTAR TODAS AS ENCOMENDAS
    // ================================================================

    /**
     * Percorre toda a lista e imprime cada encomenda formatada.
     */
    private static void listarEncomendas() {
        System.out.println("\n--- LISTA DE TODAS AS ENCOMENDAS ---");

        if (encomendas.isEmpty()) {
            System.out.println("Nenhuma encomenda cadastrada.");
            return;
        }

        imprimirCabecalho();

        // Percorre a lista do início ao fim, imprimindo cada encomenda
        for (int i = 0; i < encomendas.size(); i++) {
            System.out.println(encomendas.get(i));
        }

        imprimirLinhaSeparadora();
        System.out.println("Total de encomendas: " + encomendas.size());
    }

    // ================================================================
    //          3 — REGISTRAR RETIRADA (alterar status)
    // ================================================================

    /**
     * Solicita o código de rastreio e altera o status de PENDENTE para
     * RETIRADO. Se já estiver retirado, avisa o usuário.
     */
    private static void registrarRetirada() {
        System.out.println("\n--- REGISTRAR RETIRADA DE ENCOMENDA ---");
        System.out.print("Informe o código de rastreio: ");
        int codigo = lerInteiro();

        // Percorre a lista buscando pelo código informado
        for (int i = 0; i < encomendas.size(); i++) {
            if (encomendas.get(i).getCodigoRastreio() == codigo) {

                // Verifica se já foi retirada anteriormente
                if (encomendas.get(i).getStatus().equals("RETIRADO")) {
                    System.out.println("[AVISO] Esta encomenda já foi retirada.");
                } else {
                    // Altera o status para RETIRADO
                    encomendas.get(i).setStatus("RETIRADO");
                    System.out.println(">>> Retirada registrada com sucesso!");
                    System.out.println("    Morador: " + encomendas.get(i).getNomeMorador()
                                     + " | Apt " + encomendas.get(i).getNumeroApartamento()
                                     + " | Bloco " + encomendas.get(i).getBloco());
                }
                return; // Encerrar após encontrar
            }
        }

        // Se chegou aqui, não encontrou o código
        System.out.println("[ERRO] Nenhuma encomenda encontrada com o código " + codigo + ".");
    }

    // ================================================================
    //   4 — ORDENAR POR NÚMERO DO APARTAMENTO (SELECTION SORT)
    // ================================================================

    /**
     * SELECTION SORT — Ordenação por Seleção.
     *
     * COMO FUNCIONA:
     * 1. Percorre a lista e encontra o MENOR elemento da parte não ordenada.
     * 2. Troca esse menor elemento com o primeiro da parte não ordenada.
     * 3. Avança o início da parte não ordenada em uma posição.
     * 4. Repete até que toda a lista esteja ordenada.
     *
     * Critério de ordenação: Número do Apartamento (ordem crescente).
     * Complexidade: O(n²) no melhor, médio e pior caso.
     */
    private static void ordenarPorApartamentoSelectionSort() {
        System.out.println("\n--- ORDENANDO POR APARTAMENTO (Selection Sort) ---");

        int n = encomendas.size(); // Tamanho da lista

        // Laço externo: define a posição que receberá o próximo menor valor
        for (int i = 0; i < n - 1; i++) {

            int indiceMenor = i; // Assume que o menor está na posição atual

            // Laço interno: procura o menor elemento a partir de i+1 até o final
            for (int j = i + 1; j < n; j++) {
                // Compara o apartamento do elemento j com o atual menor encontrado
                if (encomendas.get(j).getNumeroApartamento()
                        < encomendas.get(indiceMenor).getNumeroApartamento()) {
                    indiceMenor = j; // Atualiza o índice do menor
                }
            }

            // Se o menor não está na posição i, faz a troca (swap)
            if (indiceMenor != i) {
                Encomenda temporario = encomendas.get(i);         // Guarda o elemento da posição i
                encomendas.set(i, encomendas.get(indiceMenor));   // Coloca o menor na posição i
                encomendas.set(indiceMenor, temporario);          // Coloca o antigo i na posição do menor
            }
        }

        System.out.println(">>> Lista ordenada por Número do Apartamento!");
        listarEncomendas(); // Exibe o resultado
    }

    // ================================================================
    //     5 — ORDENAR POR CÓDIGO DE RASTREIO (BUBBLE SORT)
    // ================================================================

    /**
     * BUBBLE SORT — Ordenação por Bolha.
     *
     * COMO FUNCIONA:
     * 1. Compara pares de elementos adjacentes (lado a lado).
     * 2. Se o da esquerda for MAIOR que o da direita, troca os dois.
     * 3. A cada passada completa, o maior elemento "borbulha" para o final.
     * 4. Repete as passadas até nenhuma troca ser necessária (lista ordenada).
     *
     * Critério de ordenação: Código de Rastreio (ordem crescente).
     * Complexidade: O(n²) no pior/médio caso; O(n) no melhor caso (já ordenada).
     */
    private static void ordenarPorCodigoBubbleSort() {
        System.out.println("\n--- ORDENANDO POR CÓDIGO DE RASTREIO (Bubble Sort) ---");

        int n = encomendas.size(); // Tamanho da lista
        boolean houveTroca;        // Flag para detectar se a lista já está ordenada

        // Laço externo: cada passada garante que mais um elemento fica na posição final
        for (int i = 0; i < n - 1; i++) {

            houveTroca = false; // Reinicia a flag a cada passada

            // Laço interno: compara vizinhos do início até a parte ainda não ordenada
            // (n - 1 - i) porque os últimos i elementos já estão no lugar certo
            for (int j = 0; j < n - 1 - i; j++) {

                // Se o elemento atual for maior que o próximo, troca
                if (encomendas.get(j).getCodigoRastreio()
                        > encomendas.get(j + 1).getCodigoRastreio()) {

                    // Troca (swap) entre as posições j e j+1
                    Encomenda temporario = encomendas.get(j);
                    encomendas.set(j, encomendas.get(j + 1));
                    encomendas.set(j + 1, temporario);

                    houveTroca = true; // Sinaliza que houve troca nesta passada
                }
            }

            // OTIMIZAÇÃO: se nenhuma troca aconteceu, a lista já está ordenada
            if (!houveTroca) {
                break; // Encerra antecipadamente
            }
        }

        System.out.println(">>> Lista ordenada por Código de Rastreio!");
        listarEncomendas(); // Exibe o resultado
    }

    // ================================================================
    //  6 — BUSCAR POR NÚMERO DO APARTAMENTO (BUSCA SEQUENCIAL)
    // ================================================================

    /**
     * BUSCA SEQUENCIAL (Linear Search).
     *
     * COMO FUNCIONA:
     * 1. Percorre a lista do primeiro ao último elemento.
     * 2. Compara o número do apartamento de cada encomenda com o valor buscado.
     * 3. Sempre que encontra uma correspondência, exibe a encomenda.
     * 4. Continua até o fim da lista (não para no primeiro resultado),
     *    pois um mesmo apartamento pode ter VÁRIAS encomendas.
     *
     * POR QUE BUSCA SEQUENCIAL AQUI?
     * - Um apartamento pode ter múltiplas encomendas, então precisamos
     *   percorrer TODA a lista para garantir que nenhuma seja ignorada.
     * - A busca binária retorna apenas UM resultado e exigiria lógica
     *   extra para encontrar todos os duplicados.
     *
     * Complexidade: O(n) — percorre todos os n elementos no pior caso.
     */
    private static void buscarPorApartamentoSequencial() {
        System.out.println("\n--- BUSCAR POR NÚMERO DO APARTAMENTO (Busca Sequencial) ---");
        System.out.print("Informe o número do apartamento: ");
        int aptBuscado = lerInteiro();

        int encontrados = 0; // Contador de encomendas encontradas
        boolean cabecalhoImpresso = false;

        // Percorre toda a lista, do início ao fim
        for (int i = 0; i < encomendas.size(); i++) {

            // Compara o apartamento da encomenda atual com o valor buscado
            if (encomendas.get(i).getNumeroApartamento() == aptBuscado) {

                // Imprime o cabeçalho apenas na primeira correspondência encontrada
                if (!cabecalhoImpresso) {
                    imprimirCabecalho();
                    cabecalhoImpresso = true;
                }

                System.out.println(encomendas.get(i)); // Exibe a encomenda encontrada
                encontrados++;
            }
        }

        // Resultado da busca
        if (encontrados == 0) {
            System.out.println("Nenhuma encomenda encontrada para o apartamento " + aptBuscado + ".");
        } else {
            imprimirLinhaSeparadora();
            System.out.println("Total encontrado: " + encontrados + " encomenda(s).");
        }
    }

    // ================================================================
    //    7 — BUSCAR POR CÓDIGO DE RASTREIO (BUSCA BINÁRIA)
    // ================================================================

    /**
     * BUSCA BINÁRIA (Binary Search).
     *
     * PRÉ-REQUISITO: a lista DEVE estar ordenada pelo campo de busca
     * (código de rastreio). Por isso, chamamos o Bubble Sort antes.
     *
     * COMO FUNCIONA:
     * 1. Define dois ponteiros: início (esquerda) e fim (direita) da lista.
     * 2. Calcula o índice do meio: meio = (inicio + fim) / 2.
     * 3. Compara o código do elemento do meio com o valor buscado:
     *    - Se for IGUAL → encontrou! Retorna o resultado.
     *    - Se o buscado for MENOR → descarta a metade direita (fim = meio - 1).
     *    - Se o buscado for MAIOR → descarta a metade esquerda (inicio = meio + 1).
     * 4. Repete até encontrar ou até inicio > fim (não existe).
     *
     * POR QUE BUSCA BINÁRIA AQUI?
     * - O código de rastreio é ÚNICO, então buscamos exatamente UM resultado.
     * - Com a lista ordenada, a busca binária é muito mais eficiente que
     *   a sequencial: a cada passo elimina METADE dos elementos restantes.
     *
     * Complexidade: O(log n) — divide a lista pela metade a cada iteração.
     */
    private static void buscarPorCodigoBinaria() {
        System.out.println("\n--- BUSCAR POR CÓDIGO DE RASTREIO (Busca Binária) ---");

        // PASSO 1: Ordenar a lista por código de rastreio antes da busca binária.
        // A busca binária SÓ funciona em listas ordenadas.
        System.out.println("(Ordenando lista por código antes da busca...)");
        ordenarParaBuscaBinaria();

        System.out.print("Informe o código de rastreio: ");
        int codigoBuscado = lerInteiro();

        // PASSO 2: Definir os ponteiros de início e fim
        int inicio = 0;                      // Primeiro índice da lista
        int fim = encomendas.size() - 1;      // Último índice da lista
        int indiceEncontrado = -1;            // -1 indica "não encontrado"

        // PASSO 3: Loop da busca binária
        while (inicio <= fim) {

            // Calcula o índice do meio da faixa atual
            int meio = (inicio + fim) / 2;

            int codigoMeio = encomendas.get(meio).getCodigoRastreio();

            if (codigoMeio == codigoBuscado) {
                // ENCONTROU! Guarda o índice e sai do loop
                indiceEncontrado = meio;
                break;

            } else if (codigoBuscado < codigoMeio) {
                // O valor buscado é MENOR → está na metade ESQUERDA
                // Descarta tudo à direita do meio
                fim = meio - 1;

            } else {
                // O valor buscado é MAIOR → está na metade DIREITA
                // Descarta tudo à esquerda do meio
                inicio = meio + 1;
            }
        }

        // PASSO 4: Exibir resultado
        if (indiceEncontrado != -1) {
            System.out.println("\n>>> Encomenda encontrada:");
            imprimirCabecalho();
            System.out.println(encomendas.get(indiceEncontrado));
            imprimirLinhaSeparadora();
        } else {
            System.out.println("Nenhuma encomenda encontrada com o código " + codigoBuscado + ".");
        }
    }

    /**
     * Ordenação auxiliar (Bubble Sort) usada internamente antes da busca binária.
     * Garante que a lista esteja ordenada por código de rastreio sem imprimir
     * a listagem completa (diferente do método da opção 5 do menu).
     */
    private static void ordenarParaBuscaBinaria() {
        int n = encomendas.size();
        boolean houveTroca;

        for (int i = 0; i < n - 1; i++) {
            houveTroca = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (encomendas.get(j).getCodigoRastreio()
                        > encomendas.get(j + 1).getCodigoRastreio()) {
                    Encomenda temp = encomendas.get(j);
                    encomendas.set(j, encomendas.get(j + 1));
                    encomendas.set(j + 1, temp);
                    houveTroca = true;
                }
            }
            if (!houveTroca) break;
        }
    }

    // ================================================================
    //                   MÉTODOS UTILITÁRIOS
    // ================================================================

    /**
     * Lê um número inteiro do teclado com tratamento de erro.
     * Se o usuário digitar texto em vez de número, solicita novamente.
     */
    private static int lerInteiro() {
        while (!scanner.hasNextInt()) {
            System.out.print("[ERRO] Digite um número inteiro válido: ");
            scanner.nextLine(); // Descarta entrada inválida
        }
        int valor = scanner.nextInt();
        scanner.nextLine(); // Consumir quebra de linha residual
        return valor;
    }

    /** Imprime o cabeçalho da tabela de encomendas. */
    private static void imprimirCabecalho() {
        imprimirLinhaSeparadora();
        System.out.printf("| %-8s | %-8s | %-8s | %-20s | %-22s | %-9s |%n",
                "Código", "Apt", "Bloco", "Morador", "Descrição", "Status");
        imprimirLinhaSeparadora();
    }

    /** Imprime uma linha separadora para a tabela. */
    private static void imprimirLinhaSeparadora() {
        System.out.println("+----------+----------+----------+----------------------+------------------------+-----------+");
    }
}

// Aula16atividade2.java
package ifgoiano.aula16atividade2;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet; // Usado para garantir IDs únicos
import java.util.Iterator; // Usado para visualizar a fila
import java.util.Random;
import java.util.Scanner;

/**
 * @author Mario Henrique
 *
 * Implementa um sistema de fila de impressão (DEQUE) que permite
 * adicionar e processar documentos de ambas as extremidades.
 */
public class Aula16atividade2 {

    /**
     * Classe interna estática para representar um Documento.
     * Sendo estática, ela pode existir "sozinha" dentro do arquivo.
     */
    static class Documento {
        int id;
        String tipo;
        int paginas;

        public Documento(int id, String tipo, int paginas) {
            this.id = id;
            this.tipo = tipo;
            this.paginas = paginas;
        }

        @Override
        public String toString() {
            // Formata a saída para fácil leitura
            return String.format("[ID: %-4d | Tipo: %-5s | Pgs: %3d]", id, tipo, paginas);
        }
    }

    /**
     * Classe interna que gerencia a Fila de Impressão (o Deque).
     */
    static class FilaImpressao {

        // O Deque que armazena os objetos Documento
        private Deque<Documento> fila;
        
        // Utilitários para gerar documentos
        private Random random;
        private HashSet<Integer> idsUsados; // Garante que IDs não se repitam
        private String[] tiposDocumento = {"PDF", "TXT", "JPG", "PNG", "DOCX", "XLSX"};

        public FilaImpressao() {
            // Usamos ArrayDeque por ser a implementação de Deque mais comum e eficiente
            this.fila = new ArrayDeque<>();
            this.random = new Random();
            this.idsUsados = new HashSet<>();
        }

        // --- Métodos Geradores (Privados) ---

        /**
         * Cria um novo objeto Documento com atributos aleatórios.
         */
        private Documento criarDocumentoAleatorio() {
            int id;
            // Loop para garantir que o ID (1-1000) seja único na fila atual
            do {
                id = random.nextInt(1000) + 1;
            } while (idsUsados.contains(id));
            
            idsUsados.add(id); // Adiciona o ID ao set de controle

            // Sorteia o tipo
            String tipo = tiposDocumento[random.nextInt(tiposDocumento.length)];

            // Sorteia páginas (1 a 100)
            int paginas = random.nextInt(100) + 1;

            return new Documento(id, tipo, paginas);
        }

        // --- Métodos Obrigatórios (Públicos) ---

        /**
         * Adiciona um novo documento aleatório no FINAL da fila.
         * (Implementa adicionar_documento_normal)
         */
        public void adicionarDocumentoNormal() {
            Documento doc = criarDocumentoAleatorio();
            fila.addLast(doc);
            System.out.println(">> (Normal) Adicionado ao FIM: " + doc);
        }

        /**
         * Adiciona um novo documento aleatório no INÍCIO da fila.
         * (Implementa adicionar_documento_urgente)
         */
        public void adicionarDocumentoUrgente() {
            Documento doc = criarDocumentoAleatorio();
            fila.addFirst(doc);
            System.out.println(">> (Urgente) Adicionado ao INÍCIO: " + doc);
        }

        /**
         * Remove e "processa" o documento do INÍCIO da fila.
         * (Implementa processar_proximo)
         */
        public void processarProximo() {
            if (filaVazia()) {
                System.out.println("Fila vazia. Nada a processar.");
            } else {
                // removeFirst() remove o primeiro elemento
                Documento doc = fila.removeFirst();
                idsUsados.remove(doc.id); // Libera o ID para ser usado novamente
                System.out.println("<< Processado (Início): " + doc);
            }
        }

        /**
         * Remove e "processa" o documento do FINAL da fila.
         * (Implementa processar_ultimo)
         */
        public void processarUltimo() {
            if (filaVazia()) {
                System.out.println("Fila vazia. Nada a processar.");
            } else {
                // removeLast() remove o último elemento
                Documento doc = fila.removeLast();
                idsUsados.remove(doc.id); // Libera o ID
                System.out.println("<< Processado (Fim): " + doc);
            }
        }

        /**
         * Mostra todos os documentos na fila, do início ao fim.
         * (Implementa visualizar_fila)
         */
        public void visualizarFila() {
            if (filaVazia()) {
                System.out.println("A fila de impressão está vazia.");
                return;
            }
            
            System.out.println("\n--- Fila de Impressão Atual ---");
            System.out.println("(INÍCIO / Urgente)");
            
            // Usamos um Iterator para percorrer o Deque na ordem correta (início ao fim)
            Iterator<Documento> it = fila.iterator();
            while(it.hasNext()) {
                System.out.println("  " + it.next());
            }
            System.out.println("(FIM / Normal)");
            System.out.println("---------------------------------");
        }

        /**
         * Verifica se a fila está vazia.
         * (Implementa fila_vazia)
         */
        public boolean filaVazia() {
            return fila.isEmpty();
        }

        /**
         * Imprime o total de documentos na fila.
         * (Implementa total_documentos)
         */
        public void imprimirTotalDocumentos() {
            System.out.println("Total de documentos na fila: " + fila.size());
        }

        /**
         * Calcula e imprime o total de páginas na fila.
         * (Implementa total_paginas)
         */
        public void imprimirTotalPaginas() {
            int totalPaginas = 0;
            // Percorre cada documento na fila e soma suas páginas
            for (Documento doc : fila) {
                totalPaginas += doc.paginas;
            }
            System.out.println("Total de páginas a imprimir: " + totalPaginas);
        }
    }


    /**
     * Método Main: Ponto de entrada que executa um menu para testar a Fila.
     */
    public static void main(String[] args) {
        FilaImpressao filaImpressora = new FilaImpressao();
        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n--- Sistema de Impressão (DEQUE) ---");
            System.out.println("1. Adicionar Documento Normal (Fim)");
            System.out.println("2. Adicionar Documento Urgente (Início)");
            System.out.println("3. Processar Próximo Documento (Início)");
            System.out.println("4. Processar Último Documento (Fim)");
            System.out.println("5. Visualizar Fila");
            System.out.println("6. Verificar Total de Documentos");
            System.out.println("7. Verificar Total de Páginas");
            System.out.println("8. Verificar se a Fila está Vazia");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida. Digite um número.");
                opcao = -1; // Reseta a opção
                continue; // Pula o resto do loop
            }

            switch (opcao) {
                case 1:
                    filaImpressora.adicionarDocumentoNormal();
                    break;
                case 2:
                    filaImpressora.adicionarDocumentoUrgente();
                    break;
                case 3:
                    filaImpressora.processarProximo();
                    break;
                case 4:
                    filaImpressora.processarUltimo();
                    break;
                case 5:
                    filaImpressora.visualizarFila();
                    break;
                case 6:
                    filaImpressora.imprimirTotalDocumentos();
                    break;
                case 7:
                    filaImpressora.imprimirTotalPaginas();
                    break;
                case 8:
                    if (filaImpressora.filaVazia()) {
                        System.out.println("A fila ESTÁ VAZIA.");
                    } else {
                        System.out.println("A fila NÃO ESTÁ VAZIA.");
                    }
                    break;
                case 0:
                    System.out.println("Encerrando o sistema.");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
            
            // Pequena pausa para o usuário ler o resultado
            if (opcao != 0) {
                System.out.print("(Pressione Enter para continuar...)");
                scanner.nextLine();
            }
        }
        scanner.close();
    }
}
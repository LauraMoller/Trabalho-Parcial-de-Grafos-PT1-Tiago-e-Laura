/*Autores: Tiago Segatti e Laura Soares Möller.*/

public class Grafo {

    public String tipoDoGrafo(int[][] matriz) {
        int n = matriz.length;
        boolean dirigido = false;
        boolean simples = true;
        boolean regular = true;
        boolean completo = true;
        boolean nulo = true;
        int[] graus = new int[n];
        int grauEsperado = -1;
        for (int i = 0; i < n; i++) {
            graus[i] = 0;
            for (int j = 0; j < n; j++) {
                if (matriz[i][j] != matriz[j][i]) {
                    dirigido = true;
                }
                if (i == j && matriz[i][j] != 0) {
                    simples = false;
                }
                if (matriz[i][j] > 1) {
                    simples = false;
                }
                if (matriz[i][j] != 0) {
                    nulo = false;
                }
                if (i == j && matriz[i][j] != 0) {
                    completo = false;
                }
                if (i != j && matriz[i][j] != 1) {
                    completo = false;
                }
                graus[i] += matriz[i][j];
            }
        }

        if (!dirigido) {
            for (int i = 0; i < n; i++) {
                graus[i] = 0;
                for (int j = 0; j < n; j++) {
                    graus[i] += matriz[i][j];
                }
            }
        }

        grauEsperado = graus[0];
        for (int g : graus) {
            if (g != grauEsperado) {
                regular = false;
                break;
            }
        }
        StringBuilder tipo = new StringBuilder("Tipo do grafo: ");
        tipo.append(dirigido ? "Dirigido" : "Não-dirigido").append(", ");
        tipo.append(simples ? "Simples" : "Multigrafo").append(", ");
        tipo.append(regular ? "Regular" : "Irregular").append(", ");
        tipo.append(completo ? "Completo" : "Não completo").append(", ");
        tipo.append(nulo ? "Nulo" : "Não nulo");
        return tipo.toString();
    }

    public String arestasDoGrafo(int[][] matriz) {
        int n = matriz.length;
        int count = 0;
        StringBuilder arestas = new StringBuilder();
        arestas.append("Conjunto de arestas:\n");
        boolean dirigido = false;
        for (int i = 0; i < n && !dirigido; i++) {
            for (int j = 0; j < n; j++) {
                if (matriz[i][j] != matriz[j][i]) {
                    dirigido = true;
                    break;
                }
            }
        }
        if (dirigido) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    for (int k = 0; k < matriz[i][j]; k++) {
                        arestas.append("(").append((i + 1)).append(" , ").append((j + 1)).append(")\n");
                        count++;
                    }
                }
            }
        } else {
            for (int i = 0; i < n; i++) {
                if (matriz[i][i] > 0) {
                    for (int k = 0; k < matriz[i][i]; k++) {
                        arestas.append("(").append((i + 1)).append(" , ").append((i + 1)).append(")\n");
                        count++;
                    }
                }
                for (int j = i + 1; j < n; j++) {
                    for (int k = 0; k < matriz[i][j]; k++) {
                        arestas.append("(").append((i + 1)).append(" , ").append((j + 1)).append(")\n");
                        count++;
                    }
                }
            }
        }

        if (count == 0)
            return "Número de arestas: 0\nConjunto de arestas: não possui arestas";

        return "Número de arestas: " + count + "\n" + arestas.toString();
    }

    public String grausDoVertice(int[][] matriz) {
        int n = matriz.length;
        String resultado = "";
        int grauDoGrafo = 0;
        boolean dirigido = false;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (matriz[i][j] != matriz[j][i]) {
                    dirigido = true;
                    break;
                }
            }
            if (dirigido)
                break;
        }

        if (dirigido) {
            int grauEntrada[] = new int[n];
            int grauSaida[] = new int[n];

            for (int v = 0; v < n; v++) {
                int entrada = 0;
                int saida = 0;

                for (int j = 0; j < n; j++) {
                    saida += matriz[v][j];
                }

                for (int i = 0; i < n; i++) {
                    entrada += matriz[i][v];
                }
                grauEntrada[v] = entrada;
                grauSaida[v] = saida;
            }

            for (int i = 0; i < n; i++) {
                grauDoGrafo += grauEntrada[i] + grauSaida[i];
                resultado += "grau de entrada(" + (i + 1) + ") = " + grauEntrada[i] + " e grau de saída(" + (i + 1)
                        + ") = "
                        + grauSaida[i];
                if (i < n - 1) {
                    resultado += ", ";
                } else {
                    resultado += ". ";
                }

            }

            boolean troca = true;
            int bolha;
            while (troca) {
                troca = false;
                for (int j = 0; j < n - 1; j++) {
                    if (grauEntrada[j] > grauEntrada[j + 1]) {
                        bolha = grauEntrada[j];
                        grauEntrada[j] = grauEntrada[j + 1];
                        grauEntrada[j + 1] = bolha;
                        troca = true;
                    }

                }
            }

            boolean t = true;
            while (t) {
                t = false;
                for (int j = 0; j < n - 1; j++) {
                    if (grauSaida[j] > grauSaida[j + 1]) {
                        bolha = grauSaida[j];
                        grauSaida[j] = grauSaida[j + 1];
                        grauSaida[j + 1] = bolha;
                        t = true;
                    }

                }
            }

            String sequenciaEntrada = "";
            String sequenciaSaida = "";
            for (int i = 0; i < n; i++) {
                sequenciaEntrada += grauEntrada[i];
                sequenciaSaida += grauSaida[i];
                if (i < n - 1) {
                    sequenciaEntrada += ", ";
                    sequenciaSaida += ", ";
                }
            }

            return "Grau do Grafo = " + grauDoGrafo + ".\nGraus de cada vértice: " + resultado
                    + "\nSequência dos Graus de Entrada: (" + sequenciaEntrada + ").\nSequência dos Graus de Saída: ("
                    + sequenciaSaida + ").";

        } else {
            int graus[] = new int[n];
            for (int i = 0; i < n; i++) {
                for (int j = i; j < n; j++) {
                    if (i == j) {
                        graus[i] += 2 * matriz[i][i];
                        grauDoGrafo += 2 * matriz[i][i];
                    } else if (j > i) {
                        graus[i] += matriz[i][j];
                        graus[j] += matriz[i][j];
                        grauDoGrafo += 2 * matriz[i][j];
                    }
                }
                resultado += "Grau do vértice (" + (i + 1) + ") = " + graus[i];
                if (i < n - 1) {
                    resultado += ", ";
                }
            }

            boolean troca = true;
            int bolha;
            while (troca) {
                troca = false;
                for (int j = 0; j < n - 1; j++) {
                    if (graus[j] > graus[j + 1]) {
                        bolha = graus[j];
                        graus[j] = graus[j + 1];
                        graus[j + 1] = bolha;
                        troca = true;
                    }

                }
            }

            String sequencia = "";
            for (int i = 0; i < n; i++) {
                sequencia += graus[i];
                if (i < n - 1) {
                    sequencia += ", ";
                }
            }
            return "Grau do Grafo = " + grauDoGrafo + ".\nGrau de cada vértice: " + resultado
                    + ".\nSequência de graus: (" + sequencia + ").";
        }

    }

    public String buscaEmProfundidade(int[][] matriz) {
        int n = matriz.length;
        String cor[] = new String[n];
        int d[] = new int[n];
        int f[] = new int[n];
        int tempo;
        String ordem = "Ordem de exploração dos vértices: ";

        for (int i = 0; i < n; i++) {
            cor[i] = "BRANCO";
        }
        tempo = 0;

        for (int i = 0; i < n; i++) {
            if (cor[i].equals("BRANCO")) {
                tempo = dfs(matriz, i, cor, d, f, tempo);
            }
        }

        boolean primeiro = true;
        for (int tempoAtual = 1; tempoAtual <= 2 * n; tempoAtual++) {
            for (int i = 0; i < n; i++) {
                if (d[i] == tempoAtual) {
                    if (!primeiro) {
                        ordem += ", ";
                    }
                    ordem += (i + 1);
                    primeiro = false;
                }
            }
        }

        return ordem + ".";
    }

    public int dfs(int[][] matriz, int i, String[] cor, int[] d, int[] f, int tempo) {
        cor[i] = "CINZA";
        tempo = tempo + 1;
        d[i] = tempo;
        for (int j = 0; j < matriz.length; j++) {
            if (matriz[i][j] == 1 && cor[j].equals("BRANCO")) {
                tempo = dfs(matriz, j, cor, d, f, tempo);
            }
        }
        cor[i] = "PRETO";
        tempo = tempo + 1;
        f[i] = tempo;
        return tempo;
    }

    
}

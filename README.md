# Binary Search Tree — PBL02

Projeto da disciplina de estruturas de dados (PUCPR), implementando um sistema de ranking de jogadores usando uma Árvore Binária de Busca (BST) com visualização gráfica em Java Swing.

## Funcionalidades

- **Inserir jogador** — adiciona um jogador com nickname e ranking à árvore
- **Buscar jogador** — localiza um jogador pelo nickname
- **Remover jogador** — remove um jogador da árvore com rebalanceamento correto
- **Exibir em ordem** — percurso inOrder impresso no console (ranking crescente)
- **Visualização gráfica** — janela Swing que desenha a árvore em tempo real, atualizando após cada inserção ou remoção

## Estrutura do Projeto

```
src/br/pucpr/PJBL2/
├── Main.java              # Ponto de entrada, menu via JOptionPane
├── BinarySearchTree.java  # Lógica da BST (insert, search, remove, inOrder)
├── Node.java              # Nó da árvore (player, left, right)
├── Player.java            # Entidade jogador (nickname, ranking)
└── GraficoDaArvore.java   # Painel Swing que desenha a árvore graficamente
```

## Como executar

### Pré-requisitos

- Java 17 ou superior
- IntelliJ IDEA (recomendado)

### Passos

1. Clone o repositório
2. Abra o projeto no IntelliJ IDEA
3. Execute a classe `Main`

O programa carrega automaticamente o arquivo `jogadores.csv` se ele estiver na raiz do projeto. Caso contrário, um conjunto padrão de jogadores é inserido.

## Formato do CSV

O arquivo `jogadores.csv` deve seguir o formato:

```
nickname,ranking
jogador,100
botA,50
botB,150
```

## Membros

- Lucas Azzolin Haubmann
- Vinicius de lima Teider

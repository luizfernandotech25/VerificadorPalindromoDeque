
# Verificador de Palíndromos com DEQUE

## 1. Descrição

Este projeto consiste em uma aplicação desenvolvida em Java para verificar se uma palavra, número, data ou frase é um palíndromo.

A implementação utiliza uma DEQUE (Double Ended Queue), estrutura de dados que permite a inserção e a remoção de elementos tanto no início quanto no fim.

## 2. Funcionamento

O programa recebe um texto informado pelo usuário, normaliza os caracteres e insere as letras e os números em uma DEQUE dinâmica.

Em seguida, compara os elementos das duas extremidades, removendo um elemento do início e outro do fim a cada iteração.

Se todos os pares de caracteres forem iguais, o conteúdo é considerado um palíndromo.

Na normalização, são desconsiderados espaços, sinais de pontuação, diferenças entre letras maiúsculas e minúsculas e acentos.

## 3. Estrutura do projeto

- `Main.java`: contém o menu de interação com o usuário.
- `NoDeque.java`: representa os nós da estrutura, armazenando o caractere e as referências para os nós anterior e próximo.
- `DequeDinamico.java`: implementa a DEQUE dinâmica circular, com operações de inserção e remoção nas duas extremidades.
- `VerificadorPalindromo.java`: realiza a normalização do texto e a verificação do palíndromo utilizando a DEQUE.
- `TesteDeque.java`: realiza testes das operações da estrutura de dados.

## 4. Tecnologias utilizadas

- Java
- JDK 26
- Apache NetBeans
- Estrutura de dados: DEQUE dinâmica circular, duplamente encadeada.

## 5. Testes

Foram realizados testes envolvendo:

- Palavras com e sem acentos.
- Frases com espaços e sinais de pontuação.
- Sequências numéricas.
- Datas.
- Entradas vazias e compostas apenas por símbolos.
- Operações de inserção, remoção e limpeza da DEQUE.

## 6. Execução

A classe principal da aplicação é `Main.java`.

O projeto pode ser aberto no Apache NetBeans como um projeto Java.

Para executar os testes específicos da estrutura de dados, utilize a classe `TesteDeque.java`.

# Faculdade UFG

Exercícios e trabalhos de disciplinas de Ciência da Computação na Universidade Federal de Goiás
(UFG) e de cursos de programação que fiz em paralelo. Cada pasta veio de um repositório separado,
com o histórico de commits preservado.

| Pasta | O que tem | Linguagem |
| --- | --- | --- |
| [`poo-java/`](poo-java) | Programação Orientada a Objetos: um sistema de pedidos que evolui em 7 atividades, de classes simples até herança (cliente PF e PJ), interfaces de pagamento e enums de status | Java |
| [`padroes-de-projeto/singleton/`](padroes-de-projeto/singleton) | Exemplo do padrão Singleton com uma classe de configuração | Java |
| [`logica-java/`](logica-java) | Listas de lógica de programação: condicionais, laços, vetores e matrizes | Java |
| [`cpp-meninas-na-programacao/`](cpp-meninas-na-programacao) | Listas do curso Meninas na Programação: estruturas de dados, ordenação, busca binária, two pointers e soma de prefixos | C++ |

## Como rodar

Os exercícios em Java não usam dependências externas. Dentro da pasta de uma atividade:

```bash
javac *.java
java Main   # ou a classe que tem o método main, por exemplo SistemaPedidos
```

Os de C++:

```bash
g++ -std=c++17 exercicio1.cpp -o exercicio1 && ./exercicio1
```

Os projetos maiores ficam em repositórios próprios: veja o [meu perfil](https://github.com/H3veKar).

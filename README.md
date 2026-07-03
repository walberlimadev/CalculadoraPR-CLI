# CalculadoraPR-CLI 🏋️‍♂️💻

Uma ferramenta em linha de comando (CLI) desenvolvida em Java para automatizar o cálculo de percentuais de carga baseados no PR (Personal Record) de atletas de CrossFit e Levantamento de Peso Olímpico (LPO).

Este projeto foi criado com o objetivo de resolver um problema real do dia a dia no Box: eliminar as contas de cabeça ou o uso de calculadoras comuns no meio do treino, fornecendo uma planilha de periodização instantânea de 40% a 100% da carga máxima.

## 🚀 Funcionalidades

- **Entrada Dinâmica:** O usuário informa o nome do exercício (ex: *Back Squat*, *Snatch*, *Clean*) e a carga máxima atual (PR) em KG.
- **Processamento Automático (Loop):** Utiliza uma estrutura de repetição (`for`) para calcular as cargas de 5% em 5% de forma automatizada.
- **Saída Formatada:** Exibe uma tabela limpa e organizada no console usando formatação de dados flutuantes (`printf`).

## 🛠️ Tecnologias Utilizadas

- **Java 21** (JDK 21)
- **Scanner** (para captura de dados no console)
- **Estruturas de Repetição (`for`)**
- **Formatação de Dados (`System.out.printf`)**

## 💻 Como Executar o Projeto

1. Certifique-se de ter o Java JDK 21 ou superior instalado em sua máquina.
2. Clone este repositório:
   ```bash
   git clone [https://github.com/walberlimadev/calculadora-pr-cli.git](https://github.com/walberlimadev/calculadora-pr-cli.git)

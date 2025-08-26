Aplicação Cliente/Servidor de Sorteio da MegaSena em Java
Este projeto consiste em uma aplicação cliente/servidor simples, desenvolvida em Java, que simula um sorteio da MegaSena. O servidor gera seis números aleatórios e únicos, e o cliente se conecta para receber e exibir esses números.

🎯 Objetivo do Projeto
O objetivo principal é demonstrar a comunicação de rede básica usando Sockets TCP em Java. A aplicação implementa um protocolo simples onde o cliente faz uma requisição e o servidor responde com um conjunto de dados (os números sorteados) em um formato específico (array de bytes).

✨ Funcionalidades
Arquitetura Cliente/Servidor: Comunicação baseada em Sockets TCP.

Geração de Números Únicos: O servidor garante que não haja números repetidos no sorteio, utilizando a classe java.util.Random e a estrutura de dados HashSet.

Transmissão Eficiente: Os números são enviados de forma compacta em um byte[] de 6 posições.

Suporte a Múltiplos Clientes: O servidor é multithreaded (através de um loop while(true)), permitindo que ele atenda a múltiplos clientes em sequência sem precisar ser reiniciado.

🛠️ Pré-requisitos
Para compilar e executar a aplicação, você precisa ter o Java Development Kit (JDK) instalado em sua máquina.

🚀 Como Executar
Siga os passos abaixo para compilar e rodar a aplicação localmente.

1. Clone o Repositório
git clone https://github.com/seu-usuario/seu-repositorio.git
cd seu-repositorio

2. Compile os Arquivos Java
Abra um terminal na pasta raiz do projeto e execute o seguinte comando para compilar as classes do servidor e do cliente:

javac MegaSenaServer.java MegaSenaClient.java

3. Inicie o Servidor
Em um terminal, execute a classe do servidor. O servidor deve ser iniciado primeiro, pois ele ficará aguardando por conexões.

java MegaSenaServer

O terminal do servidor exibirá a seguinte mensagem, indicando que está pronto para receber conexões:

Servidor MegaSena iniciado. Aguardando conexões na porta 12345...

4. Inicie o Cliente
Abra um novo terminal e execute a classe do cliente. Ele irá se conectar ao servidor, receber a resposta e exibir os números sorteados.

java MegaSenaClient

O terminal do cliente exibirá a mensagem de conexão, seguida pelos números recebidos do sorteio.

Após a execução, o servidor finalizará a conexão com o cliente atual e voltará ao estado de espera para aceitar novas requisições. Você pode executar o cliente quantas vezes quiser para obter novos sorteios.

📂 Estrutura do Código
MegaSenaServer.java: Contém toda a lógica do servidor. Ele inicializa o ServerSocket, escuta por conexões na porta 12345, gera os 6 números únicos e os envia através de um DataOutputStream.

MegaSenaClient.java: Contém a lógica do cliente. Ele estabelece uma conexão Socket com o servidor, aguarda e lê o byte[] de resposta usando um DataInputStream, e por fim, exibe os números na tela.

📄 Licença
Este projeto está sob a licença MIT. Veja o arquivo LICENSE para mais detalhes.

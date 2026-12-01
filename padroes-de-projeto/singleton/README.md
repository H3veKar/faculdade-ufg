# 🧩 Padrão de Projeto Singleton - Exemplo em Java

Este repositório apresenta uma **implementação simples do padrão de projeto Singleton**, utilizando a classe `Configuracao` como exemplo.  
O objetivo é garantir que apenas **uma única instância** da classe exista durante toda a execução do programa.

---

## 💡 Conceito

O **Singleton** é um padrão de projeto criacional que assegura que uma classe tenha **apenas uma instância global** e fornece um ponto de acesso único a ela.  
Ele é muito utilizado para **configurações**, **gerenciamento de logs**, **conexões com banco de dados**, entre outros.

---

## ⚙️ Funcionamento da classe `Configuracao`

- Possui um **construtor privado**, impedindo que outras classes criem novas instâncias.  
- O método estático `getInstance()` verifica se já existe uma instância; se não, cria uma nova.  
- Todos os acessos à classe passam por esse método, garantindo que **sempre será o mesmo objeto**.  
- Contém atributos globais do sistema:
  - Idioma  
  - Tema  
  - Volume  
  - Notificações  

---


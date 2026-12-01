public class Main {
    public static void main(String[] args) {
        // Acessando a única instância
        Configuracao config1 = Configuracao.getInstance();
        config1.setIdioma("Inglês");
        config1.setTema("Escuro");
        config1.setVolume(80);
        config1.setNotificacoes(false);

        // Outro acesso ao mesmo objeto
        Configuracao config2 = Configuracao.getInstance();
        config2.setIdioma("Francês"); // altera o idioma na única instância, afeta config1 também

        // Exibindo configurações
        config1.mostrarConfiguracoes();
        System.out.println();
        // Demostrando que config1 e config2 sao referecias para o mesmo objeto
        config2.mostrarConfiguracoes();
    }
}

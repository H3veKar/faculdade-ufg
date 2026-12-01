public class Configuracao {
    // Instância única (estática)
    private static Configuracao instance;

    // Atributos globais do sistema
    private String idioma = "PT-BR";
    private String tema = "Claro";
    private int volume = 50;
    private boolean notificacoes = true;

    // Construtor privado (ninguém pode instanciar fora daqui)
    private Configuracao() {}

    // Metodo que retorna sempre a mesma instância
    public static Configuracao getInstance() {
        if (instance == null) {
            instance = new Configuracao();
        }
        return instance;
    }

    // Getters e Setters
    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }

    public boolean getNotificacoes() {
        return notificacoes;
    }

    public void setNotificacoes(boolean notificacoes) {
        this.notificacoes = notificacoes;
    }

    //Metodo para exibir todas as configuracoes
    public void mostrarConfiguracoes() {
        System.out.println("Idioma: " + idioma);
        System.out.println("Tema: " + tema);
        System.out.println("Volume: " + volume);
        if (notificacoes) {
            System.out.println("Notificações: Ativadas");
        } else {
            System.out.println("Notificações: Desativadas");
        }
    }
}

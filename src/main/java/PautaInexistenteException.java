public class PautaInexistenteException extends Exception {

    public PautaInexistenteException() {
        super("Pauta inexistente!");
    }

    public PautaInexistenteException(String mensagem) {
        super(mensagem);
    }
}

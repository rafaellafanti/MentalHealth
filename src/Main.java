import SistemaControllers.SistemaController;
import SolicitacaoRepositories.SolicitacaoRepository;
import SolicitacaoServices.SolicitacaoService;

public class Main {

    public static void main(String[] args) {

        SolicitacaoRepository repo = new SolicitacaoRepository();
        SolicitacaoService service = new SolicitacaoService(repo);
        SistemaController controller = new SistemaController(service);

        controller.menu();
    }
}
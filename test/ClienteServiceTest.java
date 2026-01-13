import dao.ClienteDAOMock;
import dao.IClienteDAO;
import domain.Cliente;
import exception.TipoChaveNaoEncontradaException;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import services.ClienteService;
import services.IClienteService;

public class ClienteServiceTest {
    private IClienteService clienteService;
    private Cliente cliente;

    public ClienteServiceTest() {
        IClienteDAO dao = new ClienteDAOMock();
        clienteService = new ClienteService(dao);
    }

    @Before
    public void init() {
        cliente= new Cliente();
        cliente.setCpf(12345678911L);
        cliente.setNome("Matheus");
        cliente.setTelefone(85982134587L);
        cliente.setEndereco("Rua Fortaleza");
        cliente.setNumeroEndereco(10);
        cliente.setCidade("Fortaleza");
        cliente.setEstado("Ceará");
    }

    @Test
    public void pesquisarCliente(){
        Cliente clienteConsultado = clienteService.buscarPorCPF(cliente.getCpf());
        Assert.assertNotNull(clienteConsultado);
    }

    @Test
    public void salvarCliente() throws TipoChaveNaoEncontradaException {
       Boolean retorno = clienteService.salvar(cliente);
       Assert.assertTrue(retorno);
    }

    @Test
    public void excluirCliente(){
        clienteService.excluir(cliente.getCpf());
    }

    @Test
    public void alterarCliente() throws TipoChaveNaoEncontradaException {
        cliente.setNome("Matheus A");
        clienteService.alterar(cliente);

        Assert.assertEquals("Matheus A", cliente.getNome());
    }
}

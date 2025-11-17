package br.com.infnet.ex03;

public class Pedido {
    private final Cliente cliente;

    public Pedido(Cliente cliente) {
        if (cliente == null) {
            this.cliente = new ClienteInexistente();
        } else {
            this.cliente = cliente;
        }
    }
    public String getNomeCliente() {
        return cliente.getNome();
    }
}

/*
Criei uma interface de Cliente com a função getNome(), criei duas classes, uma para clientes existentes/válidos e uma
para clientes não validos/inexistentes. No construtor da classe pedido eu fiz a verificação, se o cliente não existir(for null)
ele cria uma instância de ClienteInexistente que retorna uma mensagem: "O cliente não existe". Se o cliente existir ele segue
normalmente e usa a classe ClienteValido, um exemplo mais simples: Pedido pedido = new Pedido(new ClienteExistente("fulano")), isso só
me referindo a usar isso no App("na unha"), normalmente ele entraria num fluxo com a busca no banco de dados
 */
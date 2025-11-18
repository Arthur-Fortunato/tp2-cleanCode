package br.com.infnet.ex10;

public class Monitoramento {
    private int contadorAcessos = 0;

    public int getContadorAcessos() {
        return contadorAcessos;
    }

    public void acrescer() {
        contadorAcessos++;
    }
}

/*
O "getContadorAcessos" misturava consulta com a mudança no valor, num sistema a consulta e o acréscimo devem ser separados
e não feitos em conjunto.
Basicamente o que eu fiz foi separar a consulta do acréscimo, separando a responsabilidade
*/
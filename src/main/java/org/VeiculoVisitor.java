package org;

public class VeiculoVisitor implements Visitor {

    public String exibir(Veiculo veiculo) {
        return veiculo.aceitar(this);
    }

    @Override
    public String exibirCarro(Carro carro) {
        return "Carro{modelo='" + carro.getModelo() + "', portas=" + carro.getPortas() + "}";
    }

    @Override
    public String exibirMoto(Moto moto) {
        return "Moto{modelo='" + moto.getModelo() + "', cilindradas=" + moto.getCilindradas() + "}";
    }

    @Override
    public String exibirCaminhao(Caminhao caminhao) {
        return "Caminhao{modelo='" + caminhao.getModelo() + "', capacidadeToneladas=" + caminhao.getCapacidadeToneladas() + "}";
    }
}


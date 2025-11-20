package org;

public class Caminhao implements Veiculo {

    private String modelo;
    private float capacidadeToneladas;

    public Caminhao(String modelo, float capacidadeToneladas) {
        this.modelo = modelo;
        this.capacidadeToneladas = capacidadeToneladas;
    }

    public String getModelo() {
        return modelo;
    }

    public float getCapacidadeToneladas() {
        return capacidadeToneladas;
    }

    @Override
    public String aceitar(Visitor visitor) {
        return visitor.exibirCaminhao(this);
    }
}


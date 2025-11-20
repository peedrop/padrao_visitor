import org.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VeiculoVisitorTest {

    @Test
    void deveExibirCarro() {
        Carro carro = new Carro("Civic", 4);

        VeiculoVisitor visitor = new VeiculoVisitor();
        assertEquals("Carro{modelo='Civic', portas=4}", visitor.exibir(carro));
    }

    @Test
    void deveExibirMoto() {
        Moto moto = new Moto("Hornet", 600);

        VeiculoVisitor visitor = new VeiculoVisitor();
        assertEquals("Moto{modelo='Hornet', cilindradas=600}", visitor.exibir(moto));
    }

    @Test
    void deveExibirCaminhao() {
        Caminhao caminhao = new Caminhao("Actros", 25.5f);

        VeiculoVisitor visitor = new VeiculoVisitor();
        assertEquals("Caminhao{modelo='Actros', capacidadeToneladas=25.5}", visitor.exibir(caminhao));
    }
}

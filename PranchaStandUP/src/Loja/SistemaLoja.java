package Loja;

public class SistemaLoja {

    public static void main(String[] args) {

        // 1. Criar a primeira prancha
        Prancha b1 = new Prancha();
        b1.nome = "Velox";
        b1.cor = "Branca & Verde";
        b1.modelo = "Profissional";
        b1.estilo = "Speed";
        b1.tamanho = 22;
        b1.inflavel = false;

        // 2. Criar a segunda prancha
        Prancha b2 = new Prancha();
        b2.nome = "OceanFly";
        b2.cor = "Azul";
        b2.modelo = "Iniciante";
        b2.estilo = "Surf";
        b2.tamanho = 20;
        b2.inflavel = true;
        
     // 2. Criar a terceira prancha
        Prancha b3 = new Prancha();
        b3.nome = "OceanProof";
        b3.cor = "Amarela";
        b3.modelo = "Iniciante";
        b3.estilo = "SurfProfissional";
        b3.tamanho = 21;
        b3.inflavel = true;
        
        

        // 3. Criar o primeiro pedido
        Pedido p1 = new Pedido();
        p1.numeroPedido = 1200;
        p1.cliente = "Jarbas Cardoso Leal Filho";
        p1.idade = 35;
        p1.pagamento = "Cartão de Crédito";
        p1.frete = "Incluso";

        // ligar pedido à prancha
        p1.prancha = b1;

        // 4. Criar o segundo pedido
        Pedido p2 = new Pedido();
        p2.numeroPedido = 1201;
        p2.cliente = "Ana Oliveira";
        p2.idade = 28;
        p2.pagamento = "Pix";
        p2.frete = "Sedex";
        
        // 4. Criar o segundo pedido
        Pedido p3 = new Pedido();
        p3.numeroPedido = 1209;
        p3.cliente = "Ana Clara";
        p3.idade = 27;
        p3.pagamento = "Pix";
        p3.frete = "Sedex";
        
        p3.prancha=b3;

        // ligar pedido à prancha
        p2.prancha = b2;

        // 5. Mostrar dados do primeiro pedido
        System.out.println("====== Pedido 1 ======");
        System.out.println("Cliente: " + p1.cliente);
        System.out.println("Prancha: " + p1.prancha.nome);
        System.out.println("Cor: " + p1.prancha.cor);
        System.out.println("Tamanho: " + p1.prancha.tamanho);

        // 6. Mostrar dados do segundo pedido
        System.out.println("\n====== Pedido 2 ======");
        System.out.println("Cliente: " + p2.cliente);
        System.out.println("Prancha: " + p2.prancha.nome);
        System.out.println("Cor: " + p2.prancha.cor);
        System.out.println("Tamanho: " + p2.prancha.tamanho);
        
        System.out.println("\n====== Pedido 3 ======");
        System.out.println("Cliente: " + p3.cliente);
        System.out.println("Prancha: " + p3.prancha.nome);
        System.out.println("Cor: " + p3.prancha.cor);
        System.out.println("Tamanho: " + p3.prancha.tamanho);


    }
}
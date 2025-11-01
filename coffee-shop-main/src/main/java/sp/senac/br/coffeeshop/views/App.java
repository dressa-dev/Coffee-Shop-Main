package model;

import java.util.List;

public class App {
    public static void main(String[] args) {
        List<String> itensPedido = List.of("milk", "chantilly");
        OrderService orderService = new OrderService(itensPedido);
        Coffee meuCafe = orderService.getOrder();

        System.out.println("🧾 Pedido final:");
        System.out.println("Nome: " + meuCafe.getName());
        System.out.println("Descrição: " + meuCafe.getDescription());
        System.out.println("Preço total: R$ " + meuCafe.getPrice());
        System.out.println("Imagem: " + meuCafe.getImageUrl() + ".png");
    }
}


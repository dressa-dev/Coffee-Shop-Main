package src.main.java.sp.senac.br.coffeeshop.service;

import java.util.List;

import model.Chantilly;
import model.Coffee;
import model.Milk;
import model.SimpleCoffee;

public class OrderService {

    private List<String> items; // lista dos itens escolhidos no pedido

    public OrderService(List<String> items) {
        this.items = items;
    }

    public Coffee getOrder() {
        // 1️⃣ Se a lista estiver vazia, retorna um "placeholder"
        if (items == null || items.isEmpty()) {
            return new Coffee() {
                @Override
                public String getName() {
                    return "Nenhum café selecionado";
                }

                @Override
                public String getImageUrl() {
                    return "placeholder";
                }

                @Override
                public String getDescription() {
                    return "Escolha um café para começar seu pedido!";
                }

                @Override
                public double getPrice() {
                    return 0.0;
                }
            };
        }

        // 2️⃣ Cria o café base
        Coffee coffee = new SimpleCoffee();

        // 3️⃣ Adiciona os decoradores conforme os itens
        for (String item : items) {
            if (item.equalsIgnoreCase("milk")) {
                coffee = new Milk(coffee);
            } else if (item.equalsIgnoreCase("chantilly")) {
                coffee = new Chantilly(coffee);
            }
        }

        // 4️⃣ Retorna o café totalmente decorado
        return coffee;
    }
}

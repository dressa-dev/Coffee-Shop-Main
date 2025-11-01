package src.main.java.sp.senac.br.coffeeshop.service;

import java.util.ArrayList;
import java.util.List;

import model.Chantilly;
import model.Coffee;
import model.Milk;
import model.SimpleCoffee;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final List<Coffee> products = new ArrayList<>();

    @PostConstruct
    public void init(){

        products.addAll(List.of(
                new SimpleCoffee(),
                new Chantilly(null),
                new Milk(null)
        ));
    }

    public List<Coffee> getAllProducts(){
        return products;
    }

}

package com.ffucks.services;

import com.ffucks.entities.Item;
import com.ffucks.entities.Order;
import com.ffucks.repositories.ItemRepository;
import com.ffucks.repositories.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderWithoutFlush {

    private final OrderRepository orderRepository;
    private final ItemRepository itemRepository;

    public OrderWithoutFlush(OrderRepository orderRepository, ItemRepository itemRepository) {
        this.orderRepository = orderRepository;
        this.itemRepository = itemRepository;
    }

    @Transactional
    public void createOrder() {
        // 1) Cria o Pedido
        Order order = new Order();
        order.setDescription("Compra #123");
        orderRepository.save(order);

        // 2) Cria o Item já apontando para o Pedido
        Item item = new Item();
        item.setName("Mouse Gamer");
        item.setOrder(order);               // <- FK preenchida antes de sincronizar
        itemRepository.save(item);

        // Sem flush manual: o Hibernate vai
        // - gerar INSERT do Pedido
        // - depois INSERT do Item (com pedido_id correto)
        // - fazer tudo no flush de commit da transação
    }
}

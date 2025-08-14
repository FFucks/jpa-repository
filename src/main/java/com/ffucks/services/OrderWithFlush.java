package com.ffucks.services;

import com.ffucks.entities.Item;
import com.ffucks.entities.Order;
import com.ffucks.repositories.ItemRepository;
import com.ffucks.repositories.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderWithFlush {

    private final OrderRepository orderRepository;
    private final ItemRepository itemRepository;

    public OrderWithFlush(OrderRepository orderRepository, ItemRepository itemRepository) {
        this.orderRepository = orderRepository;
        this.itemRepository = itemRepository;
    }

    @Transactional
    public void createOrder() {
        Item item = new Item();
        item.setName("Mouse Gamer");
        itemRepository.save(item);

        // 2) Força sincronizar agora (péssima ideia aqui!)
        itemRepository.flush(); // <-- ERRO: INSERT de Item com pedido_id = NULL

        // 3) Só depois cria o Pedido e amarra o Item
        Order order = new Order();
        order.setDescription("Compra #123");
        orderRepository.save(order);

        item.setOrder(order);
        // (Mesmo que você salve/flush depois, já quebrou no flush anterior)
    }

}

package com.example.tdd;


import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class ShoppingCartTest {

    /*
    1 - ый пункт
    Для моего небольшого пет-проекта Gazon(аналог Ozon), который когда-то делал реализовал по TDD
    функционал корзины(ShoppingCart) с методами добавления товара, удаления и подсчёта общей стоимости.

    Было сложно  и не привычно снала писать тесты, долго сидел и не знал как подступиться.
    В итоге получилось написать рабочий код, который проходил тесты, но осталось впечатление, что код стал следовать тестам,
    что приводит к фиксация на реализации.
    Логика ShoppingCart была сделана от assert-ов, а не от бизнес-домена.
    Дальнейшее расширение будет хаотичным — тесты начнут ломаться от любой смены реализации.
    Как результат — «тесты ради тестов», а не ради смысла.
    Пользовательская перспектива никак не учитывается — нет сценариев использования.
     */
    @Test
    public void testAddItemToCart() {
        ShoppingCart cart = new ShoppingCart();
        cart.addItem("apple", 3.0);
        assertEquals(3.0, cart.total(), 0.01);
    }

    @Test
    public void testAddMultipleItems() {
        ShoppingCart cart = new ShoppingCart();
        cart.addItem("apple", 3.0);
        cart.addItem("banana", 2.0);
        assertEquals(5.0, cart.total(), 0.01);
    }

    @Test
    public void testRemoveItem() {
        ShoppingCart cart = new ShoppingCart();
        cart.addItem("apple", 3.0);
        cart.removeItem("apple");
        assertEquals(0.0, cart.total(), 0.01);
    }


/* ------------------------------------------------------------------------- */

    /*
    3-ий пункт
    Теперь начали с модели предметной области — сущностей и взаимодействий.
    И тесты, и код — производные от этой модели, а не друг от друга.
    Это позволяет тестам быть устойчивыми к смене реализации, а коду быть расширяемым.
    Код не "угадывает" тесты, он отражает бизнес-логику.
     */
    @Test
    public void cartIsInitiallyEmpty() {
        Cart cart = new Cart();
        assertEquals(BigDecimal.ZERO, cart.total().amount());
    }

    @Test
    public void cartCalculatesTotalOfSingleItem() {
        Product apple = new Product("Apple", Money.of("USD", 2.50));
        Cart cart = new Cart();
        cart.add(apple, 2);

        assertEquals(Money.of("USD", 5.00), cart.total());
    }

    @Test
    public void cartAggregatesMultipleItems() {
        Product apple = new Product("Apple", Money.of("USD", 2.50));
        Product banana = new Product("Banana", Money.of("USD", 1.00));
        Cart cart = new Cart();

        cart.add(apple, 2);    // $5.00
        cart.add(banana, 3);   // $3.00

        assertEquals(Money.of("USD", 8.00), cart.total());
    }

    @Test
    public void removingProductUpdatesTotal() {
        Product apple = new Product("Apple", Money.of("USD", 2.00));
        Cart cart = new Cart();
        cart.add(apple, 3);
        cart.remove(apple);

        assertEquals(Money.of("USD", 0.00), cart.total());
    }
}

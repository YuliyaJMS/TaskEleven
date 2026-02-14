package ru.netology.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {
    private Game game;
    private Player player1;
    private Player player2;
    private Player player3;

    @BeforeEach
    void setUp() {
        game = new Game();
        player1 = new Player(1, "Alice", 50);
        player2 = new Player(2, "Bob", 70);
        player3 = new Player(3, "Charlie", 50);
    }


    @Test
    void shouldThrowExceptionWhenFirstPlayerNotRegistered() {
        game.register(player2);
        assertThrows(NotRegisteredException.class, () -> {
            game.round("Alice", "Bob");
        });
    }

    @Test
    void shouldThrowExceptionWhenSecondPlayerNotRegistered() {
        game.register(player1);
        assertThrows(NotRegisteredException.class, () -> {
            game.round("Alice", "Bob");
        });
    }

    @Test
    void shouldThrowExceptionWhenBothPlayersNotRegistered() {
        assertThrows(NotRegisteredException.class, () -> {
            game.round("Alice", "Bob");
        });
    }


    @Test
    void shouldReturn1WhenFirstPlayerStronger() {
        game.register(new Player(4, "Strong", 100));
        game.register(player1);
        assertEquals(1, game.round("Strong", "Alice"));
    }

    @Test
    void shouldReturn2WhenSecondPlayerStronger() {
        game.register(player1);
        game.register(player2);
        assertEquals(2, game.round("Alice", "Bob"));
    }

    @Test
    void shouldReturn0WhenPlayersEqualStrength() {
        game.register(player1);
        game.register(player3);
        assertEquals(0, game.round("Alice", "Charlie"));
    }


    @Test
    void shouldHandleMultipleRegistrationsCorrectly() {
        game.register(player1);
        game.register(player2);
        game.register(player3);


        assertEquals(2, game.round("Alice", "Bob"));
        assertEquals(0, game.round("Alice", "Charlie"));
        assertEquals(1, game.round("Bob", "Charlie"));
    }
}
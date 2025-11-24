import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class GameTest {
    @Test
    public void firstPlayerWin() {
        Game game = new Game();
        Player player1 = new Player(1, "Ivan", 10);
        Player player2 = new Player(2, "Petr", 5);
        game.register(player1);
        game.register(player2);
        int actual = game.round("Ivan", "Petr");
        Assertions.assertEquals(1, actual);
    }
    @Test
    public void firstPlayerNotRegister() {
        Game game = new Game();
        Player player2 = new Player(2, "Петр", 10);
        game.register(player2);

        NotRegisteredException exception = Assertions.assertThrows(NotRegisteredException.class,
                () -> game.round("Иван", "Петр"));

        Assertions.assertTrue(exception.getMessage().contains("Иван"));
    }
    @Test
    public void secondPlayerNotRegister() {
        Game game = new Game();
        Player player1 = new Player(1, "Иван", 10);
        game.register(player1);

        NotRegisteredException exception = Assertions.assertThrows(NotRegisteredException.class,
                () -> game.round("Иван", "Петр"));

        Assertions.assertTrue(exception.getMessage().contains("Петр"));
    }
    @Test
    public void bothPlayerNotRegister() {
        Game game = new Game();

        NotRegisteredException exception = Assertions.assertThrows(NotRegisteredException.class,
                () -> game.round("Иван", "Петр"));
        Assertions.assertNotNull(exception);
        Assertions.assertTrue(exception.getMessage().contains("не зарегистрирован"));
    }
    @Test
    public void secondPlayerWin() {
        Game game = new Game();
        Player player1 = new Player(1, "Иван", 5);
        Player player2 = new Player(2, "Петр", 10);

        game.register(player1);
        game.register(player2);

        int actual = game.round("Иван", "Петр");
        Assertions.assertEquals(2, actual);
    }
    @Test
    public void bothPlayerWin() {
        Game game = new Game();
        Player player1 = new Player(1, "Иван", 10);
        Player player2 = new Player(2, "Петр", 10);

        game.register(player1);
        game.register(player2);

        int actual = game.round("Иван", "Петр");
        Assertions.assertEquals(0, actual);
    }
    @Test
    public void playerToString() {
        Player player = new Player(1, "Иван", 10);
        String result = player.toString();

        Assertions.assertNotNull(result);
        Assertions.assertTrue(result.contains("Иван"));
        Assertions.assertTrue(result.contains("1"));
        Assertions.assertTrue(result.contains("10"));
    }
    @Test
    public void RegisterDuplicatePlayer() {
        Game game = new Game();
        Player player1 = new Player(1, "Иван", 10);
        game.register(player1);
        game.register(player1);
        int result = game.round("Иван", "Иван");
        Assertions.assertEquals(0, result);
    }
}

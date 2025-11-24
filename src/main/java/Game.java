import java.util.ArrayList;
import java.util.List;

public class Game {
    private List<Player> players = new ArrayList<>();

    public void register(Player player) {
        for (Player p : players) {
            if (p.getId() == player.getId()) {
                return;
            }
        }
        players.add(player);
    }
    private Player findByName(String playerName) {
        for (Player player : players) {
            if (player.getName().equals(playerName)) {
                return player;
            }
        }
        return null;
    }
    public int round(String playerName1, String playerName2) {
        Player player1 = findByName(playerName1);
        Player player2 = findByName(playerName2);
        if (player1 == null || player2 == null) {
            String unregisteredPlayer = player1 == null ? playerName1: playerName2;
            throw new NotRegisteredException("Игрок" + unregisteredPlayer + " не зарегистрирован");
        }
        if (player1.getStrength() > player2.getStrength()) {
            return 1;
        } else if (player1.getStrength() < player2.getStrength()){
            return 2;
        } else {
            return 0;
        }
    }
}

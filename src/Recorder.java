import java.util.HashMap;
import java.util.Map;

/**
 * 1.플레이어로부터 받은 점수를 저장한다(단순히 점수만 저장하면 된다)
 * 2.점수를 출력한다
 * 3.승자를 출력한다
 */
public class Recorder {

    Player player = new Player();
    FraudPlayer fraudPlayer = new FraudPlayer();
    int getPoint1;
    int getPoint2;
    Map<String,Integer> map = new HashMap<>();

    public int getPoint1() {
        getPoint1 = player.savePoint();
        return getPoint1;
    }
    public int getPoint2() {
        getPoint2 = fraudPlayer.savePoint();
        return getPoint2;
    }
    public Map<String, Integer> map(){
        map.put(player.normalPlayer , this.getPoint1());
        map.put(fraudPlayer.fraudPlayer , this.getPoint2());
        return map;
    }
    public void print(){
        System.out.println("[" + map.get(player.normalPlayer) + " : " + map.get(getPoint1()) + "점 " + map.get(fraudPlayer.fraudPlayer) + " : " + map.get(getPoint2()) + "점]");
    }
}



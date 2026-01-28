/**
 * 1.각 클래스로부터 객체 생성(인스턴스화)
 * 2.게임을 시작한다
 */
public class Main {
    public static void main(String[] args) {

        Judge judge = new Judge();

        Recorder recorder = new Recorder();

        System.out.println("게임 시작하겠습니다.");
        judge.gameCount();
        judge.gameStart();
        judge.roundGame();
        recorder.print();

    }
}
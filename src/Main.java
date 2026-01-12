
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        AudioPlayer audioPlayer = new AudioPlayer();

        audioPlayer.play("mp4", "Yüzüklerin Efendisi - İki Kule.mp4");
        audioPlayer.play("wbm","Harry Potter ve Ateş Kadehi.webm");
        audioPlayer.play("mov", "Harry Potter ve Ölüm Yadigarları.mov");

    }
}

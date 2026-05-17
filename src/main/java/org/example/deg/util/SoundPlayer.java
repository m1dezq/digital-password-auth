package org.example.deg.util;

import javafx.animation.PauseTransition;
import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;

import java.net.URL;

/**
 * Клас для роботи зі звуками:
 * - фонова музика (MediaPlayer, по колу)
 * - короткі звуки успіху / помилки (AudioClip)
 * При відтворенні ефекту фонова музика тимчасово приглушується.
 */
public class SoundPlayer {

    // Гучність фону
    private static final double NORMAL_BG_VOLUME = 0.4;   // звичайний рівень
    private static final double DUCKED_BG_VOLUME = 0.15;  // приглушення під час ефекту

    private static MediaPlayer backgroundPlayer;
    private static AudioClip successClip;
    private static AudioClip errorClip;

    static {
        init();
    }

    // Ініціалізація всіх звуків
    private static void init() {
        successClip = loadClip("/prin.mp3");
        errorClip   = loadClip("/oshibka.mp3");

        Media bgMedia = loadMedia("/background.mp3");
        if (bgMedia != null) {
            backgroundPlayer = new MediaPlayer(bgMedia);
            backgroundPlayer.setCycleCount(MediaPlayer.INDEFINITE); // крутиться по колу
            backgroundPlayer.setVolume(NORMAL_BG_VOLUME);
        }
    }

    // ---------- ПУБЛІЧНІ STATIC-МЕТОДИ ----------

    /** Запустити фонову музику (викликати один раз у App.start()). */
    public static void startBackground() {
        if (backgroundPlayer != null) {
            backgroundPlayer.play();
        }
    }

    /** Зупинити фонову музику (якщо колись треба буде). */
    public static void stopBackground() {
        if (backgroundPlayer != null) {
            backgroundPlayer.stop();
        }
    }

    /** Звук успішної дії + приглушення фону. */
    public static void playSuccess() {
        playEffectWithDuck(successClip, 1500); // 1.5 сек приглушення
    }

    /** Звук помилки + приглушення фону. */
    public static void playError() {
        playEffectWithDuck(errorClip, 1500);
    }

    // ---------- ВНУТРІШНА ЛОГІКА ----------

    private static AudioClip loadClip(String path) {
        try {
            URL url = SoundPlayer.class.getResource(path);
            System.out.println("Loading clip " + path + " -> " + url);
            if (url == null) {
                System.err.println("Не знайдено аудіофайл: " + path);
                return null;
            }
            AudioClip clip = new AudioClip(url.toExternalForm());
            clip.setVolume(1.0); // максимальна гучність кліпу
            return clip;
        } catch (Exception e) {
            System.err.println("Помилка завантаження кліпу " + path);
            e.printStackTrace();
            return null;
        }
    }

    private static Media loadMedia(String path) {
        try {
            URL url = SoundPlayer.class.getResource(path);
            System.out.println("Loading media " + path + " -> " + url);
            if (url == null) {
                System.err.println("Не знайдено медіафайл: " + path);
                return null;
            }
            return new Media(url.toExternalForm());
        } catch (Exception e) {
            System.err.println("Помилка завантаження медіа " + path);
            e.printStackTrace();
            return null;
        }
    }

    /** Програти ефект і тимчасово приглушити фон. */
    private static void playEffectWithDuck(AudioClip clip, int duckMillis) {
        if (clip == null) return;

        duckBackground(duckMillis);
        clip.play();
    }

    /** Приглушити фон на деякий час і потім повернути гучність. */
    private static void duckBackground(int millis) {
        if (backgroundPlayer == null) return;

        backgroundPlayer.setVolume(DUCKED_BG_VOLUME);

        PauseTransition pause = new PauseTransition(Duration.millis(millis));
        pause.setOnFinished(e -> backgroundPlayer.setVolume(NORMAL_BG_VOLUME));
        pause.play();
    }
}

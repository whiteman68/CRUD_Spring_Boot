package web;
//открытие бразуера автоматом
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.awt.Desktop;
import java.net.URI;

@Component
public class BrowserLauncher {

    @EventListener(ApplicationReadyEvent.class)
    public void openBrowser() {
        String url = "http://localhost:8080/users";
        try {
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(new URI(url));
            } else {
                String os = System.getProperty("os.name").toLowerCase();
                if (os.contains("mac")) {
                    Runtime.getRuntime().exec("open " + url);
                } else {
                    System.out.println("Нужно отрыть вручную: " + url);
                }
            }
        } catch (Exception e) {
            System.out.println("Эта ссылка автоматически не открылась URL: " + url);
            e.printStackTrace();
        }
    }
}
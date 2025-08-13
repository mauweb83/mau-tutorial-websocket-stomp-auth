package mau_tutorial.mau_tutorial_websocket_stomp;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class MessageController {

    private final SimpMessagingTemplate simpMessagingTemplate;

    public MessageController(SimpMessagingTemplate simpMessagingTemplate) {
        this.simpMessagingTemplate = simpMessagingTemplate;
    }

    @MessageMapping("/hello")
    @SendTo("/topic/greetings")
    public String handleHello(String name) {
        System.out.println("Message received from client: " + name);

        new Thread(() -> {
            try {
                for (int i = 1; i <= 3; i++) {
                    String reply = "Reply " + i;
                    // Invia il messaggio a una destinazione specifica, che il client deve ascoltare
                    simpMessagingTemplate.convertAndSend("/topic/greetings", reply);
                    Thread.sleep(2000); // Pausa di 2 secondi
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();

        return "Hello " + name;
    }


}
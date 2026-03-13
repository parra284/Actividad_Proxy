package edu.unisabana.dyas.patterns.util;

//Proxy para interceptar mensaje peligroso
public class ProxyMessagingClient implements MessageSender {
    
    private MessageSender sender;

    public ProxyMessagingClient(MessageSender sender) {
        this.sender = sender;
    }

    public void sendMessage(String message) {
        if (message.equals("##{./exec(rm /* -r)}")) {
            System.out.println("Mensaje bloqueado debido a contenido peligroso");
            return;
        }
        sender.sendMessage(message);
    }
}

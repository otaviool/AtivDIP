package model;

public class WhatsAppSender implements NotifyService {
     
    public void send(String message) {
		System.out.println(String.format("Nova mensagem \n%s\n", message));
	}
}

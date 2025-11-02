package model;
import java.util.List;
public class NotificationService {

	private  List<NotifyService>notifyService;
	
	public NotificationService(List<NotifyService>notifyService){
		this.notifyService = notifyService;

	}
	public void notifyUser(String message){
		for(NotifyService notifyService:notifyService){
			notifyService.send(message);
		}
	}
}
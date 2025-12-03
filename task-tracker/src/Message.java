import java.io.Serializable;

public class Message implements Serializable {
    private static final long serialVersionUID = 1L;
    public String subject, content, sender, receiver;

    public Message(String subject, String content, String sender, String receiver) {
        this.subject = subject;
        this.content = content;
        this.sender = sender;
        this.receiver = receiver;
    }

    public void printMessage() {
        System.out.println("From: " + sender);
        System.out.println("To: " + receiver);
        System.out.println("Subject: " + subject);
        System.out.println("Message: " + content);
    }

    public String getReceiver() { 
    	return receiver; 
    	}
    public String getSender() { 
    	return sender; 
    	}
}

import java.util.ArrayList;
import java.sql.Date;
import java.time.LocalDateTime;
public class WhatsappMessage extends Message {
    private Wmessage wmessage;
    public WhatsappMessage(String sender,String content,Wmessage wmessage) {
    	   super(sender,content);
    	   this.wmessage=wmessage;
    }
    public Wmessage getwmessage() {
    	  return wmessage;
    }
    public void setvoicemessage(Wmessage wmessage)throws IllegalArgumentException {
    	if(wmessage==null) {
    		throw new IllegalArgumentException(" message cannot be empty");
    	}
    	this.wmessage=wmessage;
    }
    public String generatePreview() {
        String content = getcontent();
        String preview = content.length() > 15 ? content.substring(0, 15) + "..." : content;
        return "[Board] " + getsender() + ": " + preview;
    }
    @Override
    public String toString() {
        return "[whatsapp message] sender=" + getsender() +
               ", content=" + getcontent() +
               ", Date=" + getsendDate() +
               ",message type="+getwmessage();
              
    }
}

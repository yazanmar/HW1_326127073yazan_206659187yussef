
import java.util.ArrayList;
import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;
public abstract class Message {
    private String sender;
    private String content;
    private LocalDate sendDate;
    private Date date;
    
     public String getsender() {
    	    return sender;
     }
     public void setsender(String sender)throws IllegalArgumentException{
    	   if(sender==null) {
    		   throw new IllegalArgumentException("sender's name cannot be empty");
    	   }
    	   this.sender=sender;
     }
     public String getcontent() {
 	    return content;
  }
     public void setcontent(String content)throws IllegalArgumentException{
  	   if(sender==null) {
  		   throw new IllegalArgumentException("sender's name cannot be empty");
  	   }
  	   this.content=content;
   }
     public Date getdate() {
    	   return date;
     }
     public void setdate (Date date)throws IllegalArgumentException{
    	    if(date==null) {
    	    	 throw new IllegalArgumentException("date cannot be empty");
    	    }
     }
     public LocalDate getsendDate() {
    	    return sendDate;
    	}
     public Message(String sender,String content) {
    	    setsender(sender);
    	    setcontent(content);
    	    this.sendDate=LocalDate.now();
     }
     public Message(String sender,String content,Date date) {
 	    setsender(sender);
 	    setcontent(content);
 	    setdate(date);
  }
     @Override
     public String toString() {
    	   return "sender's name:"+sender+",content:"+content+",date:"+sendDate;
     }
     public boolean find(ArrayList<String>words) {
    	 for(String word:words) {
    		 if( content.contains(word)) {
 	    	    return true;
 	     }
    	 }
    	    return false;
    	     
     }
    public abstract String generatePreview();

}




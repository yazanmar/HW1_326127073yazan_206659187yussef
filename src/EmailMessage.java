import java.util.ArrayList;
import java.sql.Date;
import java.time.LocalDateTime;
public class EmailMessage extends Message implements idigital {
  private String subject;
  private ArrayList<File> attachments;
  public EmailMessage(String sender, String content, String subject) {
      super(sender, content); 
      setsubject(subject);
}
  public EmailMessage(String sender, String content, String subject,Date date) {
      super(sender, content,date); 
      setsubject(subject);
}
  public String getsubject() { return subject; }
  public void setsubject(String subject)throws IllegalArgumentException {
	  if(subject==null) {
		  throw new IllegalArgumentException("subject name cannot be empty");
	  }
	  this.subject=subject;
  }
  public ArrayList<File> getAttachments() {
      return attachments;
  }
  @Override
  public String toString() {
      return "[EmailMessage] sender=" + getsender() +
             ", content=" + getcontent() +
             ", Date=" + getsendDate() +
             ",subject="+getsubject();
}
  @Override
  public String printCommunicationMethod() {
      return "Sent via email server";
  }
  @Override
  public String generatePreview() {
      return "[email] subject:" + getsubject() + "| " + "from:"+ getsender();
  }
  public void addAttachment(File file) {
	  
      attachments.add(file);
  }
  public void removeAttachment(File file)throws AttachmentException {
	  boolean found = false;
	    for (int i = attachments.size() - 1; i >= 0; i--) {
	        File att = attachments.get(i);
	        if(att.getfilename().equals(file.getfilename()) &&
	           att.getfiletype().equals(file.getfiletype())) {
	            attachments.remove(i); 
	            found = true;
	        }
	    }

	    if(!found) {
	        throw new AttachmentException("File not found in attachments: " + file);
	    }
  }
  
}

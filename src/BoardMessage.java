import java.time.LocalDateTime;
public class BoardMessage extends  Message{
  private PriorityType type;
  public BoardMessage(String sender, String content, PriorityType type) {
      super(sender, content); 
      this.type = type;
  }

  public PriorityType getType() { return type; }
  public void setType(PriorityType type) { this.type = type; }
  @Override
  public String generatePreview() {
      String content = getcontent();
      String preview = content.length() > 15 ? content.substring(0, 15) + "..." : content;
      return "[Board] " + getsender() + ": " + preview;
  }
  @Override
  public String toString() {
      return "[BoardMessage] sender=" + getsender() +
             ", content=" + getcontent() +
             ", Date=" + getsendDate() +
             ", type=" + type;
  }
}



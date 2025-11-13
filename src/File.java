
public class File {
   private String filename;
   private String filetype;
   
   public String getfilename() {
	   return filename;
   }
   public void setfilename(String filename)throws IllegalArgumentException {
	   if(filename==null) {
		   throw new IllegalArgumentException("file name cannot be empty");
	   }
	   this.filename=filename;
   }
   public String getfiletype() {
	   return filetype;
   }
   public void setfiletype(String filetype)throws IllegalArgumentException {
	   if(filetype==null) {
		   throw new IllegalArgumentException("file type name cannot be empty");
            }
	   this.filetype=filetype;
   }
   
    public File(String filename,String filetype) {
	  setfilename(filename);
	  setfiletype(filetype);
    }
    @Override
    public String toString() {
    	   return "FileName:"+filename+",FileType"+filetype;
    }
   
}

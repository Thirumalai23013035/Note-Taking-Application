
package models;

public class Notes {

    private int noteId;
    private String title;
    private String content;
    private User id;
    private boolean pinned;
    
    public Notes()
    {
    }

    public Notes(int noteId,String content)
    {
        this.noteId = noteId;
        this.content = content;
    }
    public int getNoteId() {
        return noteId;
    }
    
    public void setNoteId(int noteId) {
        this.noteId = noteId;
    }
    
    public User getId() {
            return id;
    }
    public void setId(User id) {
            this.id = id;
    }
    
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public boolean isPinned() {
        return pinned;
    }

    public void setPinned(boolean pinned) {
        this.pinned = pinned;
    }


    
    
}

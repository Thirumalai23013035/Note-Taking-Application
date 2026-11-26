package service;

import models.Notes;
import models.User;
import java.util.List;

public interface NoteService 
{
    
    void createNote(int noteId, String title, String content, User user);
    Notes viewNote(int noteId);
    void updateNote(int noteId,String title,String content,User user);
    void deleteNote(int noteId);
    List<Notes> viewAllNotes(User user);
    List<Notes> searchNotes(String keyword);
    void pinNote(int noteId, boolean pinned);
    
}

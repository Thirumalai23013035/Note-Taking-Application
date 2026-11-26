package service;

import models.Notes;
import models.User;
import repository.NoteRepo;
import java.util.ArrayList;
import java.util.List;

public class NoteServiceImple implements NoteService {

    private final NoteRepo repo;

    public NoteServiceImple(NoteRepo repo)
    {
        this.repo = repo;
    }

    @Override
    public void createNote(int noteId, String title, String content, User user)
    {
        if (user == null) {
            throw new IllegalArgumentException("User is required");
        }
        if (title == null) {
            throw new IllegalArgumentException("title is required");
        }

        Notes note = new Notes();
        note.setNoteId(noteId);
        note.setTitle(title);
        note.setContent(content);
        note.setId(user);
        repo.save(note);
    }

    @Override
    public Notes viewNote(int noteId)
    {
        return repo.findById(noteId);
    }

    @Override
    public void updateNote(int noteId, String title, String content, User user)
    {
        if (user == null)
        {
            throw new IllegalArgumentException("User is required");
        }

        Notes note = repo.findById(noteId);

        if (note == null)
        {
            throw new IllegalArgumentException("Note not found");
        }
        if (title == null)
        {
            throw new IllegalArgumentException("title is required");
        }
        if (content == null)
        {
            throw new IllegalArgumentException("content is required to update");
        }

        note.setTitle(title);
        note.setContent(content);
        repo.save(note);
    }

    @Override
    public void deleteNote(int noteId)
    {
        if (repo.findById(noteId) == null)
        {
            throw new IllegalArgumentException("Note not found");
        }

        repo.deleteById(noteId);
    }
    
    @Override
    public List<Notes> viewAllNotes(User user)
    {
        if (user == null)
        {
            throw new IllegalArgumentException("User is required");
        }

        List<Notes> userNotes = new ArrayList<>();
        for (Notes note : repo.findAll())
        {
            if (note.getId() != null && note.getId().getUserId() == user.getUserId())
            {
                userNotes.add(note);
            }
        }
        return userNotes;
    }

    @Override
    public List<Notes> searchNotes(String keyword)
    {
        if (keyword == null || keyword.trim().isEmpty())
        {
            throw new IllegalArgumentException("Search keyword is required");
        }
        return repo.search(keyword);
    }

    @Override
    public void pinNote(int noteId, boolean pinned)
    {
        Notes note = repo.findById(noteId);
        if (note == null)
        {
            throw new IllegalArgumentException("Note not found");
        }

        note.setPinned(pinned);
        repo.save(note);
    }

}

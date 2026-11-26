package repository;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import models.Notes;


public class NoteRepo {

    private final HashMap<Integer, Notes> map = new HashMap<>();

    public void save(Notes note)
    {
        if (note == null) {
            throw new IllegalArgumentException("Note cannot be null");
        }
        map.put(note.getNoteId(), note);
    }

    public Notes findById(int noteId)
    {
        return map.get(noteId);
    }

    public void deleteById(int noteId)
    {
        map.remove(noteId);
    }

    public List<Notes> findAll()
    {
        return new ArrayList<>(map.values());
    }

    public List<Notes> search(String keyword)
    {
        List<Notes> matches = new ArrayList<>();
        if (keyword == null)
        {
            return matches;
        }

        String searchText = keyword.toLowerCase(Locale.ROOT);
        for (Notes note : map.values())
        {
            String title = note.getTitle() == null ? "" : note.getTitle();
            String content = note.getContent() == null ? "" : note.getContent();

            if (title.toLowerCase(Locale.ROOT).contains(searchText)
                    || content.toLowerCase(Locale.ROOT).contains(searchText))
            {
                matches.add(note);
            }
        }
        return matches;
    }

    
    
}

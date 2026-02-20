package observer;

public interface BookAvailableObserver {
    void onBookAvailable(String isbn, String patronId);
}

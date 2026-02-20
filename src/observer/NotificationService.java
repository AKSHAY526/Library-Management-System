package observer;

import java.util.logging.Logger;

public class NotificationService implements BookAvailableObserver {
    private static final Logger logger = Logger.getLogger(NotificationService.class.getName());

    @Override
    public void onBookAvailable(String isbn, String patronId) {
        String message = "NOTIFICATION: Book [ISBN: " + isbn + "] is now available for Patron [ID: " + patronId + "]";
        System.out.println(message);
        logger.info(message);
    }
}

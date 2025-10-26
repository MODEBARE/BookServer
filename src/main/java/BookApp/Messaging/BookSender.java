package BookApp.Messaging;

import BookApp.Book;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

@Component
public class BookSender {

    private final JmsTemplate jmsTemplate;
    private final String DESTINATION = "bookQueue";

    public BookSender(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    public void sendBookEvent(String action, Book book){
        // You can send a simple text or the whole Book object if it's Serializable.
        // Easiest: send a String summary.
        String payload = action + " -> " +
                "isbn=" + book.getIsbn() +
                ", title=" + book.getTitle() +
                ", author=" + book.getAuthor() +
                ", price=" + book.getPrice();
        jmsTemplate.convertAndSend(DESTINATION, payload);
        System.out.println("SENT JMS MESSAGE: " + payload);
    }
}

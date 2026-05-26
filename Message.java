package message;

public class Message {

    private String recipient;
    private String messageText;
    private int messageId;
    private String messageHash;

    public Message(String recipient, String messageText, int messageId) {
        this.recipient = recipient;
        this.messageText = messageText;
        this.messageId = messageId;
        createMessageHash();
    }

    private void createMessageHash() {
        String firstWord = "";
        String lastWord = "";

        String[] words = messageText.split(" ");

        if (words.length > 0) {
            firstWord = words[0];
            lastWord = words[words.length - 1];
        }

        messageHash =
                messageId + ":" +
                recipient.substring(0, Math.min(3, recipient.length())) +
                ":" +
                firstWord.toUpperCase() +
                lastWord.toUpperCase();
    }

    // ── Checks message is not more than 250 characters ──────────────────────
    public String checkMessageLength() {
        if (messageText.length() <= 250) {
            return "Message ready to send.";
        } else {
            int excess = messageText.length() - 250;
            return "Message exceeds 250 characters by " + excess
                    + "; please reduce the size.";
        }
    }

    // ── Validates recipient is correctly formatted with international code ───
    public String checkRecipientNumber() {
        // Must start with + and contain only digits after that, min length 10
        if (recipient != null
                && recipient.startsWith("+")
                && recipient.substring(1).matches("\\d+")
                && recipient.length() >= 10) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not "
                    + "contain an international code. Please correct the "
                    + "number and try again.";
        }
    }

    // ── Returns the message ID as a labelled string ──────────────────────────
    public String printMessageId() {
        return "Message ID generated: " + messageId;
    }

    // ── Returns result string based on user action ───────────────────────────
    public String sentMessage(String option) {
        switch (option) {
            case "Send Message":
                return "Message successfully sent.";
            case "Disregard Message":
                return "Press 0 to delete the message.";
            case "Store Message":
                return "Message successfully stored.";
            default:
                return "Invalid option.";
        }
    }

    // ── Kept for backward compatibility (old stub) ───────────────────────────
    String checkMessageLength(String validMessage) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    // ── Getters ──────────────────────────────────────────────────────────────
    public int getMessageId()       { return messageId;    }
    public String getMessageHash()  { return messageHash;  }
    public String getRecipient()    { return recipient;    }
    public String getMessageText()  { return messageText;  }
}
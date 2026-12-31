package service;

import java.util.Comparator;
import java.util.PriorityQueue;
import model.*;

public class QueueManager {
    private final PriorityQueue<Token> queue = new PriorityQueue<>(
            Comparator.comparingInt(Token::priority).thenComparingInt(Token::number));
    private int lastToken = 0;

    public Token add(Patient p, Doctor d, Category c) {
        Token t = new Token(++lastToken, p, d, c);
        queue.add(t);
        return t;
    }

    public Token next() { return queue.poll(); }   // null when empty
}

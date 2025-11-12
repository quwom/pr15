import java.time.LocalDate;
import java.util.Collections;
import java.util.Set;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class Task_6 {
    private static Set<Letter> letters = new LinkedHashSet<>();

    public static void main(String[] args) {
        // информация о письмах (в порядке занесения в систему)
        letters.add(new Letter("Джон Смит", LocalDate.of(2021, 7, 7), "текст письма №1 ..."));
        letters.add(new Letter("Аманда Линс", LocalDate.of(2021, 6, 17), "текст письма №2 ..."));
        letters.add(new Letter("Джо Кью", LocalDate.of(2021, 7, 5), "текст письма №3 ..."));
        letters.add(new Letter("Мишель Фернандес", LocalDate.of(2021, 8, 23), "текст письма №4 ..."));

        printOrderedById(letters);
        printOrderedByDateReceived(letters);
    }

    private static void printOrderedById(Set<Letter> letters) {
        System.out.println("Все письма с сортировкой по ID: ");

        for (Letter letter : letters) {
            System.out.println("    * Письмо от " + letter.authorName + " поступило " + letter.dateReceived);
        }
    }

    private static void printOrderedByDateReceived(Set<Letter> letters) {
        System.out.println("Все письма с сортировкой по дате получения: ");

        // реализуйте этот метод
        Set<Letter> resultSet = new TreeSet<>(letters);
        for (Letter item : resultSet) {
            System.out.println(item);
        }
    }

    static class Letter implements Comparable<Letter>{
        public String authorName;      // имя отправителя
        public LocalDate dateReceived; // дата получения письма
        public String text;            // текст письма

        public Letter(String senderName, LocalDate dateReceived, String text) {
            this.authorName = senderName;
            this.dateReceived = dateReceived;
            this.text = text;
        }

        @Override
        public int compareTo(Letter element) {
            return this.dateReceived.compareTo(element.dateReceived);
        }

        @Override
        public String toString() {
            return "Letter{authorName=" + authorName + ", dateReceived="
                    + dateReceived + ", text=" + text + '}';
        }
    }
}

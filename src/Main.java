import edu.platform.lesson.VideoLesson;
import edu.platform.lesson.PdfLesson;
import edu.platform.lesson.QuizLesson;
import edu.platform.visitor.AnalyticsCollector;
import edu.platform.visitor.LessonVisitor;

public class Main {
    public static void main(String[] args) {
        VideoLesson v = new VideoLesson(900);
        PdfLesson p = new PdfLesson(20);
        QuizLesson q = new QuizLesson(10);

        LessonVisitor analytics = new AnalyticsCollector();

        v.accept(analytics);
        p.accept(analytics);
        q.accept(analytics);
    }
}

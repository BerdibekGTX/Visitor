package edu.platform.visitor;

import edu.platform.lesson.VideoLesson;
import edu.platform.lesson.PdfLesson;
import edu.platform.lesson.QuizLesson;

public class AnalyticsCollector implements LessonVisitor {

    @Override
    public void visit(VideoLesson video) {
        System.out.println("Video watch duration logged: " + video.getDuration() + " seconds");
    }

    @Override
    public void visit(PdfLesson pdf) {
        System.out.println("PDF pages logged: " + pdf.getPages());
    }

    @Override
    public void visit(QuizLesson quiz) {
        System.out.println("Quiz questions logged: " + quiz.getQuestionCount());
    }
}

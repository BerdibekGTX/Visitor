package edu.platform.visitor;

import edu.platform.lesson.VideoLesson;
import edu.platform.lesson.PdfLesson;
import edu.platform.lesson.QuizLesson;

public interface LessonVisitor {
    void visit(VideoLesson video);
    void visit(PdfLesson pdf);
    void visit(QuizLesson quiz);
}

package edu.platform.lesson;

public interface Lesson {
    void accept(edu.platform.visitor.LessonVisitor visitor);
}

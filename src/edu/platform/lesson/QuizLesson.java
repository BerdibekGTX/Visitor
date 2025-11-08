package edu.platform.lesson;

public class QuizLesson implements Lesson {
    private final int questionCount;

    public QuizLesson(int questionCount) {
        this.questionCount = questionCount;
    }

    public int getQuestionCount() {
        return questionCount;
    }

    @Override
    public void accept(edu.platform.visitor.LessonVisitor visitor) {
        visitor.visit(this);
    }
}

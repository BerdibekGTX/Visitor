package edu.platform.lesson;

public class VideoLesson implements Lesson {
    private final int duration;

    public VideoLesson(int duration) {
        this.duration = duration;
    }

    public int getDuration() {
        return duration;
    }

    @Override
    public void accept(edu.platform.visitor.LessonVisitor visitor) {
        visitor.visit(this);
    }
}

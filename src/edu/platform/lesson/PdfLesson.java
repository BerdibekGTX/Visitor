package edu.platform.lesson;

public class PdfLesson implements Lesson {
    private final int pages;

    public PdfLesson(int pages) {
        this.pages = pages;
    }

    public int getPages() {
        return pages;
    }

    @Override
    public void accept(edu.platform.visitor.LessonVisitor visitor) {
        visitor.visit(this);
    }
}

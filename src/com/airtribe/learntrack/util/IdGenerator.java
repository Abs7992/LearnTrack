package com.airtribe.learntrack.util;

public class IdGenerator {
    private static int studentIdCounter=1000;
    private static int courseIdCounter=6000;
    private static int enrollmentIdCounter = 1;


    private IdGenerator(){}

    public static String getNextStudentId(){
        return "St" + studentIdCounter++;
    }
    public static String getNextCourseId(){
        return "Co" + courseIdCounter++;
    }

    public static String getNextEnrollmentId() {
        return "En" + enrollmentIdCounter++;
    }
}

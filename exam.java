/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project.g25;

/**
 *
 * @author LENOVO
 */

public class exam {
    private String university = "AAU";
    private String department = "SYSTEM & COMPUTER ENGINEERING";
    private String title = "PROGRAMING WITH JAVA";
    private String type = "Final exam";
    private String duration = "3 HOURS";
    question [] questions;
    int questionCount;
    int maxQuestion = 5;
    
    
    public exam() {
        this.questions = new question[maxQuestion];
        questionCount = 0;
    }

    public String getUniversity() {
        return university;
    }

    public void setUniversity(String university) {
        this.university = university;
    }

    public String getDeartment() {
        return department;
    }

    public void setDeartment(String department) {
        this.department = department;
    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }


    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }
    
    public void addQuestion(question q) {
    if (questionCount < questions.length){
        questions[questionCount] =  q;
        questionCount++;
}
    }
   public void  displayexam(){
       System.out.println("بسم الله الرحمن الرحيم");  
       System.out.println(university);
       System.out.println(department);
       System.out.println(title);
       System.out.println(type);
       System.out.println(duration);
   }
    public void displayquestion(){
        for (int i=0 ; i<questionCount ; i++){
           questions[i].display(i + 1);
        }
    } 
    
}
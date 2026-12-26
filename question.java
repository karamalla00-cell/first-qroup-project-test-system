/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project.g25;

/**
 *
 * @author LENOVO
 */
public class question {
    private String questionText;
    int choiceCount;
    private int maxChoice;
    choice [] choices;

    public question(String questionText, int maxChoice) {
        this.questionText = questionText;
        this.maxChoice = maxChoice;
        this.choices = new choice [maxChoice];
        choiceCount = 0;
    }

    public String getQuestionText() {
        return questionText;
    }

    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

    public int getMaxChoice() {
        return maxChoice;
    }

    public void setMaxChoice(int maxChoice) {
        this.maxChoice = maxChoice;
    }
         
     public void addchoice(choice c) {
    if (choiceCount < choices.length){
        choices[choiceCount] =  c;
        choiceCount++;
}
     }
    public void display(int number) {
    System.out.println(number + ") " + questionText);
    for (int i = 0; i < choiceCount; i++) {
        char letter = (char) ('a' + i);
        System.out.println("   " + letter + ". " + choices[i].getChoiceText());
    }
    System.out.println();
}

    public boolean checkAnswer(char letter) {
    int index = Character.toLowerCase(letter) - 'a';
    if (index < 0 || index >= choiceCount) {
        return false;
    }
    return choices[index].isIsCorrect();
}
}
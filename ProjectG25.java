/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package project.g25;
import javax.swing.JOptionPane;

public class ProjectG25 {
    public static void main(String[] args) {
        javax.swing.UIManager.put("OptionPane.minimumSize", new java.awt.Dimension(600, 300));
javax.swing.UIManager.put("OptionPane.messageFont", new java.awt.Font("Arial", java.awt.Font.BOLD, 22));
javax.swing.UIManager.put("OptionPane.buttonFont", new java.awt.Font("Arial", java.awt.Font.PLAIN, 18));
        exam e = new exam();

        question q1 = new question("Which keyword creates an object?", 4);
        q1.addchoice(new choice("class", false));
        q1.addchoice(new choice("new", true));
        q1.addchoice(new choice("this", false));
        q1.addchoice(new choice("void", false));
        e.addQuestion(q1);

        question q2 = new question("Which type stores true or false?", 3);
        q2.addchoice(new choice("int", false));
        q2.addchoice(new choice("String", false));
        q2.addchoice(new choice("boolean", true));
        e.addQuestion(q2);

        question q3 = new question("Which keyword is used for inheritance?", 4);
        q3.addchoice(new choice("implements", false));
        q3.addchoice(new choice("extends", true));
        q3.addchoice(new choice("super", false));
        q3.addchoice(new choice("final", false));
        e.addQuestion(q3);

        question q4 = new question("What is the index of the first element in an array?", 4);
        q4.addchoice(new choice("1", false));
        q4.addchoice(new choice("-1", false));
        q4.addchoice(new choice("0", true));
        q4.addchoice(new choice("10", false));
        e.addQuestion(q4);

        question q5 = new question("Which modifier makes a member visible only inside its class?", 4);
        q5.addchoice(new choice("public", false));
        q5.addchoice(new choice("private", true));
        q5.addchoice(new choice("protected", false));
        q5.addchoice(new choice("static", false));
        e.addQuestion(q5);

        int score = 0;
        for (int i = 0; i < e.questionCount; i++) {
            question q = e.questions[i];
            String[] options = new String[q.choiceCount];
            for (int j = 0; j < q.choiceCount; j++) {
                options[j] = q.choices[j].getChoiceText();
            }
            int ans = JOptionPane.showOptionDialog(null, q.getQuestionText(), "Question " + (i + 1),
                    0, 3, null, options, null);
            if (ans >= 0 && q.choices[ans].isIsCorrect()) {
                score++;
            }
        }
        JOptionPane.showMessageDialog(null, "Your score: " + score + " / " + e.questionCount);
    }
}
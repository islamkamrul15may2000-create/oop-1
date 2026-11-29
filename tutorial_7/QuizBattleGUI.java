import javax.swing.*;
import java.awt.event.*;

public class QuizBattleGUI extends JFrame implements ActionListener {

    // to initialize the class, but what class? -> Questions (an array of them)
    Questions[] questions = {
        new Questions("Which keyword creates an object?", "new", "class", "new"),
        new Questions("Which keyword is used for inheritance?", "implements", "extends", "extends"),
        new Questions("Which modifier hides a field from other classes?", "private", "public", "private"),
        new Questions("Can an abstract class be instantiated?", "Yes", "No", "No")
    };
    int current = 0;
    int score = 0;

    JLabel lblQuestion;
    JLabel lblResult;
    JLabel lblScore;

    JButton btn1;
    JButton btn2;
    JButton btnNext;

    public QuizBattleGUI() {

        // name appropriate title
        setTitle("Programming Quiz Battle");

        // set the size, find out the suitable size
        setSize(420, 290);

        setLayout(null);

        // by default set to close method
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        lblQuestion = new JLabel();
        lblQuestion.setBounds(30, 20, 360, 30);

        btn1 = new JButton();
        btn1.setBounds(50, 80, 140, 40);

        btn2 = new JButton();
        btn2.setBounds(220, 80, 140, 40);

        lblResult = new JLabel("Answer the question!");
        lblResult.setBounds(30, 140, 360, 30);

        lblScore = new JLabel();
        lblScore.setBounds(30, 170, 360, 30);

        btnNext = new JButton("Next");
        btnNext.setBounds(150, 205, 110, 30);
        btnNext.setEnabled(false);

        btn1.addActionListener(this);
        btn2.addActionListener(this);
        btnNext.addActionListener(this);

        add(lblQuestion);
        add(btn1);
        add(btn2);
        add(lblResult);
        add(lblScore);
        add(btnNext);

        showQuestion();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    void showQuestion() {
        Questions q = questions[current];
        lblQuestion.setText("Q" + (current + 1) + ". " + q.getQuestion());
        btn1.setText(q.getOption1());
        btn2.setText(q.getOption2());
        btn1.setEnabled(true);
        btn2.setEnabled(true);
        btnNext.setEnabled(false);
        lblResult.setText("Answer the question!");
        lblScore.setText("Score: " + score + " / " + questions.length);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        JButton button = (JButton) e.getSource();

        if (button == btnNext) {
            current++;
            showQuestion();
            return;
        }

        if (questions[current].isCorrect(button.getText())) {
            score++;
            lblResult.setText("Correct! You defeated the Code Boss!");
        } else {
            lblResult.setText("Wrong! Try Again!");
        }

        lblScore.setText("Score: " + score + " / " + questions.length);
        btn1.setEnabled(false);
        btn2.setEnabled(false);

        if (current < questions.length - 1) {
            btnNext.setEnabled(true);
        } else {
            lblResult.setText(lblResult.getText() + "  Quiz complete!");
            lblScore.setText("Final score: " + score + " / " + questions.length
                    + (score == questions.length ? "  -  Java Champion!" : ""));
        }
    }

    // the main entry point to open the app, what is it? -> the main method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new QuizBattleGUI()); // to run the app

    }
}

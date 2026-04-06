// Based on a tutorial by Bro Code
// Original video: https://youtu.be/wk1Fbqh7Tew
// I do not claim ownership of the original code.
// You may notice some slight modifications, but the core logic remains largely the same as in the original tutorial.

import java.awt.Color;
import java.awt.Font;
import java.awt.event.*;
import javax.swing.Timer;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

// The Quiz class handles the GUI, the game logic, and the timers.
// Implements ActionListener to detect button clicks.

public class Quiz implements ActionListener {
    
    // --- Game Data ---
    String[] questions = { 
        "Which company created Java?",
        "Which year Java was created?",
        "What was Java originally called?",
        "Who is credited with creating Java?" 
    };
    String[][] options = { 
        { "Sun Microsystems","Starbuckes","Microsoft","Alphabet" },
        { "1989","1996","1972","1992" },
        { "Apple","Latte","Oak","Koffing" },
        { "Steve Jobs","Bill Gates","James Gosling","Mark Zuckerberg" } 
    };
    char[] answers = { 'A','B','C','C' };

    // --- State Variables ---
    char answer; // Stores the user's current guess
    int index;   // Tracks which question we are currently on
    int correct_guesses = 0;
    int total_question = questions.length;
    int result;  // Will hold the final percentage score
    int seconds = 10; // Countdown timer start value

    // --- GUI Components ---
    JFrame frame = new JFrame();

    JTextField textfield = new JTextField(); // Displays the question number/title
    JTextArea textarea = new JTextArea();    // Displays the actual question text

    // Buttons for the user to click
    JButton buttonA = new JButton();
    JButton buttonB = new JButton();
    JButton buttonC = new JButton();
    JButton buttonD = new JButton();

    // Labels to display the text of the multiple choice options next to the buttons
    JLabel answer_labelA = new JLabel();
    JLabel answer_labelB = new JLabel();
    JLabel answer_labelC = new JLabel();
    JLabel answer_labelD = new JLabel();

    JLabel time_label = new JLabel();
    JLabel second_left = new JLabel();

    // Text fields to display the final score at the end of the game
    JTextField number_right = new JTextField();
    JTextField percentage = new JTextField();

    // --- Main Game Timer ---
    // Ticks every 1000 milliseconds (1 second)
    Timer timer = new Timer(1000, new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
            seconds--; // Decrease the countdown
            second_left.setText(String.valueOf(seconds)); // Update the visual timer on screen
            
            // If time runs out, automatically show the answer without a guess
            if (seconds <= 0) {
                displayAnswer();
            }
        }
    });

    // --- Constructor: Sets up the visual GUI ---
    public Quiz() {
        // 1. Frame Setup
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(650, 650);
        frame.getContentPane().setBackground(new Color(50, 50, 50));
        frame.setLayout(null); // Using absolute positioning
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        // 2. Title Textfield Setup
        textfield.setBounds(0, 0, 650, 50);
        textfield.setBackground(new Color(25, 25, 25));
        textfield.setForeground(Color.WHITE);
        textfield.setFont(new Font(null, Font.BOLD, 38));
        textfield.setBorder(BorderFactory.createBevelBorder(11));
        textfield.setHorizontalAlignment(JTextField.CENTER);
        textfield.setEditable(false);

        // 3. Question Textarea Setup
        textarea.setBounds(0, 50, 650, 50);
        textarea.setLineWrap(true);      // Wraps text to the next line if it's too long
        textarea.setWrapStyleWord(true); // Ensures it wraps whole words, not middle of words
        textarea.setBackground(new Color(25, 25, 25));
        textarea.setForeground(Color.cyan);
        textarea.setFont(new Font(null, Font.ITALIC, 30));
        textarea.setBorder(BorderFactory.createBevelBorder(11));
        textarea.setEditable(false);

        // 4. Buttons Setup
        buttonA.setBounds(0, 100, 100, 100);
        buttonA.setFont(new Font(null, Font.PLAIN, 35));
        buttonA.addActionListener(this);
        buttonA.setText("A");

        buttonB.setBounds(0, 200, 100, 100);
        buttonB.setFont(new Font(null, Font.PLAIN, 35));
        buttonB.addActionListener(this);
        buttonB.setText("B");

        buttonC.setBounds(0, 300, 100, 100);
        buttonC.setFont(new Font(null, Font.PLAIN, 35));
        buttonC.addActionListener(this);
        buttonC.setText("C");

        buttonD.setBounds(0, 400, 100, 100);
        buttonD.setFont(new Font(null, Font.PLAIN, 35));
        buttonD.addActionListener(this);
        buttonD.setText("D");

        // 5. Answer Labels Setup (Text next to buttons)
        answer_labelA.setBounds(125, 100, 500, 100);
        answer_labelA.setBackground(new Color(50, 50, 50));
        answer_labelA.setForeground(Color.WHITE);
        answer_labelA.setFont(new Font(null, Font.PLAIN, 30));

        answer_labelB.setBounds(125, 200, 500, 100);
        answer_labelB.setBackground(new Color(50, 50, 50));
        answer_labelB.setForeground(Color.WHITE);
        answer_labelB.setFont(new Font(null, Font.PLAIN, 30));

        answer_labelC.setBounds(125, 300, 500, 100);
        answer_labelC.setBackground(new Color(50, 50, 50));
        answer_labelC.setForeground(Color.WHITE);
        answer_labelC.setFont(new Font(null, Font.PLAIN, 30));

        answer_labelD.setBounds(125, 400, 500, 100);
        answer_labelD.setBackground(new Color(50, 50, 50));
        answer_labelD.setForeground(Color.WHITE);
        answer_labelD.setFont(new Font(null, Font.PLAIN, 30));

        // 6. Timer GUI Setup
        second_left.setBounds(535, 510, 100, 100);
        second_left.setBackground(new Color(25, 25, 25));
        second_left.setForeground(Color.RED);
        second_left.setFont(new Font(null, Font.BOLD, 35));
        second_left.setBorder(BorderFactory.createBevelBorder(11));
        second_left.setOpaque(true);
        second_left.setHorizontalAlignment(JTextField.CENTER);
        second_left.setText(String.valueOf(seconds));

        time_label.setBounds(535, 485, 100, 25);
        time_label.setBackground(new Color(50, 50, 50));
        time_label.setForeground(Color.RED);
        time_label.setFont(new Font(null, Font.ITALIC, 15));
        time_label.setHorizontalAlignment(JTextField.CENTER);
        time_label.setText("Timer ):D");

        // 7. Results Screen Components (Hidden initially)
        number_right.setBounds(225, 225, 200, 100);
        number_right.setBackground(new Color(25, 25, 25));
        number_right.setForeground(Color.YELLOW);
        number_right.setFont(new Font(null, Font.BOLD, 50));
        number_right.setBorder(BorderFactory.createBevelBorder(11));
        number_right.setHorizontalAlignment(JTextField.CENTER);
        number_right.setEditable(false);

        percentage.setBounds(225, 326, 200, 100);
        percentage.setBackground(new Color(25, 25, 25));
        percentage.setForeground(Color.YELLOW);
        percentage.setFont(new Font(null, Font.BOLD, 50));
        percentage.setBorder(BorderFactory.createBevelBorder(11));
        percentage.setHorizontalAlignment(JTextField.CENTER);
        percentage.setEditable(false);

        // 8. Add all components to frame
        frame.add(time_label);
        frame.add(second_left);
        frame.add(answer_labelA);
        frame.add(answer_labelB);
        frame.add(answer_labelC);
        frame.add(answer_labelD);
        frame.add(buttonA);
        frame.add(buttonB);
        frame.add(buttonC);
        frame.add(buttonD);
        frame.add(textarea);
        frame.add(textfield);
        frame.setVisible(true);

        // Start the game loop
        nextQuestion();
    }

    // --- Game Logic Methods ---

    // Prepares the screen for the next question or ends the game
    public void nextQuestion() {
        // If we've answered all questions, show the results screen
        if (index >= total_question) {
            result();
        } 
        // Otherwise, load the next question's data into the GUI
        else {
            textfield.setText("Question " + (index + 1));
            textarea.setText(questions[index]);
            answer_labelA.setText(options[index][0]);
            answer_labelB.setText(options[index][1]);
            answer_labelC.setText(options[index][2]);
            answer_labelD.setText(options[index][3]);
            timer.start(); // Start the 10-second countdown
        }
    }

    // Triggered whenever the user clicks A, B, C, or D
    @Override
    public void actionPerformed(ActionEvent e) {
        // Immediately disable all buttons so the user can't click twice
        buttonA.setEnabled(false);
        buttonB.setEnabled(false);
        buttonC.setEnabled(false);
        buttonD.setEnabled(false);
        
        // Determine which button was clicked and check if it matches the answer array
        if (e.getSource() == buttonA) {
            answer = 'A';
            if (answer == answers[index]) {
                correct_guesses++;
            }
        }
        if (e.getSource() == buttonB) {
            answer = 'B';
            if (answer == answers[index]) {
                correct_guesses++;
            }
        }
        if (e.getSource() == buttonC) {
            answer = 'C';
            if (answer == answers[index]) {
                correct_guesses++;
            }
        }
        if (e.getSource() == buttonD) {
            answer = 'D';
            if (answer == answers[index]) {
                correct_guesses++;
            }
        }

        // Show the correct answer on screen
        displayAnswer();
    }

    // Highlights the correct/incorrect answers and pauses before moving on
    public void displayAnswer() {
        timer.stop(); // Stop the countdown
        
        // Disable buttons (in case this was called by the timer running out, not a click)
        buttonA.setEnabled(false);
        buttonB.setEnabled(false);
        buttonC.setEnabled(false);
        buttonD.setEnabled(false);

        // Note: The commented out code above is a shorthand ternary operator version of the if-statements below!
        // answer_labelA.setForeground(answers[index] != 'A' ? Color.RED : Color.GREEN);
        
        // Turn incorrect answers RED and the correct answer GREEN
        if (answers[index] != 'A') { answer_labelA.setForeground(Color.RED); }
        else { answer_labelA.setForeground(Color.GREEN); }
        
        if (answers[index] != 'B') { answer_labelB.setForeground(Color.RED); }
        else { answer_labelB.setForeground(Color.GREEN); }
        
        if (answers[index] != 'C') { answer_labelC.setForeground(Color.RED); }
        else { answer_labelC.setForeground(Color.GREEN); }
        
        if (answers[index] != 'D') { answer_labelD.setForeground(Color.RED); }
        else { answer_labelD.setForeground(Color.GREEN); }

        // Create a temporary timer to pause the game for 2 seconds (2000 ms) 
        // so the user can actually see which answer was correct before the screen clears
        Timer pause = new Timer(2000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Reset text colors back to white for the next question
                answer_labelA.setForeground(Color.WHITE);
                answer_labelB.setForeground(Color.WHITE);
                answer_labelC.setForeground(Color.WHITE);
                answer_labelD.setForeground(Color.WHITE);

                // Reset game states
                answer = ' ';
                seconds = 10;
                second_left.setText(String.valueOf(seconds));
                
                // Re-enable buttons
                buttonA.setEnabled(true);
                buttonB.setEnabled(true);
                buttonC.setEnabled(true);
                buttonD.setEnabled(true);
                
                // Move to next question
                index++;
                nextQuestion();
            }
        });

        pause.setRepeats(false); // Make sure the pause timer only fires ONCE
        pause.start();
    }

    // Calculates the final score and displays the end screen
    public void result() {
        // Keep buttons disabled
        buttonA.setEnabled(false);
        buttonB.setEnabled(false);
        buttonC.setEnabled(false);
        buttonD.setEnabled(false);

        // Calculate percentage (must cast one to double to avoid integer division rounding to 0)
        result = (int) ((correct_guesses / (double) total_question) * 100);

        // Clear out the question UI elements
        textfield.setText("RESULTS!");
        textarea.setText("");
        answer_labelA.setText("");
        answer_labelB.setText("");
        answer_labelC.setText("");
        answer_labelD.setText("");
        time_label.setText("");
        second_left.setText("");

        // Populate the results text fields
        number_right.setText("(" + correct_guesses + "/" + total_question + ")");
        percentage.setText(result + "%");

        // Add the results text fields to the frame so they become visible
        frame.add(percentage);
        frame.add(number_right);
    }
}
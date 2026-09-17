import javax.swing.JOptionPane;

public class Input02 {
    public static void main(String[] args) {
        JOptionPane.showMessageDialog(null,
                "Let's calculate your age next year.",
                "Age calculator", JOptionPane.INFORMATION_MESSAGE);

        String input = (String) JOptionPane.showInputDialog(null,
                "How old are you?", "Your age",
                JOptionPane.QUESTION_MESSAGE, null, null, "18");
        int age = Integer.parseInt(input);
        System.out.println("Next year you will be " + (age + 1) + " years old.");
    }
}

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;

public class EcoHabits extends JFrame implements ActionListener {

    String[] habitNames = {
            "Reusable water bottle", "Reusable Coffee Cup", "Reusable shopping bag", "Walked/cycled", "Reusable Straw"
    };

    ImageIcon water = new ImageIcon("bottle.jpg");
    ImageIcon coffee = new ImageIcon("Coffee.jpg");
    ImageIcon shoppingBag = new ImageIcon("Shopping.jpg");
    ImageIcon cycled = new ImageIcon("bike.jpg");
    ImageIcon straw = new ImageIcon("straws.jpg");

    JTextArea intro;

    JLabel reuBottle;
    JLabel reuCoffee;
    JLabel reuBag;
    JLabel walkedOrCycled;
    JLabel reuStraw;

    JSpinner[] spinner = new JSpinner[5];

    JButton resultButton;

    EcoHabits() {
        setTitle("Weekly eco habits tracker");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 750);
        setLayout(null);
        setResizable(false);
        setLocationRelativeTo(null);

        intro = new JTextArea(" Welcome to the Eco Habits Tracker!\n\n Instructions:\n 1. Enter the number of days per week you complete each habit.\n 2. Once completed, press the 'see your results' button and they will be writen to a '.txt' file");
        intro.setFont(new Font("Arial", Font.BOLD, 17));
        intro.setEditable(false);
        intro.setLineWrap(true);
        intro.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        intro.setBounds(20, 20, 740, 200);
        add(intro);

        reuBottle = new JLabel("Reusable water bottle");
        reuBottle.setIcon(water);
        reuBottle.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        reuBottle.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        reuBottle.setBounds(30, 220, 200, 200);
        add(reuBottle);

        reuCoffee = new JLabel("Reusable Coffee Cup");
        reuCoffee.setIcon(coffee);
        reuCoffee.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        reuCoffee.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        reuCoffee.setBounds(300, 220, 200, 200);
        add(reuCoffee);

        reuBag = new JLabel("Reusable shopping bag");
        reuBag.setIcon(shoppingBag);
        reuBag.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        reuBag.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        reuBag.setBounds(570, 220, 200, 200);
        add(reuBag);

        walkedOrCycled = new JLabel("Walked/Cycled over Car");
        walkedOrCycled.setIcon(cycled);
        walkedOrCycled.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        walkedOrCycled.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        walkedOrCycled.setBounds(165, 410, 200, 200);
        add(walkedOrCycled);

        reuStraw = new JLabel("Reusable Straw");
        reuStraw.setIcon(straw);
        reuStraw.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        reuStraw.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        reuStraw.setBounds(456, 410, 200, 200);
        add(reuStraw);

        spinner[0] = new JSpinner(new SpinnerNumberModel(0, 0, 7, 1));
        spinner[0].setBounds(90, 390, 40, 30);
        ((JSpinner.DefaultEditor) spinner[0].getEditor()).getTextField().setEditable(false);
        add(spinner[0]);

        spinner[1] = new JSpinner(new SpinnerNumberModel(0, 0, 7, 1));
        spinner[1].setBounds(355, 390, 40, 30);
        ((JSpinner.DefaultEditor) spinner[1].getEditor()).getTextField().setEditable(false);
        add(spinner[1]);

        spinner[2] = new JSpinner(new SpinnerNumberModel(0, 0, 7, 1));
        spinner[2].setBounds(630, 390, 40, 30);
        ((JSpinner.DefaultEditor) spinner[2].getEditor()).getTextField().setEditable(false);
        add(spinner[2]);

        spinner[3] = new JSpinner(new SpinnerNumberModel(0, 0, 7, 1));
        spinner[3].setBounds(230, 580, 40, 30);
        ((JSpinner.DefaultEditor) spinner[3].getEditor()).getTextField().setEditable(false);
        add(spinner[3]);

        spinner[4] = new JSpinner(new SpinnerNumberModel(0, 0, 7, 1));
        spinner[4].setBounds(500, 580, 40, 30);
        ((JSpinner.DefaultEditor) spinner[4].getEditor()).getTextField().setEditable(false);
        add(spinner[4]);

        resultButton = new JButton("See Your Results");
        resultButton.setBounds(285, 650, 200, 30);
        resultButton.addActionListener(this);
        add(resultButton);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int[] habitValues = new int[5];
        for (int i = 0; i < 5; i++) {
            habitValues[i] = (int) spinner[i].getValue();
        }

        String report = "Your Eco Report\n";
        report += "===============\n\n";

        for (int i = 0; i < 5; i++) {
            if (habitValues[i] > 0) {
                report += habitNames[i] + ": " + habitValues[i] + " days per week\n";
            }
        }

        report += "\n--- Impact & Benefits ---\n\n";

        if (habitValues[0] > 0) {
            int bottlesSaved = habitValues[0] * 52; //£1 per bottle saved per per year
            double moneySaved = habitValues[0] * 52; //£ saved yearly
            report += "Reusable water bottle: Saved " + bottlesSaved + " plastic bottles per year";
            report += " (£" + String.format("%.2f", moneySaved) + " saved)\n";
        }
        if (habitValues[1] > 0) {
            double coffeeSavings = habitValues[1] * 0.3 * 52; //30p per cup saved
            report += "Reusable coffee cup: Saved £" + String.format("%.2f", coffeeSavings) + " per year\n";
        }
        if (habitValues[2] > 0) {
            double bagSavings = habitValues[2] * 0.1 * 52; //10p per bag
            report += "Reusable shopping bags: Saved £" + String.format("%.2f", bagSavings) + " per year\n";
        }
        if (habitValues[4] > 0) {
            int strawSavings = habitValues[4] * 52;
            report += "Reusable Straw: Saved " + strawSavings + " plastic straws per year\n\n";
        }

        int total = 0;
        for (int i = 0; i < 5; i++) {
            total += habitValues[i];
        }

        report += "--- Your personalised message ---\n";
        if (total > 25) {
            report += "With " + total + " eco habits, you are VERY ECO FRIENDLY.\n\n";
        } else if (total >= 15) {
            report += "With " + total + " eco habits, you are ECO FRIENDLY.\n\n";
        } else if (total >= 5) {
            report += "With " + total + " eco habits, you are MODERATELY ECO FRIENDLY.\n\n";
        } else if (total >= 0) {
            report += "With " + total + " eco habits, you are NOT VERY ECO FRIENDLY.\n\n";
        }

        //TIP
        report += "--- Eco Tip ---\n";
        int lowestIndex = 0;
        int lowestValue = habitValues[0];

        for (int i = 0; i < 5; i++) {
            if (habitValues[i] < lowestValue) {
                lowestValue = habitValues[i];
                lowestIndex = i;
            }
        }

        //tip is based on lowest habit
        switch (lowestIndex) {
            case 0:
                report += "Start using a reusable water bottle more frequently and save up to £52 a year.";
                break;
            case 1:
                report += "If you start carrying a reusable coffee cup and save 30p per coffee";
                break;
            case 2:
                report += "Keep reusable shopping bags in your car and save 10p per bag";
                break;
            case 3:
                report += "Try walking or cycling when going somewhere local to reduce co2 emissions";
                break;
            case 4:
                report += "Start using reusable straws to help reduce pollution";
        }

        //Displaying the report in pop up
        try {
            if(total == 0){
                JOptionPane.showMessageDialog(this, "please enter atleast 1 value to get results");
            } else{
                FileWriter ecoReport = new FileWriter("EcoReport.txt");
                ecoReport.write(report);
                ecoReport.close();

                JOptionPane.showMessageDialog(this, "Eco Report saved to 'EcoReport.txt'");
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Could not write to 'EcoReport.txt'");
        }
    }
    public static void main(String[] args) {
        new EcoHabits();
    }
}

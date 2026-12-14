import javax.swing.*;
import java.awt.*;

public class SortedListFrame extends JFrame
{
    private SortedList sortedList = new SortedList();

    private JPanel mainPanel;
    private JPanel inputPanel;
    private JPanel textPanel;
    private JPanel bottomPanel;

    private JLabel titleLabel;
    private JTextField addField;
    private JTextField searchField;
    private JTextArea listArea;
    private JTextArea logArea;
    private JLabel statusLabel;

    private JButton addButton;
    private JButton searchButton;
    private JButton clearButton;
    private JButton quitButton;

    private Font titleFont = new Font("SansSerif", Font.BOLD, 30);
    private Font labelFont = new Font("SansSerif", Font.BOLD, 15);
    private Font textFont = new Font("Monospaced", Font.PLAIN, 14);

    public SortedListFrame()
    {
        mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));

        JPanel topPanel = new JPanel(new BorderLayout(5, 5));
        titleLabel = new JLabel("Sorted List (Binary Search)", JLabel.CENTER);
        titleLabel.setFont(titleFont);
        titleLabel.setForeground(new Color(70, 40, 130));
        topPanel.add(titleLabel, BorderLayout.NORTH);

        createInputPanel();
        topPanel.add(inputPanel, BorderLayout.CENTER);
        mainPanel.add(topPanel, BorderLayout.NORTH);

        createTextPanel();
        mainPanel.add(textPanel, BorderLayout.CENTER);

        createBottomPanel();
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        setSize(1100, 750);
        setLocationRelativeTo(null);
    }

    private void createInputPanel()
    {
        inputPanel = new JPanel(new GridLayout(2, 1, 5, 8));

        addField = new JTextField();
        addButton = new JButton("Add");
        addButton.addActionListener(e -> addItem());
        addField.addActionListener(e -> addItem());
        inputPanel.add(makeRow("Add a word:", addField, addButton));

        searchField = new JTextField();
        searchButton = new JButton("Search");
        searchButton.addActionListener(e -> searchItem());
        searchField.addActionListener(e -> searchItem());
        inputPanel.add(makeRow("Search for:", searchField, searchButton));
    }

    private JPanel makeRow(String labelText, JTextField field, JButton button)
    {
        JPanel row = new JPanel(new BorderLayout(10, 0));
        JLabel label = new JLabel(labelText);
        label.setFont(labelFont);
        label.setPreferredSize(new Dimension(110, 30));
        field.setFont(labelFont);
        button.setFont(labelFont);
        button.setPreferredSize(new Dimension(130, 32));
        row.add(label, BorderLayout.WEST);
        row.add(field, BorderLayout.CENTER);
        row.add(button, BorderLayout.EAST);
        return row;
    }

    private void createTextPanel()
    {
        textPanel = new JPanel(new BorderLayout(10, 0));

        listArea = makeTextArea();
        JScrollPane listScroller = new JScrollPane(listArea);
        listScroller.setBorder(BorderFactory.createTitledBorder("Sorted List"));
        listScroller.setPreferredSize(new Dimension(300, 400));
        textPanel.add(listScroller, BorderLayout.WEST);

        logArea = makeTextArea();
        JScrollPane logScroller = new JScrollPane(logArea);
        logScroller.setBorder(BorderFactory.createTitledBorder("Operations"));
        textPanel.add(logScroller, BorderLayout.CENTER);

        showList();
    }

    private JTextArea makeTextArea()
    {
        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setFont(textFont);
        return area;
    }

    private void createBottomPanel()
    {
        bottomPanel = new JPanel(new BorderLayout(5, 5));

        statusLabel = new JLabel("Add some words (not in alphabetical order!), then search.", JLabel.CENTER);
        statusLabel.setFont(labelFont);
        bottomPanel.add(statusLabel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 20, 0));
        clearButton = new JButton("Clear List");
        quitButton = new JButton("Quit");
        clearButton.setFont(labelFont);
        quitButton.setFont(labelFont);
        clearButton.addActionListener(e -> clearList());
        quitButton.addActionListener(e -> confirmQuit());
        buttonPanel.add(clearButton);
        buttonPanel.add(quitButton);
        bottomPanel.add(buttonPanel, BorderLayout.CENTER);
    }

    private void addItem()
    {
        String item = addField.getText().trim();
        if (item.isEmpty())
        {
            showError("Please type a word to add.");
            return;
        }

        int position = sortedList.add(item);

        log("ADD \"" + item + "\" -> inserted at index " + position);
        log("   List: " + sortedList);
        showList();

        statusLabel.setText("Added \"" + item + "\" at index " + position + ". The list has " + sortedList.size() + " items.");
        addField.setText("");
        addField.requestFocusInWindow();
    }

    private void searchItem()
    {
        String target = searchField.getText().trim();
        if (target.isEmpty())
        {
            showError("Please type a word to search for.");
            return;
        }
        if (sortedList.isEmpty())
        {
            showError("The list is empty. Add some words first.");
            return;
        }

        int position = sortedList.binarySearch(target);

        log("SEARCH \"" + target + "\"");
        for (String step : sortedList.getLastSteps())
        {
            log("   " + step);
        }

        if (position < sortedList.size() && sortedList.get(position).equals(target))
        {
            log("   FOUND \"" + sortedList.get(position) + "\" at index " + position);
            statusLabel.setText("Found \"" + target + "\" at index " + position);
        }
        else
        {
            String where = describeGap(position);
            log("   NOT FOUND -> \"" + target + "\" would be at index " + position + " " + where);
            statusLabel.setText("\"" + target + "\" is not in the list. It would be at index " + position + " " + where);
        }
        log("");

        searchField.selectAll();
        searchField.requestFocusInWindow();
    }

    private String describeGap(int position)
    {
        if (position == 0)
        {
            return "(at the front, before \"" + sortedList.get(0) + "\")";
        }
        if (position == sortedList.size())
        {
            return "(at the end, after \"" + sortedList.get(position - 1) + "\")";
        }
        return "(between \"" + sortedList.get(position - 1) + "\" and \"" + sortedList.get(position) + "\")";
    }

    private void showList()
    {
        StringBuilder text = new StringBuilder();
        if (sortedList.isEmpty())
        {
            text.append("(empty)");
        }
        for (int i = 0; i < sortedList.size(); i++)
        {
            text.append(String.format("[%d] %s%n", i, sortedList.get(i)));
        }
        listArea.setText(text.toString());
    }

    private void log(String line)
    {
        logArea.append(line + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }

    private void clearList()
    {
        int answer = JOptionPane.showConfirmDialog(this, "Remove every word from the list?",
                "Clear List", JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION)
        {
            sortedList.clear();
            log("CLEAR -> the list is now empty");
            log("");
            showList();
            statusLabel.setText("The list was cleared.");
        }
    }

    private void confirmQuit()
    {
        int answer = JOptionPane.showConfirmDialog(this, "Are you sure you want to quit?",
                "Quit", JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION)
        {
            System.exit(0);
        }
    }

    private void showError(String message)
    {
        JOptionPane.showMessageDialog(this, message, "Oops", JOptionPane.ERROR_MESSAGE);
    }
}

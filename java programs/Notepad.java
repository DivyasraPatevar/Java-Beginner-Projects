import javax.swing.*;
import javax.swing.event.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class Notepad extends JFrame implements ActionListener
{
    JTextArea textArea;
    JScrollPane scrollPane;

    JMenuBar menuBar;
    JMenu fileMenu, editMenu, formatMenu, helpMenu;

    JMenuItem newItem, openItem, saveItem, saveAsItem, exitItem;
    JMenuItem cutItem, copyItem, pasteItem, selectAllItem;
    JMenuItem wordWrapItem, fontItem;
    JMenuItem aboutItem;

    JFileChooser fileChooser;

    File currentFile = null;

    Notepad()
    {
        // -----------------------------
        // Frame
        // -----------------------------
        setTitle("Untitled - Notepad");
        setSize(800, 600);
        setLocationRelativeTo(null);

        // -----------------------------
        // Text Area
        // -----------------------------
        textArea = new JTextArea();

        textArea.setFont(new Font("Arial", Font.PLAIN, 16));
        textArea.setLineWrap(false);
        textArea.setWrapStyleWord(true);

        scrollPane = new JScrollPane(textArea);

        add(scrollPane, BorderLayout.CENTER);

        // -----------------------------
        // Menu Bar
        // -----------------------------
        menuBar = new JMenuBar();

        fileMenu = new JMenu("File");
        editMenu = new JMenu("Edit");
        formatMenu = new JMenu("Format");
        helpMenu = new JMenu("Help");

        // -----------------------------
        // File Menu Items
        // -----------------------------
        newItem = new JMenuItem("New");
        openItem = new JMenuItem("Open");
        saveItem = new JMenuItem("Save");
        saveAsItem = new JMenuItem("Save As");
        exitItem = new JMenuItem("Exit");

        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.add(saveItem);
        fileMenu.add(saveAsItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        // -----------------------------
        // Edit Menu Items
        // -----------------------------
        cutItem = new JMenuItem("Cut");
        copyItem = new JMenuItem("Copy");
        pasteItem = new JMenuItem("Paste");
        selectAllItem = new JMenuItem("Select All");

        editMenu.add(cutItem);
        editMenu.add(copyItem);
        editMenu.add(pasteItem);
        editMenu.addSeparator();
        editMenu.add(selectAllItem);

        // -----------------------------
        // Format Menu Items
        // -----------------------------
        wordWrapItem = new JMenuItem("Word Wrap");
        fontItem = new JMenuItem("Font");

        formatMenu.add(wordWrapItem);
        formatMenu.add(fontItem);

        // -----------------------------
        // Help Menu Items
        // -----------------------------
        aboutItem = new JMenuItem("About Notepad");

        helpMenu.add(aboutItem);

        // -----------------------------
        // Add Menus to Menu Bar
        // -----------------------------
        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(formatMenu);
        menuBar.add(helpMenu);

        setJMenuBar(menuBar);

        // -----------------------------
        // File Chooser
        // -----------------------------
        fileChooser = new JFileChooser();

        // -----------------------------
        // Action Listeners
        // -----------------------------
        newItem.addActionListener(this);
        openItem.addActionListener(this);
        saveItem.addActionListener(this);
        saveAsItem.addActionListener(this);
        exitItem.addActionListener(this);

        cutItem.addActionListener(this);
        copyItem.addActionListener(this);
        pasteItem.addActionListener(this);
        selectAllItem.addActionListener(this);

        wordWrapItem.addActionListener(this);
        fontItem.addActionListener(this);

        aboutItem.addActionListener(this);

        // -----------------------------
        // Keyboard Shortcuts
        // -----------------------------
        newItem.setAccelerator(
            KeyStroke.getKeyStroke(KeyEvent.VK_N,
            InputEvent.CTRL_DOWN_MASK));

        openItem.setAccelerator(
            KeyStroke.getKeyStroke(KeyEvent.VK_O,
            InputEvent.CTRL_DOWN_MASK));

        saveItem.setAccelerator(
            KeyStroke.getKeyStroke(KeyEvent.VK_S,
            InputEvent.CTRL_DOWN_MASK));

        cutItem.setAccelerator(
            KeyStroke.getKeyStroke(KeyEvent.VK_X,
            InputEvent.CTRL_DOWN_MASK));

        copyItem.setAccelerator(
            KeyStroke.getKeyStroke(KeyEvent.VK_C,
            InputEvent.CTRL_DOWN_MASK));

        pasteItem.setAccelerator(
            KeyStroke.getKeyStroke(KeyEvent.VK_V,
            InputEvent.CTRL_DOWN_MASK));

        selectAllItem.setAccelerator(
            KeyStroke.getKeyStroke(KeyEvent.VK_A,
            InputEvent.CTRL_DOWN_MASK));

        // -----------------------------
        // Window Closing
        // -----------------------------
        addWindowListener(new WindowAdapter()
        {
            public void windowClosing(WindowEvent e)
            {
                exitApplication();
            }
        });

        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        setVisible(true);
    }

    // ==================================================
    // Action Performed
    // ==================================================

    public void actionPerformed(ActionEvent e)
    {
        Object source = e.getSource();

        // New
        if(source == newItem)
        {
            newFile();
        }

        // Open
        else if(source == openItem)
        {
            openFile();
        }

        // Save
        else if(source == saveItem)
        {
            saveFile();
        }

        // Save As
        else if(source == saveAsItem)
        {
            saveAsFile();
        }

        // Exit
        else if(source == exitItem)
        {
            exitApplication();
        }

        // Cut
        else if(source == cutItem)
        {
            textArea.cut();
        }

        // Copy
        else if(source == copyItem)
        {
            textArea.copy();
        }

        // Paste
        else if(source == pasteItem)
        {
            textArea.paste();
        }

        // Select All
        else if(source == selectAllItem)
        {
            textArea.selectAll();
        }

        // Word Wrap
        else if(source == wordWrapItem)
        {
            boolean current = textArea.getLineWrap();

            textArea.setLineWrap(!current);

            if(!current)
            {
                textArea.setWrapStyleWord(true);
            }
        }

        // Font
        else if(source == fontItem)
        {
            changeFont();
        }

        // About
        else if(source == aboutItem)
        {
            JOptionPane.showMessageDialog(
                this,
                "Java Swing Notepad\n\n" +
                "Developed using Java Swing\n" +
                "Simple Text Editor Application",
                "About Notepad",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    // ==================================================
    // New File
    // ==================================================

    void newFile()
    {
        if(textArea.getText().length() > 0)
        {
            int result = JOptionPane.showConfirmDialog(
                this,
                "Do you want to save the current file?",
                "Save File",
                JOptionPane.YES_NO_CANCEL_OPTION
            );

            if(result == JOptionPane.YES_OPTION)
            {
                if(!saveFile())
                    return;
            }

            else if(result == JOptionPane.CANCEL_OPTION)
            {
                return;
            }
        }

        textArea.setText("");
        currentFile = null;
        setTitle("Untitled - Notepad");
    }

    // ==================================================
    // Open File
    // ==================================================

    void openFile()
    {
        int result = fileChooser.showOpenDialog(this);

        if(result == JFileChooser.APPROVE_OPTION)
        {
            File file = fileChooser.getSelectedFile();

            try
            {
                BufferedReader reader =
                    new BufferedReader(new FileReader(file));

                textArea.setText("");

                String line;

                while((line = reader.readLine()) != null)
                {
                    textArea.append(line);
                    textArea.append("\n");
                }

                reader.close();

                currentFile = file;

                setTitle(file.getName() + " - Notepad");
            }
            catch(IOException ex)
            {
                JOptionPane.showMessageDialog(
                    this,
                    "Error opening file!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    // ==================================================
    // Save File
    // ==================================================

    boolean saveFile()
    {
        if(currentFile == null)
        {
            return saveAsFile();
        }

        try
        {
            BufferedWriter writer =
                new BufferedWriter(
                    new FileWriter(currentFile));

            writer.write(textArea.getText());

            writer.close();

            return true;
        }
        catch(IOException ex)
        {
            JOptionPane.showMessageDialog(
                this,
                "Error saving file!",
                "Error",
                JOptionPane.ERROR_MESSAGE
            );

            return false;
        }
    }

    // ==================================================
    // Save As
    // ==================================================

    boolean saveAsFile()
    {
        int result = fileChooser.showSaveDialog(this);

        if(result == JFileChooser.APPROVE_OPTION)
        {
            File file = fileChooser.getSelectedFile();

            try
            {
                BufferedWriter writer =
                    new BufferedWriter(
                        new FileWriter(file));

                writer.write(textArea.getText());

                writer.close();

                currentFile = file;

                setTitle(file.getName() + " - Notepad");

                return true;
            }
            catch(IOException ex)
            {
                JOptionPane.showMessageDialog(
                    this,
                    "Error saving file!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );

                return false;
            }
        }

        return false;
    }

    // ==================================================
    // Change Font
    // ==================================================

    void changeFont()
    {
        String[] fonts =
        {
            "Arial",
            "Times New Roman",
            "Courier New",
            "Serif",
            "SansSerif"
        };

        String selectedFont =
            (String)JOptionPane.showInputDialog(
                this,
                "Select Font:",
                "Font",
                JOptionPane.PLAIN_MESSAGE,
                null,
                fonts,
                "Arial"
            );

        if(selectedFont != null)
        {
            textArea.setFont(
                new Font(
                    selectedFont,
                    Font.PLAIN,
                    16
                )
            );
        }
    }

    // ==================================================
    // Exit Application
    // ==================================================

    void exitApplication()
    {
        if(textArea.getText().length() > 0)
        {
            int result = JOptionPane.showConfirmDialog(
                this,
                "Do you want to save the file before exiting?",
                "Exit",
                JOptionPane.YES_NO_CANCEL_OPTION
            );

            if(result == JOptionPane.YES_OPTION)
            {
                if(!saveFile())
                    return;
            }

            else if(result == JOptionPane.CANCEL_OPTION)
            {
                return;
            }
        }

        System.exit(0);
    }

    // ==================================================
    // Main Method
    // ==================================================

    public static void main(String args[])
    {
        new Notepad();
    }
}


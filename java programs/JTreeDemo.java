import javax.swing.*;
import javax.swing.tree.*;

public class JTreeDemo extends JFrame
{
    JTree tree;

    JTreeDemo()
    {
        DefaultMutableTreeNode root =
            new DefaultMutableTreeNode("College");

        DefaultMutableTreeNode cse =
            new DefaultMutableTreeNode("CSE");

        DefaultMutableTreeNode aiml =
            new DefaultMutableTreeNode("AI & ML");

        DefaultMutableTreeNode ece =
            new DefaultMutableTreeNode("ECE");

        root.add(cse);
        root.add(aiml);
        root.add(ece);

        cse.add(new DefaultMutableTreeNode("Java"));
        cse.add(new DefaultMutableTreeNode("DBMS"));

        aiml.add(new DefaultMutableTreeNode("Machine Learning"));
        aiml.add(new DefaultMutableTreeNode("Deep Learning"));

        ece.add(new DefaultMutableTreeNode("Digital Electronics"));

        tree = new JTree(root);

        add(new JScrollPane(tree));

        setSize(350, 300);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String args[])
    {
        new JTreeDemo();
    }
}
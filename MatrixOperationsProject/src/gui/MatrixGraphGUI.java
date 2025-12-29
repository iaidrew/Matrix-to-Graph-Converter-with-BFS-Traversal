package gui;

import graph.MatrixGraph;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MatrixGraphGUI extends JFrame {

    private JTextArea matrixInput;
    private JTextField startRow, startCol;
    private JTextArea output;

    public MatrixGraphGUI() {
        setTitle("Matrix to Graph Converter (BFS)");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Matrix Input
        matrixInput = new JTextArea(8, 40);
        matrixInput.setBorder(BorderFactory.createTitledBorder("Enter Matrix (space separated)"));

        // Start Position
        JPanel startPanel = new JPanel();
        startPanel.add(new JLabel("Start Row:"));
        startRow = new JTextField(5);
        startPanel.add(startRow);

        startPanel.add(new JLabel("Start Column:"));
        startCol = new JTextField(5);
        startPanel.add(startCol);

        // Output
        output = new JTextArea(8, 40);
        output.setEditable(false);
        output.setBorder(BorderFactory.createTitledBorder("BFS Traversal Output"));

        // Button
        JButton bfsButton = new JButton("Convert & Perform BFS");
        bfsButton.setFont(new Font("Arial", Font.BOLD, 14));
        bfsButton.addActionListener(e -> performBFS());

        // Layout
        add(new JScrollPane(matrixInput), BorderLayout.NORTH);
        add(startPanel, BorderLayout.CENTER);
        add(bfsButton, BorderLayout.WEST);
        add(new JScrollPane(output), BorderLayout.SOUTH);
    }

    private void performBFS() {
        try {
            String[] rows = matrixInput.getText().trim().split("\n");
            int r = rows.length;
            int c = rows[0].split("\\s+").length;

            int[][] matrix = new int[r][c];

            for (int i = 0; i < r; i++) {
                String[] values = rows[i].split("\\s+");
                for (int j = 0; j < c; j++) {
                    matrix[i][j] = Integer.parseInt(values[j]);
                }
            }

            int sr = Integer.parseInt(startRow.getText());
            int sc = Integer.parseInt(startCol.getText());

            MatrixGraph graph = new MatrixGraph(matrix);
            List<Integer> result = graph.bfs(sr, sc);

            output.setText("BFS Traversal:\n" + result);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Invalid input!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

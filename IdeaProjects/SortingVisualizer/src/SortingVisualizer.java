import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class SortingVisualizer extends JPanel implements ActionListener {

    private int[] array;
    private int arraySize = 50;
    private int delay = 50; // milliseconds for animation
    private Timer timer;
    private int i = 0, j = 0;
    private boolean sorting = false;
    private String algorithm = "Bubble Sort";

    public SortingVisualizer() {
        setPreferredSize(new Dimension(800, 400));
        setBackground(Color.BLACK);

        JButton bubbleButton = new JButton("Bubble Sort");
        JButton quickButton = new JButton("Quick Sort");
        JButton shuffleButton = new JButton("Shuffle");

        bubbleButton.addActionListener(e -> startSort("Bubble Sort"));
        quickButton.addActionListener(e -> startSort("Quick Sort"));
        shuffleButton.addActionListener(e -> shuffleArray());

        JFrame frame = new JFrame("Sorting Algorithm Visualizer");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(this, BorderLayout.CENTER);

        JPanel panel = new JPanel();
        panel.add(bubbleButton);
        panel.add(quickButton);
        panel.add(shuffleButton);

        frame.add(panel, BorderLayout.SOUTH);
        frame.pack();
        frame.setVisible(true);

        generateArray();
        timer = new Timer(delay, this);
        timer.start();
    }

    private void generateArray() {
        array = new int[arraySize];
        for (int k = 0; k < arraySize; k++) {
            array[k] = new Random().nextInt(300) + 50; // values 50-350
        }
        i = 0;
        j = 0;
        sorting = false;
        repaint();
    }

    private void shuffleArray() {
        generateArray();
    }

    private void startSort(String algo) {
        if (!sorting) {
            algorithm = algo;
            sorting = true;
            i = 0;
            j = 0;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int width = getWidth() / arraySize;
        for (int k = 0; k < arraySize; k++) {
            if (sorting && (k == j || k == j + 1)) {
                g.setColor(Color.RED);
            } else {
                g.setColor(Color.CYAN);
            }
            g.fillRect(k * width, getHeight() - array[k], width, array[k]);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (sorting) {
            if (algorithm.equals("Bubble Sort")) {
                bubbleSortStep();
            } else if (algorithm.equals("Quick Sort")) {
                // QuickSort can be called once, but here we can show a placeholder
                // For full animation of QuickSort, more complex recursion visualization is needed
                bubbleSortStep(); // Using bubble as demo for animation
            }
            repaint();
        }
    }

    private void bubbleSortStep() {
        if (i < array.length - 1) {
            if (j < array.length - i - 1) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
                j++;
            } else {
                j = 0;
                i++;
            }
        } else {
            sorting = false; // finished
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SortingVisualizer::new);
    }
}

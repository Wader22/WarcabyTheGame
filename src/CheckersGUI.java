import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class CheckersGUI extends JFrame {
    private final int TILE_SIZE = 80;
    private final int BOARD_SIZE = 8;

    private Game game;

    public CheckersGUI() {
        game = new Game();
        setTitle("Warcaby");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel() {
            @Override
            public Dimension getPreferredSize() {
                return new Dimension(TILE_SIZE * BOARD_SIZE, TILE_SIZE * BOARD_SIZE);
            }

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawBoard(g);
            }
        };

        panel.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                int col = e.getX() / TILE_SIZE;
                int row = e.getY() / TILE_SIZE;
                try {
                    game.handleClick(row, col);
                } catch (InvalidSelectionException ex) {
                    JOptionPane.showMessageDialog(CheckersGUI.this, ex.getMessage(), "Błąd", JOptionPane.ERROR_MESSAGE);
                }
                repaint();
            }
        });


        setLayout(new BorderLayout());
        add(panel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());

        JLabel turnLabel = new JLabel("Ruch: BIAŁY");
        turnLabel.setHorizontalAlignment(SwingConstants.CENTER);
        bottomPanel.add(turnLabel, BorderLayout.CENTER);

        JButton resetButton = new JButton("Reset");
        resetButton.addActionListener(e -> {
            game.reset();
            repaint();
        });
        bottomPanel.add(resetButton, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);

        // Odświeżanie tekstu z aktualnym graczem
        Timer timer = new Timer(100, e -> {
            turnLabel.setText("Ruch: " + (game.getCurrentPlayer() == Piece.Color.WHITE ? "BIAŁY" : "CZARNY"));
        });
        timer.start();

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void drawBoard(Graphics g) {
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                boolean isDark = (row + col) % 2 == 1;
                g.setColor(isDark ? Color.DARK_GRAY : Color.LIGHT_GRAY);
                g.fillRect(col * TILE_SIZE, row * TILE_SIZE, TILE_SIZE, TILE_SIZE);

                if (game.isPieceSelected() && row == game.getSelectedRow() && col == game.getSelectedCol()) {
                    g.setColor(Color.RED);
                    g.drawRect(col * TILE_SIZE, row * TILE_SIZE, TILE_SIZE - 1, TILE_SIZE - 1);
                    g.drawRect(col * TILE_SIZE + 1, row * TILE_SIZE + 1, TILE_SIZE - 3, TILE_SIZE - 3);
                }

                Piece piece = game.getBoard().getPiece(row, col);
                if (piece != null) {
                    g.setColor(piece.getColor() == Piece.Color.WHITE ? Color.WHITE : Color.BLACK);
                    g.fillOval(col * TILE_SIZE + 10, row * TILE_SIZE + 10, TILE_SIZE - 20, TILE_SIZE - 20);

                    if (piece instanceof King) {
                        if (piece.getColor() == Piece.Color.WHITE) {
                            g.setColor(Color.RED); // biała damka – czerwona obwódka
                        } else {
                            g.setColor(Color.YELLOW); // czarna damka – żółta obwódka
                        }
                        g.drawOval(col * TILE_SIZE + 10, row * TILE_SIZE + 10,
                                TILE_SIZE - 20, TILE_SIZE - 20);
                    }
                }
            }
        }
    }
}
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;

public class TelaDificuldade {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TelaDificuldade::criarTela);
    }

    private static void criarTela() {
        JFrame frame = new JFrame("Exploração dos Reinos Selvagens");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(620, 480);
        frame.setLocationRelativeTo(null);

        JPanel painelPrincipal = new JPanel();
        painelPrincipal.setLayout(new BoxLayout(painelPrincipal, BoxLayout.Y_AXIS));
        painelPrincipal.setBackground(new Color(34, 49, 47));
        painelPrincipal.setBorder(new EmptyBorder(15, 15, 15, 15));

        painelPrincipal.add(criarPainel(
                "Fácil",
                "Aqui você começa no topo da cadeia alimentar, onde seu único objetivo é se alimentar. "
                        + "Nessa dificuldade, você inicia como um Jacaré.",
                new Color(85, 200, 85),
                "easy_icon.png"
        ));

        painelPrincipal.add(Box.createVerticalStrut(15));

        painelPrincipal.add(criarPainel(
                "Médio",
                "Aqui você começa no meio da cadeia alimentar, com o objetivo de subir os níveis "
                        + "até alcançar o topo. Nessa dificuldade, você inicia como uma Cobra.",
                new Color(255, 165, 0),
                "medium_icon.png"
        ));

        painelPrincipal.add(Box.createVerticalStrut(15));

        painelPrincipal.add(criarPainel(
                "Difícil",
                "Aqui você começa na base da cadeia alimentar, onde o principal objetivo é sobreviver "
                        + "o máximo de tempo possível até alcançar o topo.",
                new Color(255, 0, 0),
                "hard_icon.png"
        ));

        frame.add(new JScrollPane(painelPrincipal));
        frame.setVisible(true);
    }

    private static JPanel criarPainel(String titulo, String descricao, Color corTitulo, String icone) {
        JPanel painel = new JPanel(new BorderLayout(10, 10));
        painel.setBackground(new Color(22, 33, 27));
        painel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 4, true),
                new EmptyBorder(10, 10, 10, 10)
        ));

        JLabel labelTitulo = new JLabel(titulo, JLabel.CENTER);
        labelTitulo.setFont(new Font("Georgia", Font.BOLD, 20));
        labelTitulo.setForeground(corTitulo);

        JLabel labelIcone = new JLabel();
        ImageIcon icon = new ImageIcon(icone);
        if (icon.getIconWidth() > 0) {
            labelIcone.setIcon(icon);
        }

        JPanel tituloPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        tituloPanel.setOpaque(false);
        tituloPanel.add(labelIcone);
        tituloPanel.add(labelTitulo);

        JTextArea textDescricao = new JTextArea(descricao);
        textDescricao.setEditable(false);
        textDescricao.setWrapStyleWord(true);
        textDescricao.setLineWrap(true);
        textDescricao.setBackground(new Color(22, 33, 27));
        textDescricao.setForeground(Color.WHITE);
        textDescricao.setFont(new Font("Serif", Font.PLAIN, 15));
        textDescricao.setBorder(new EmptyBorder(5, 5, 5, 5));

        JScrollPane scroll = new JScrollPane(textDescricao);
        scroll.setBorder(null);
        scroll.setPreferredSize(new Dimension(0, 80));

        // 🔹 Efeito de destaque ao passar o mouse
        Font fonteNormal = textDescricao.getFont();
        Font fonteHover = fonteNormal.deriveFont(Font.BOLD);

        painel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                textDescricao.setFont(fonteHover);
                textDescricao.setForeground(new Color(180, 255, 180)); // Verde-claro suave
            }

            @Override
            public void mouseExited(MouseEvent e) {
                textDescricao.setFont(fonteNormal);
                textDescricao.setForeground(Color.WHITE);
            }
        });

        painel.add(tituloPanel, BorderLayout.NORTH);
        painel.add(scroll, BorderLayout.CENTER);

        return painel;
    }
}

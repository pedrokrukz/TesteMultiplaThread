/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.multiplathread;
//* autor: pedrokrukz *//
import javax.swing.*;
import java.awt.event.*;

public class MultiplaThread extends JFrame {
    private final JButton botao;

    public MultiplaThread() {
        super("Aplicação da Thread");
        System.out.println("Dentro da Janela:" + Thread.activeCount());

        botao = new JButton("Botão");
        this.getContentPane().add(botao);
        this.pack();

        botao.addActionListener((ActionEvent e) -> {
            JOptionPane.showMessageDialog(null, "Pressionou o botão 1");
        });
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MultiplaThread janela = new MultiplaThread();
            janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            janela.setVisible(true);
        });}
}

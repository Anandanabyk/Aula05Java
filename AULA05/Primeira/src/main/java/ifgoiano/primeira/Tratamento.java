/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ifgoiano.primeira;

import javax.swing.JOptionPane;

/**
 *
 * @author Mario Henrique
 */
public class Tratamento {
    String nome;
   
    
    void entrada(){
        JOptionPane.showMessageDialog(null,"Bem vindo ao sistema de calculadora");
                
    }
    void entraNome(){
        this.nome = JOptionPane.showInputDialog("Entre com o nome de usuário");
        
    }
    
    char escolheOpcao(String usuario){
        String op;
        JOptionPane.showMessageDialog(null, "Obrigado por usar nosso sistema " +usuario);
        op=JOptionPane.showInputDialog("escolha uma operacao +-/*");
        
        return(op.charAt(0));
    }
    
        void exibirResultado(int resultado){
            JOptionPane.showMessageDialog(null, "= "+resultado);
        }
}

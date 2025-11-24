/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ifgoiano.primeira;

/**
 *
 * @author Mario Henrique
 */
public class Primeira {
            
        public static void main(String[] args){
            char op;
            int resultado=0;
            Tratamento mensagens = new Tratamento();
            Operacoes calc = new Operacoes();
            
            mensagens.entrada();
            mensagens.entraNome();
            op=mensagens.escolheOpcao(mensagens.nome);
            
            switch(op){
                case '+': resultado=calc.soma(2,3);
                        break;
                case '-': resultado=calc.diminuicao(2,3);
                        break;
                        
        }
            mensagens.exibirResultado(resultado);
    }
}
            
    
       

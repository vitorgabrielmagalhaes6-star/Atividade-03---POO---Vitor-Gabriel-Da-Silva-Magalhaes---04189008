
package exerc02_geometria;

import dimensao.bidimensional.TrianguloRetangulo;

public class Exerc02_Geometria {

    public static void main(String[] args) {
        TrianguloRetangulo tr1 = new TrianguloRetangulo();
        
        // TODO 4 apague as linhas de acesso direto aos atributos
        ///////// sabemos que este tipo de acesso é prejudical para o projeto, porque ... (complete)
        tr1.setCateto1(6);
        tr1.setCateto2(5);
        tr1.setHipotenusa(7);
        tr1.setAlturaHipotenusa(4.5);

        
        
        
        
        // TODO 5 através do set, atribua valor 14.5 para o atributo cateto1
        tr1.setCateto1(14.5);
        // TODO 6 através do set, atribua valor 48.1 para o atributo cateto2
        tr1.setCateto2(48.1);
        // TODO 7 através do set, atribua valor 51.2 para o atributo hipotenusa
        tr1.setHipotenusa(51.2);
        // TODO 8 através do set, atribua valor 12.3 para o atributo alturaHipotenusa
        tr1.setAlturaHipotenusa(12.3);
        
        // TODO 9 comente: as atribuições deram certo? Por quê?
        Sim, as atribuições deram certo, pois todos os valores passados aos métodos set são maiores que zero, atendendo à regra de validação da classe. 
        
        // TODO 10 crie aqui uma variável double de nome areaTr1
        double areaTr1;
        // TODO 11 através do objeto tr1, acesse o método calcArea() da classe TrianguloRetangulo 
        areaTr1 = tr1.calcArea();
        ////////// e armazene o valor de retorno do método na variável areaTr1
        // TODO 12 imprima o valor da área da seguinte forma: "Área do triângulo tr1: <VALOR>"
        System.out.println("Área do triângulo tr1: " + areaTr1);
        // TODO 13 comente: por que está dando erro?
        O erro está acontecendo porque o método calcArea() provavelmente está em uma classe com métodos ou atributos que não são public. Em Java, se o método ou atributo não for público, não pode ser acessado de outra classe.
        // TODO 14 comente: o que pode ser feito para resolver este erro?
        Para resolver, mude a visibilidade do método calcArea() (ou calcPerimetro()) para public na classe TrianguloRetangulo.
        // TODO 16 crie aqui uma variável double de nome perimetroTr1
        double perimetroTr1
        // TODO 17 através do objeto tr1, acesse o método calcPerimetro() da classe TrianguloRetangulo 
        perimetroTr1 = tr1.calcPerimetro();
        ////////// e armazene o valor de retorno do método na variável perimetroTr1
        // TODO 18 imprima o valor do perímetro da seguinte forma: "Perímetro do triângulo tr1: <VALOR>"
        System.out.println("Perímetro do triângulo tr1: " + perimetroTr1);
        // TODO 19 comente: por que está dando erro?
        Mesma razão do TODO 13: o método calcPerimetro() não é público, então não pode ser chamado fora da classe TrianguloRetangulo.
        // TODO 20 comente: o que pode ser feito para resolver este erro?
        Mudar o método calcPerimetro() para public.
        // TODO 21 crie um outro objeto através do construtor, passando um valor inválido
        TrianguloRetangulo tr2 = new TrianguloRetangulo(-5, 7);

        // TODO 22 através do objeto da tarefa anterior, chame os métodos calcArea() e calcPerimetro()
        double areaTr2 = tr2.calcArea();
        double perimetroTr2 = tr2.calcPerimetro();

        // TODO 23 imprima os valores dos cálculos
        Área do tr2: 0.0
        Perímetro do tr2: 14.0

        
        // TODO 24 comente: o que acontece? o que fazer para consertar este problema?
        Se você criar um objeto com valor inválido (ex.: TrianguloRetangulo tr2 = new TrianguloRetangulo(0, 5, 7, 3);), o construtor provavelmente imprime "Valor inválido" e encerra o programa.
        Para consertar: sempre passar valores maiores que zero ou tratar a exceção/erro dentro do construtor.
        
        
    }
    
}

import java.util.Scanner;
public class Principal{
    public static void main(String[] args) {
        Eletrodomesticos geladeira1 = new Geladeira(true, 385, "Brastemp", "BRM46MK", 2799.00, 110 );
        Eletrodomesticos geladeira2 = new Geladeira(false, 332, "Consul", "CRD37MB", 1899.00, 110 );
        Eletrodomesticos geladeira3 = new Geladeira(false, 332, "Consul", "CRD37MB", 2041.94, 220);

        Eletrodomesticos microondas1 = new Microondas(false, 1450, "Electrolux", "MEO44", 649.0, 220);
        Eletrodomesticos microondas2 = new Microondas(false, 1100, "Electrolux", "Efficient ME23B", 498.75, 110);
        Eletrodomesticos microondas3 = new Microondas(true, 1000, "Brastemp", "Ative! BMJ38", 799.00, 220);

        Eletrodomesticos televisao1 = new Televisao(55, true, "Samsung", "55U8600F", 2592.55, 220);
        Eletrodomesticos televisao2 = new Televisao(19, false, "Supersonic ", "Sc-1911", 1527.38, 220 );
        Eletrodomesticos televisao3 = new Televisao(24, false, "BAK", "BK-24", 799.00, 220);

        //opcoes
        int opc = 1;
        Scanner sc = new Scanner (System.in);
        
        Desconto descontrometro = new Desconto();

        while(opc != 9){

            System.out.println("- Escolha a opcao -");
            System.out.println("\n1 - Ver geladeira");
            System.out.println("\n2 - Ver microondas");
            System.out.println("\n3 - Ver televisao");
            System.out.println("\n4 - Ver todos os produtor");
            System.out.println("\n5 - Ver resumo de todos os produtor");
            System.out.println("\n6 - Verificar desconto com %");
            System.out.println("\n7 - Verificar desconto em R$");
            System.out.println("\n8 - FAAAAAAAAH");
            System.out.println("\n9 - sair");

            opc = sc.nextInt();
        
            switch (opc) {
                case 1:
                    geladeira1.exibir();
                    geladeira2.exibir();
                    geladeira3.exibir();
                    break;

                case 2:
                    microondas1.exibir();
                    microondas2.exibir();
                    microondas3.exibir();
                    break;

                case 3:
                    televisao1.exibir();
                    televisao2.exibir();
                    televisao3.exibir();
                    break;

                case 4:

                    geladeira1.exibir();
                    geladeira2.exibir();
                    geladeira3.exibir();

                    microondas1.exibir();
                    microondas2.exibir();
                    microondas3.exibir();

                    televisao1.exibir();
                    televisao2.exibir();
                    televisao3.exibir();
                    break;

                case 5:
                    System.out.println("- Geladeira 1 -");
                    System.out.println(geladeira1.getMarca());
                    System.out.println(geladeira1.getModelo());
                    System.out.println(geladeira1.getPreco());
                    System.out.println(geladeira1.getLitros());

                    System.out.println("- Geladeira 2 -");
                    System.out.println(geladeira2.getMarca());
                    System.out.println(geladeira2.getModelo());
                    System.out.println(geladeira2.getPreco());
                    System.out.println(geladeira2.getLitros());


                    System.out.println("- Geladeira 3 -");
                    System.out.println(geladeira3.getMarca());
                    System.out.println(geladeira3.getModelo());
                    System.out.println(geladeira3.getPreco());
                    System.out.println(geladeira3.getLitros());

                    System.out.println("- Microondas 1 -");
                    System.out.println(microondas1.getMarca());
                    System.out.println(microondas1.getModelo());
                    System.out.println(microondas1.getPreco());
                    System.out.println(microondas1.getPotencia());

                    System.out.println("- Microondas 2 -");
                    System.out.println(microondas2.getMarca());
                    System.out.println(microondas2.getModelo());
                    System.out.println(microondas2.getPreco());
                    System.out.println(microondas2.getPotencia());

                    System.out.println("- Microondas 3 -");
                    System.out.println(microondas3.getMarca());
                    System.out.println(microondas3.getModelo());
                    System.out.println(microondas3.getPreco());
                    System.out.println(microondas3.getPotencia());

                    System.out.println("- Televisao 1 -");
                    System.out.println(televisao1.getMarca());
                    System.out.println(televisao1.getModelo());
                    System.out.println(televisao1.getPreco());
                    System.out.println(televisao1.getPolegadas());

                    System.out.println("- Televisao 2 -");
                    System.out.println(televisao2.getMarca());
                    System.out.println(televisao2.getModelo());
                    System.out.println(televisao2.getPreco());
                    System.out.println(televisao2.getPolegadas());

                    System.out.println("- Televisao 3 -");
                    System.out.println(televisao3.getMarca());
                    System.out.println(televisao3.getModelo());
                    System.out.println(televisao3.getPreco());
                    System.out.println(televisao3.getPolegadas());
                    break;
                
                case 6:
                    int opcao1;
                    int desconto;

                    System.out.println("- Escolha a opcao -");
                    System.out.println("\n1 - Ver geladeira 1");
                    System.out.println("\n2 - Ver geladeira 2");
                    System.out.println("\n3 - Ver geladeira 3");

                    System.out.println("\n4 - Ver microondas 1");
                    System.out.println("\n5 - Ver microondas 2");
                    System.out.println("\n6 - Ver microondas 3");

                    System.out.println("\n7 - Ver televisao 1");
                    System.out.println("\n8 - Ver televisao 2");
                    System.out.println("\n9 - Ver televisao 3");

                    opcao1 = sc.nextInt();

                System.out.println("\nQual o valor do desconto em %");
                desconto = sc.nextInt();
                    
                    switch(opcao1){
                        case 1:
                            System.out.println(descontrometro.calcularDesconto(geladeira1, desconto));
                            break;
                        
                        case 2:
                            System.out.println(descontrometro.calcularDesconto(geladeira2, desconto));
                            break;
                            
                        case 3:
                            System.out.println(descontrometro.calcularDesconto(geladeira3, desconto));
                            break;
                            
                        case 4:
                            System.out.println(descontrometro.calcularDesconto(microondas1, desconto));
                            break;
                            
                        case 5:
                            System.out.println(descontrometro.calcularDesconto(microondas2, desconto));
                            break;

                        case 6:
                            System.out.println(descontrometro.calcularDesconto(microondas3, desconto));
                            break;

                        case 7:
                            System.out.println(descontrometro.calcularDesconto(televisao1, desconto));
                            break;

                        case 8:
                            System.out.println(descontrometro.calcularDesconto(televisao2, desconto));
                            break;

                        case 9:
                            System.out.println(descontrometro.calcularDesconto(televisao3, desconto));
                            break;
                    }
                    break;
                case 7:
                    int opcao2;
                    double desconto1;

                    System.out.println("- Escolha a opcao -");
                    System.out.println("\n1 - Ver geladeira 1");
                    System.out.println("\n2 - Ver geladeira 2");
                    System.out.println("\n3 - Ver geladeira 3");

                    System.out.println("\n4 - Ver microondas 1");
                    System.out.println("\n5 - Ver microondas 2");
                    System.out.println("\n6 - Ver microondas 3");

                    System.out.println("\n7 - Ver televisao 1");
                    System.out.println("\n8 - Ver televisao 2");
                    System.out.println("\n9 - Ver televisao 3");

                    opcao2 = sc.nextInt();

                    System.out.println("\nQual o valor do desconto em R$");
                    desconto1 = sc.nextDouble();
                    
                    switch(opcao2){
                        case 1:
                            System.out.println(descontrometro.calcularDesconto(geladeira1, desconto1));
                            break;
                        
                        case 2:
                            System.out.println(descontrometro.calcularDesconto(geladeira2, desconto1));
                            break;
                            
                        case 3:
                            System.out.println(descontrometro.calcularDesconto(geladeira3, desconto1));
                            break;
                            
                        case 4:
                            System.out.println(descontrometro.calcularDesconto(microondas1, desconto1));
                            break;
                            
                        case 5:
                            System.out.println(descontrometro.calcularDesconto(microondas2, desconto1));
                            break;

                        case 6:
                            System.out.println(descontrometro.calcularDesconto(microondas3, desconto1));
                            break;

                        case 7:
                            System.out.println(descontrometro.calcularDesconto(televisao1, desconto1));
                            break;

                        case 8:
                            System.out.println(descontrometro.calcularDesconto(televisao1, desconto1));
                            break;

                        case 9:
                            System.out.println(descontrometro.calcularDesconto(televisao1, desconto1));
                            break;
                    }
                    case 8:
                        System.out.println("FAAAAAAAAAAAH");
                        break;
                default:
                    throw new AssertionError();

            }

        }
    }
}       
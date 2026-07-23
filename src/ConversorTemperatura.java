import java.util.Scanner;

public class ConversorTemperatura {

            public static void main (String[]args) {

                Scanner scanner = new Scanner(System.in);

                   mostrarMenu();

                    int opcao = scanner.nextInt();
                    double temperatura;
                    double resultado;

                    switch (opcao) {

                        case 1:
                            System.out.println("Digite a temperatura em Celsius:");
                            temperatura = scanner.nextDouble();
                            resultado = converterCelsiusParaFahrenheit(temperatura);
                            exibirResultado("Celsius", "Fahrenheit",
                                    temperatura,
                                    resultado, "°C",
                                    "°F");
                            break;

                        case 2:
                            System.out.println("Digite a temperatura em Fahrenheit:");
                            temperatura = scanner.nextDouble();
                            resultado = converterFahrenheitParaCelsius(temperatura);
                            exibirResultado("Fahrenheit", "Celsius",
                                    temperatura,
                                    resultado, "°F",
                                    "°C");
                            break;

                        case 3:
                            System.out.println("Digite a temperatura em Celsius:");
                            temperatura = scanner.nextDouble();
                            resultado = converterCelsiusParaKelvin(temperatura);
                            exibirResultado("Celsius", "Kelvin",
                                    temperatura,
                                    resultado, "°C",
                                    "K");
                            break;

                        case 4:
                            System.out.println("Digite a temperatura em Kelvin:");
                            temperatura = scanner.nextDouble();
                            resultado = converterKelvinParaCelsius(temperatura);
                            exibirResultado("Kelvin", "Celsius",
                                    temperatura,
                                    resultado, "K",
                                    "°C");
                            break;

                        default:
                            System.out.println("Opção inválida!");
                    }

                    scanner.close();
                }

    public static void mostrarMenu() {
        System.out.println("=============================");
        System.out.println("   CONVERSOR DE TEMPERATURA  ");
        System.out.println("=============================");
        System.out.println("1 - Celsius para Fahrenheit");
        System.out.println("2 - Fahrenheit para Celsius");
        System.out.println("3 - Celsius para Kelvin");
        System.out.println("4 - Kelvin para Celsius");
        System.out.println("-----------------------------");
        System.out.print("Escolha uma opção: ");
    }

    public static void exibirResultado(String de, String para,
                                       double tempOriginal,
                                       double tempConvertida,
                                       String simbolOriginal,
                                       String simboloConvertido) {
        System.out.println("\n=============================");
        System.out.println("    RESULTADO DA CONVERSÃO   ");
        System.out.println("=============================");
        System.out.printf("Conversão....: %s -> %s%n", de, para);
        System.out.printf("Entrada......: %.2f %s%n", tempOriginal, simbolOriginal);
        System.out.println("-----------------------------");
        System.out.printf("Resultado....: %.2f %s%n", tempConvertida, simboloConvertido);
    }

       public static double converterCelsiusParaFahrenheit ( double celsius){
            return (celsius * 9 / 5) + 32.0;
        }

        public static double converterFahrenheitParaCelsius ( double fahrenheit){
            return (fahrenheit - 32.0) * 5 / 9;
        }

        public static double converterCelsiusParaKelvin ( double celsius){
            return (celsius + 273.15);
        }

        public static double converterKelvinParaCelsius ( double kelvin){
            return (kelvin - 273.15);
        }
    }

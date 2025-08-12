package br.com.infnet;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static br.com.infnet.CalculadoraDeImc.calcularIMC;
import static br.com.infnet.CalculadoraDeImc.classificarIMC;
import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraDeImcTest {

    @Test
    @DisplayName("Deve calcular IMC e classificar como Saudável")
    public void deveCalcularIndiceNormal() {
        double imc = calcularIMC(75, 1.81);
        assertEquals(22.89, imc);
        assertEquals("Saudável", classificarIMC(imc));
    }

    @Test
    @DisplayName("Deve calcular IMC extremo e classificar como Obesidade Grau III")
    public void deveCalcularIndiceExtremo() {
        double imc = calcularIMC(900, 1.0);
        assertEquals(900.0, imc);
        assertEquals("Obesidade Grau III", classificarIMC(imc));
    }

    @Test
    @DisplayName("Deve lançar erro para peso inválido (negativo e zero)")
    public void deveLancarErroParaEntradasInvalidasPeso() {
        assertThrows(IllegalArgumentException.class, () -> calcularIMC(-1, 1.81));
        assertThrows(IllegalArgumentException.class, () -> calcularIMC(0, 1.81));
    }

    @Test
    @DisplayName("Deve lançar erro para altura inválida (negativa e zero)")
    public void deveLancarErroParaEntradasInvalidasAltura() {
        assertThrows(IllegalArgumentException.class, () -> calcularIMC(75, -1));
        assertThrows(IllegalArgumentException.class, () -> calcularIMC(75, 0));
    }

    // Testes de classificação por faixas e limites
    @Test
    @DisplayName("Classificação: Magreza grave (< 16.0)")
    public void deveClassificarMagrezaGrave() {
        assertEquals("Magreza grave", classificarIMC(15.99));
    }

    @Test
    @DisplayName("Classificação: Magreza moderada [16.0, 17.0)")
    public void deveClassificarMagrezaModerada() {
        assertEquals("Magreza moderada", classificarIMC(16.0));
        assertEquals("Magreza moderada", classificarIMC(16.99));
    }

    @Test
    @DisplayName("Classificação: Magreza leve [17.0, 18.5)")
    public void deveClassificarMagrezaLeve() {
        assertEquals("Magreza leve", classificarIMC(17.0));
        assertEquals("Magreza leve", classificarIMC(18.49));
    }

    @Test
    @DisplayName("Classificação: Saudável [18.5, 25.0)")
    public void deveClassificarSaudavel() {
        assertEquals("Saudável", classificarIMC(18.5));
        assertEquals("Saudável", classificarIMC(24.99));
    }

    @Test
    @DisplayName("Classificação: Sobrepeso [25.0, 30.0)")
    public void deveClassificarSobrepeso() {
        assertEquals("Sobrepeso", classificarIMC(25.0));
        assertEquals("Sobrepeso", classificarIMC(29.99));
    }

    @Test
    @DisplayName("Classificação: Obesidade Grau I [30.0, 35.0)")
    public void deveClassificarObesidadeGrauI() {
        assertEquals("Obesidade Grau I", classificarIMC(30.0));
        assertEquals("Obesidade Grau I", classificarIMC(34.99));
    }

    @Test
    @DisplayName("Classificação: Obesidade Grau II [35.0, 40.0)")
    public void deveClassificarObesidadeGrauII() {
        assertEquals("Obesidade Grau II", classificarIMC(35.0));
        assertEquals("Obesidade Grau II", classificarIMC(39.99));
    }

    @Test
    @DisplayName("Classificação: Obesidade Grau III (>= 40.0)")
    public void deveClassificarObesidadeGrauIII() {
        assertEquals("Obesidade Grau III", classificarIMC(40.0));
        assertEquals("Obesidade Grau III", classificarIMC(60.0));
    }
}
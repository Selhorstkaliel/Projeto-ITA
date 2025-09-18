package com.ita.servlet;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Servlet for temperature conversion between Celsius and Fahrenheit
 * 
 * Conversion formulas:
 * - Celsius to Fahrenheit: F = ((C * 9) / 5) + 32
 * - Fahrenheit to Celsius: C = ((F - 32) * 5) / 9
 */
public class TemperatureConverterServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        
        try {
            // Get form parameters
            String conversionType = request.getParameter("conversionType");
            String temperatureStr = request.getParameter("temperature");
            
            // Validate input parameters
            if (conversionType == null || conversionType.trim().isEmpty()) {
                showError(out, "Tipo de conversão não foi selecionado.");
                return;
            }
            
            if (temperatureStr == null || temperatureStr.trim().isEmpty()) {
                showError(out, "Valor da temperatura não foi fornecido.");
                return;
            }
            
            // Parse temperature value
            double inputTemperature;
            try {
                inputTemperature = Double.parseDouble(temperatureStr);
            } catch (NumberFormatException e) {
                showError(out, "Valor da temperatura inválido. Por favor, digite um número.");
                return;
            }
            
            // Perform conversion based on type
            double convertedTemperature;
            String fromUnit, toUnit;
            
            switch (conversionType) {
                case "celsiusToFahrenheit":
                    convertedTemperature = celsiusToFahrenheit(inputTemperature);
                    fromUnit = "°C";
                    toUnit = "°F";
                    break;
                    
                case "fahrenheitToCelsius":
                    convertedTemperature = fahrenheitToCelsius(inputTemperature);
                    fromUnit = "°F";
                    toUnit = "°C";
                    break;
                    
                default:
                    showError(out, "Tipo de conversão inválido.");
                    return;
            }
            
            // Display result
            showResult(out, inputTemperature, fromUnit, convertedTemperature, toUnit);
            
        } catch (Exception e) {
            showError(out, "Erro interno do servidor: " + e.getMessage());
        }
    }
    
    /**
     * Convert Celsius to Fahrenheit
     * Formula: F = ((C * 9) / 5) + 32
     */
    private double celsiusToFahrenheit(double celsius) {
        return ((celsius * 9) / 5) + 32;
    }
    
    /**
     * Convert Fahrenheit to Celsius  
     * Formula: C = ((F - 32) * 5) / 9
     */
    private double fahrenheitToCelsius(double fahrenheit) {
        return ((fahrenheit - 32) * 5) / 9;
    }
    
    /**
     * Display successful conversion result
     */
    private void showResult(PrintWriter out, double input, String fromUnit, 
                           double result, String toUnit) {
        out.println("<!DOCTYPE html>");
        out.println("<html lang='pt-BR'>");
        out.println("<head>");
        out.println("    <meta charset='UTF-8'>");
        out.println("    <meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("    <title>Resultado da Conversão - ITA</title>");
        out.println("    <style>");
        out.println("        body { font-family: Arial, sans-serif; max-width: 600px; margin: 50px auto; padding: 20px; background-color: #f5f5f5; }");
        out.println("        .container { background-color: white; padding: 30px; border-radius: 10px; box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1); }");
        out.println("        h1 { color: #333; text-align: center; margin-bottom: 30px; }");
        out.println("        .result { background-color: #d4edda; border: 1px solid #c3e6cb; padding: 20px; border-radius: 5px; text-align: center; font-size: 18px; color: #155724; margin-bottom: 20px; }");
        out.println("        .back-link { text-align: center; margin-top: 20px; }");
        out.println("        .back-link a { display: inline-block; background-color: #007bff; color: white; text-decoration: none; padding: 10px 20px; border-radius: 5px; }");
        out.println("        .back-link a:hover { background-color: #0056b3; }");
        out.println("        .conversion-details { background-color: #f8f9fa; padding: 15px; border-radius: 5px; margin-top: 20px; font-size: 14px; color: #666; }");
        out.println("    </style>");
        out.println("</head>");
        out.println("<body>");
        out.println("    <div class='container'>");
        out.println("        <h1>Resultado da Conversão</h1>");
        out.println("        <div class='result'>");
        out.printf("            <strong>%,.2f%s = %.2f%s</strong>%n", input, fromUnit, result, toUnit);
        out.println("        </div>");
        out.println("        <div class='conversion-details'>");
        out.printf("            <strong>Detalhes:</strong><br>%n");
        out.printf("            Valor original: %.2f%s<br>%n", input, fromUnit);
        out.printf("            Valor convertido: %.2f%s<br>%n", result, toUnit);
        out.printf("            Fórmula aplicada: %s%n", getFormulaText(fromUnit.equals("°C")));
        out.println("        </div>");
        out.println("        <div class='back-link'>");
        out.println("            <a href='javascript:history.back()'>← Voltar</a>");
        out.println("            <a href='index.html' style='margin-left: 10px;'>Nova Conversão</a>");
        out.println("        </div>");
        out.println("    </div>");
        out.println("</body>");
        out.println("</html>");
    }
    
    /**
     * Display error message
     */
    private void showError(PrintWriter out, String errorMessage) {
        out.println("<!DOCTYPE html>");
        out.println("<html lang='pt-BR'>");
        out.println("<head>");
        out.println("    <meta charset='UTF-8'>");
        out.println("    <meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("    <title>Erro - Conversor de Temperatura</title>");
        out.println("    <style>");
        out.println("        body { font-family: Arial, sans-serif; max-width: 600px; margin: 50px auto; padding: 20px; background-color: #f5f5f5; }");
        out.println("        .container { background-color: white; padding: 30px; border-radius: 10px; box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1); }");
        out.println("        h1 { color: #dc3545; text-align: center; margin-bottom: 30px; }");
        out.println("        .error { background-color: #f8d7da; border: 1px solid #f5c6cb; padding: 20px; border-radius: 5px; color: #721c24; margin-bottom: 20px; }");
        out.println("        .back-link { text-align: center; margin-top: 20px; }");
        out.println("        .back-link a { display: inline-block; background-color: #007bff; color: white; text-decoration: none; padding: 10px 20px; border-radius: 5px; }");
        out.println("        .back-link a:hover { background-color: #0056b3; }");
        out.println("    </style>");
        out.println("</head>");
        out.println("<body>");
        out.println("    <div class='container'>");
        out.println("        <h1>Erro na Conversão</h1>");
        out.println("        <div class='error'>");
        out.println("            " + errorMessage);
        out.println("        </div>");
        out.println("        <div class='back-link'>");
        out.println("            <a href='javascript:history.back()'>← Voltar</a>");
        out.println("            <a href='index.html' style='margin-left: 10px;'>Tentar Novamente</a>");
        out.println("        </div>");
        out.println("    </div>");
        out.println("</body>");
        out.println("</html>");
    }
    
    /**
     * Get formula text for display
     */
    private String getFormulaText(boolean celsiusToFahrenheit) {
        if (celsiusToFahrenheit) {
            return "F = ((C × 9) ÷ 5) + 32";
        } else {
            return "C = ((F - 32) × 5) ÷ 9";
        }
    }
}
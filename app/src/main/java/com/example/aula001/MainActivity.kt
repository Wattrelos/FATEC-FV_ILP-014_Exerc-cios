package com.example.aula001

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

/**
 * ==============================================================================
 * AULA 01: CALCULADORA BÁSICA EM ANDROID (KOTLIN)
 * ==============================================================================
 * Conceitos didáticos abordados:
 * 1. Ciclo de vida básico de uma Activity: método onCreate()
 * 2. Conexão entre código e layout visual com setContentView()
 * 3. Mapeamento de componentes do XML para Kotlin com findViewById()
 * 4. Captura de eventos de toque com setOnClickListener()
 * 5. Validação segura e conversão numérica usando toFloatOrNull()
 * 6. Funções de Ordem Superior (Higher-Order Functions / Lambdas) para reaproveitamento (DRY)
 * 7. Exibição de alertas rápidos com Toast
 * ==============================================================================
 */
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Liga este arquivo de código (Kotlin) ao arquivo de layout visual (activity_main.xml)
        setContentView(R.layout.activity_main)

        // -------------------------------------------------------------
        // 1. MAPEAMENTO DOS COMPONENTES VISUAIS (XML -> KOTLIN)
        // Usamos o findViewById para encontrar cada elemento da interface pelo seu ID
        // -------------------------------------------------------------
        val entrada1 = findViewById<EditText>(R.id.entrada1)           // Campo para digitar o 1º número
        val entrada2 = findViewById<EditText>(R.id.entrada2)           // Campo para digitar o 2º número
        val btnSomar = findViewById<Button>(R.id.somar)               // Botão de Soma (+)
        val btnSubtrair = findViewById<Button>(R.id.subtrair)         // Botão de Subtração (-)
        val btnMultiplicar = findViewById<Button>(R.id.multiplicar)   // Botão de Multiplicação (x)
        val btnDividir = findViewById<Button>(R.id.dividir)           // Botão de Divisão (/)
        val txtResultado = findViewById<TextView>(R.id.resultado)     // Texto onde o resultado será exibido

        // -------------------------------------------------------------
        // 2. FUNÇÃO AUXILIAR DE CÁLCULO (Higher-Order Function)
        // Centraliza a lógica de ler valores, validar e exibir o resultado
        // -------------------------------------------------------------
        fun calcular(operacao: (Float, Float) -> Float, simbolo: String) {
            // Obtém o texto digitado em cada campo
            val texto1 = entrada1.text.toString().trim()
            val texto2 = entrada2.text.toString().trim()

            // Converte os textos para números decimais (Float). Se o campo estiver vazio ou inválido, retorna null
            val n1 = texto1.toFloatOrNull()
            val n2 = texto2.toFloatOrNull()

            // Validação 1: Se algum dos campos não for um número válido, exibe um alerta rápido (Toast)
            if (n1 == null || n2 == null) {
                Toast.makeText(this, getString(R.string.calc_erro_preenchimento), Toast.LENGTH_SHORT).show()
                return // Encerra a função sem calcular
            }

            // Validação 2: Divisão por zero não é permitida
            if (simbolo == "/" && n2 == 0f) {
                txtResultado.text = getString(R.string.calc_erro_divisao_zero)
                return // Encerra a função
            }

            // Executa a operação matemática correspondente recebida via lambda
            val resultado = operacao(n1, n2)

            // Formata o número (exibe como inteiro se não houver casas decimais)
            val resultadoFormatado = if (resultado % 1 == 0f) resultado.toInt().toString() else resultado.toString()

            // Atualiza o texto na tela com o resultado final formatado
            txtResultado.text = "Resultado: $n1 $simbolo $n2 = $resultadoFormatado"
        }

        // -------------------------------------------------------------
        // 3. EVENTOS DE CLIQUE DOS BOTÕES (Listeners)
        // -------------------------------------------------------------

        // Ao clicar no botão de Soma (+)
        btnSomar.setOnClickListener {
            calcular({ a, b -> a + b }, "+")
        }

        // Ao clicar no botão de Subtração (-)
        btnSubtrair.setOnClickListener {
            calcular({ a, b -> a - b }, "-")
        }

        // Ao clicar no botão de Multiplicação (x)
        btnMultiplicar.setOnClickListener {
            calcular({ a, b -> a * b }, "*")
        }

        // Ao clicar no botão de Divisão (/)
        btnDividir.setOnClickListener {
            calcular({ a, b -> a / b }, "/")
        }
    }
}
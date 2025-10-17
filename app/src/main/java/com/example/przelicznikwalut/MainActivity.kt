package com.example.przelicznikwalut

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Deklaracja elementów interfejsu
    private lateinit var editTextAmount: EditText
    private lateinit var radioGroupSource: RadioGroup
    private lateinit var radioGroupTarget: RadioGroup
    private lateinit var buttonCalculate: Button
    private lateinit var textViewResult: TextView
    private lateinit var buttonClear: Button
    private lateinit var textViewMessage: TextView

    // Stałe kursów walut
    companion object {
        const val EUR_TO_PLN = 4.30
        const val USD_TO_PLN = 4.00
        const val EUR_TO_USD = 1.075
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicjalizacja elementów interfejsu
        initializeViews()

        // Ustawienie domyślnych wartości
        setDefaultValues()

        // Ustawienie obsługi zdarzeń
        setupEventListeners()
    }

    /*************************************************
     * nazwa funkcji: initializeViews
     * parametry wejściowe: brak
     * wartość zwracana: brak - inicjalizuje widoki
     * autor: 123456
     *************************************************/
    private fun initializeViews() {
        editTextAmount = findViewById(R.id.editTextAmount)
        radioGroupSource = findViewById(R.id.radioGroupSource)
        radioGroupTarget = findViewById(R.id.radioGroupTarget)
        buttonCalculate = findViewById(R.id.buttonCalculate)
        textViewResult = findViewById(R.id.textViewResult)
        buttonClear = findViewById(R.id.buttonClear)
        textViewMessage = findViewById(R.id.textViewMessage)
    }

    /*************************************************
     * nazwa funkcji: setDefaultValues
     * parametry wejściowe: brak
     * wartość zwracana: brak - ustawia domyślne wartości
     * autor: 123456
     *************************************************/
    private fun setDefaultValues() {
        // Domyślnie zaznaczone PLN -> EUR
        findViewById<RadioButton>(R.id.radioSourcePLN).isChecked = true
        findViewById<RadioButton>(R.id.radioTargetEUR).isChecked = true

        // Początkowa wiadomość
        textViewMessage.text = "Autor 123456"
        textViewResult.text = ""
    }

    /*************************************************
     * nazwa funkcji: setupEventListeners
     * parametry wejściowe: brak
     * wartość zwracana: brak - konfiguruje obsługę zdarzeń
     * autor: 123456
     *************************************************/
    private fun setupEventListeners() {
        buttonCalculate.setOnClickListener {
            calculateCurrency()
        }

        buttonClear.setOnClickListener {
            clearForm()
        }
    }

    /*************************************************
     * nazwa funkcji: calculateCurrency
     * parametry wejściowe: brak
     * wartość zwracana: brak - przelicza waluty
     * autor: 123456
     *************************************************/
    private fun calculateCurrency() {
        val amountText = editTextAmount.text.toString()

        // Walidacja kwoty
        if (amountText.isEmpty()) {
            textViewMessage.text = "Wprowadź kwotę do przeliczenia"
            textViewResult.text = ""
            return
        }

        val amount = amountText.toDoubleOrNull()
        if (amount == null || amount <= 0) {
            textViewMessage.text = "Kwota musi być liczbą dodatnią"
            textViewResult.text = ""
            return
        }

        // Pobranie wybranych walut
        val sourceCurrency = getSelectedCurrency(radioGroupSource)
        val targetCurrency = getSelectedCurrency(radioGroupTarget)

        // Sprawdzenie czy waluty są różne
        if (sourceCurrency == targetCurrency) {
            textViewMessage.text = "Wybierz różne waluty"
            textViewResult.text = ""
            return
        }

        // Przeliczenie waluty
        val result = convertCurrency(amount, sourceCurrency, targetCurrency)

        // Wyświetlenie wyniku
        val formattedResult = String.format("%.2f", result)
        textViewResult.text = "$amountText $sourceCurrency = $formattedResult $targetCurrency"
        textViewMessage.text = "Przeliczono pomyślnie"
    }

    /*************************************************
     * nazwa funkcji: getSelectedCurrency
     * parametry wejściowe: radioGroup - grupa radiobuttonów
     * wartość zwracana: String - kod wybranej waluty
     * autor: 123456
     *************************************************/
    private fun getSelectedCurrency(radioGroup: RadioGroup): String {
        val selectedId = radioGroup.checkedRadioButtonId
        return when (selectedId) {
            R.id.radioSourcePLN, R.id.radioTargetPLN -> "PLN"
            R.id.radioSourceEUR, R.id.radioTargetEUR -> "EUR"
            R.id.radioSourceUSD, R.id.radioTargetUSD -> "USD"
            else -> "PLN"
        }
    }

    /*************************************************
     * nazwa funkcji: convertCurrency
     * parametry wejściowe: amount - kwota, source - waluta źródłowa, target - waluta docelowa
     * wartość zwracana: Double - przeliczona kwota
     * autor: 123456
     *************************************************/
    private fun convertCurrency(amount: Double, source: String, target: String): Double {
        // Najpierw przelicz na PLN (jeśli trzeba)
        val amountInPLN = when (source) {
            "PLN" -> amount
            "EUR" -> amount * EUR_TO_PLN
            "USD" -> amount * USD_TO_PLN
            else -> amount
        }

        // Potem przelicz z PLN na walutę docelową
        return when (target) {
            "PLN" -> amountInPLN
            "EUR" -> amountInPLN / EUR_TO_PLN
            "USD" -> amountInPLN / USD_TO_PLN
            else -> amountInPLN
        }
    }

    /*************************************************
     * nazwa funkcji: clearForm
     * parametry wejściowe: brak
     * wartość zwracana: brak - czyści formularz
     * autor: 123456
     *************************************************/
    private fun clearForm() {
        editTextAmount.setText("")
        findViewById<RadioButton>(R.id.radioSourcePLN).isChecked = true
        findViewById<RadioButton>(R.id.radioTargetEUR).isChecked = true
        textViewResult.text = ""
        textViewMessage.text = "Formularz wyczyszczony"
    }
}
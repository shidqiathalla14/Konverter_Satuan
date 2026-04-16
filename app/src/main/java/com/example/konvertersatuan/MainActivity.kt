package com.example.konvertersatuan

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var inputNilai: EditText
    lateinit var spinnerKonversi: Spinner
    lateinit var btnConvert: Button
    lateinit var btnReset: Button
    lateinit var hasilText: TextView

    var pilihan = arrayOf(
        "Meter ke Centimeter",
        "Meter ke Kilometer",
        "Meter ke Kaki",
        "Kilogram ke Gram",
        "Kilogram ke Ons",
        "Kilogram ke Pound"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        inputNilai = findViewById(R.id.inputNilai)
        spinnerKonversi = findViewById(R.id.spinnerKonversi)
        btnConvert = findViewById(R.id.btnConvert)
        btnReset = findViewById(R.id.btnReset)
        hasilText = findViewById(R.id.hasilText)

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            pilihan
        )

        spinnerKonversi.adapter = adapter

        btnConvert.setOnClickListener {

            val nilai = inputNilai.text.toString()

            if (nilai.isEmpty()) {
                hasilText.text = "Masukkan angka terlebih dahulu"
                return@setOnClickListener
            }

            val angka = nilai.toDouble()
            val posisi = spinnerKonversi.selectedItemPosition

            var hasil = 0.0
            var satuan = ""

            when (posisi) {

                0 -> {
                    hasil = angka * 100
                    satuan = "cm"
                }

                1 -> {
                    hasil = angka / 1000
                    satuan = "km"
                }

                2 -> {
                    hasil = angka * 3.28084
                    satuan = "ft"
                }

                3 -> {
                    hasil = angka * 1000
                    satuan = "gram"
                }

                4 -> {
                    hasil = angka * 10
                    satuan = "ons"
                }

                5 -> {
                    hasil = angka * 2.20462
                    satuan = "pound"
                }
            }

            hasilText.text = "Hasil: $hasil $satuan"
        }

        btnReset.setOnClickListener {

            inputNilai.text.clear()
            spinnerKonversi.setSelection(0)
            hasilText.text = "0"

            Toast.makeText(
                this,
                "Data berhasil direset",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
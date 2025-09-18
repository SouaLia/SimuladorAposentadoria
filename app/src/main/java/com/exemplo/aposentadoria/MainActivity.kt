package com.exemplo.aposentadoria

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.exemplo.aposentadoria.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //Dados do spinner
        val itens = listOf("masculino", "feminino")
        //Configurando o adapter
        val adapter= ArrayAdapter(this, android.R.layout.simple_spinner_item, itens)

        binding.spinner.adapter = adapter
        binding.buttonCalcular.setOnClickListener {
            val sexoSelecionado = binding.spinner.selectedItem as String
            val idade = binding.editIdade.text.toString().toLong()
            var resultados: Long
            //Calculos do resultado
            if (idade == null){
                binding.textResultado.text = "Informe uma idade!"
            } else{
                if (sexoSelecionado.trim() == "masculino") {
                    resultados = 65-idade
                } else{
                    resultados = 62-idade
                }
                //logica para a resposta
                if (resultados > 0){
                    binding.textResultado.text = "Faltam $resultados anos para você se aposentar."
                } else if (resultados < 0){
                    resultados = resultados*(-1)
                    binding.textResultado.text = "Você já deveria estar aposentado há $resultados anos."
                } else {
                    binding.textResultado.text = "Você deve se aposentar esse ano."
                }
            }
        }
    }
}
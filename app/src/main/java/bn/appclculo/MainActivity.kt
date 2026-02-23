package bn.appclculo



import android.os.Bundle
import android.view.inputmethod.InputMethodManager
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var modoCalculo = "V"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnV = findViewById<Button>(R.id.btnV)
        val btnI = findViewById<Button>(R.id.btnI)
        val btnR = findViewById<Button>(R.id.btnR)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        val btnLimpar = findViewById<Button>(R.id.btnLimpar)
        val vl1 = findViewById<EditText>(R.id.vl1)
        val vl2 = findViewById<EditText>(R.id.vl2)
        val txtResultado = findViewById<TextView>(R.id.txtResultado)

        btnV.setOnClickListener { modoCalculo = "V"; vl1.hint = "Resistência (Ω)"; vl2.hint = "Corrente (I)" }
        btnI.setOnClickListener { modoCalculo = "I"; vl1.hint = "Tensão (V)"; vl2.hint = "Resistência (Ω)" }
        btnR.setOnClickListener { modoCalculo = "R"; vl1.hint = "Tensão (V)"; vl2.hint = "Corrente (I)" }

        btnCalcular.setOnClickListener {
            val s1 = vl1.text.toString()
            val s2 = vl2.text.toString()

            if (s1.isNotEmpty() && s2.isNotEmpty()) {
                val n1 = s1.toDouble()
                val n2 = s2.toDouble()
                var res = 0.0

                when (modoCalculo) {
                    "V" -> { res = n1 * n2; txtResultado.text = "Tensão: %.2f V".format(res) }
                    "I" -> { res = n1 / n2; txtResultado.text = "Corrente: %.2f A".format(res) }
                    "R" -> { res = n1 / n2; txtResultado.text = "Resistência: %.2f Ω".format(res) }
                }

                // Fecha teclado
                val imm = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager
                imm.hideSoftInputFromWindow(currentFocus?.windowToken, 0)
            } else {
                Toast.makeText(this, "Preencha os valores!", Toast.LENGTH_SHORT).show()
            }
        }

        btnLimpar.setOnClickListener {
            vl1.text.clear()
            vl2.text.clear()
            txtResultado.text = "0000"
        }
    }
}
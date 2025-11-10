package com.example.numberlist

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.ListView
import android.widget.RadioButton
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.sqrt

class MainActivity : AppCompatActivity() {

    // Khai báo các thành phần UI
    private lateinit var editTextNumberLimit: EditText
    private lateinit var listViewResults: ListView
    private lateinit var textViewEmpty: TextView

    // Khai báo các RadioButton
    private lateinit var radioOdd: RadioButton
    private lateinit var radioEven: RadioButton
    private lateinit var radioPrime: RadioButton
    private lateinit var radioSquare: RadioButton
    private lateinit var radioPerfect: RadioButton
    private lateinit var radioFibonacci: RadioButton

    // Danh sách để quản lý tất cả các RadioButton
    private lateinit var radioButtons: List<RadioButton>

    // Adapter và danh sách dữ liệu cho ListView
    private lateinit var listAdapter: ArrayAdapter<Int>
    private val numberList = ArrayList<Int>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Ánh xạ các View
        editTextNumberLimit = findViewById(R.id.editTextNumberLimit)
        listViewResults = findViewById(R.id.listViewResults)
        textViewEmpty = findViewById(R.id.textViewEmpty)

        radioOdd = findViewById(R.id.radioOdd)
        radioEven = findViewById(R.id.radioEven)
        radioPrime = findViewById(R.id.radioPrime)
        radioSquare = findViewById(R.id.radioSquare)
        radioPerfect = findViewById(R.id.radioPerfect)
        radioFibonacci = findViewById(R.id.radioFibonacci)

        // Gom các RadioButton vào một danh sách để dễ quản lý
        radioButtons = listOf(radioOdd, radioEven, radioPrime, radioSquare, radioPerfect, radioFibonacci)

        // Thiết lập Adapter cho ListView
        listAdapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, numberList)
        listViewResults.adapter = listAdapter

        // Lắng nghe sự kiện thay đổi của EditText
        editTextNumberLimit.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                updateNumberList()
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // *** TỰ TẠO RA HÀNH VI CỦA RADIOGROUP ***
        val radioListener = View.OnClickListener { clickedView ->
            // Khi một RadioButton được click, bỏ check tất cả các nút khác
            for (button in radioButtons) {
                // Nếu id của nút trong vòng lặp khác với id của nút vừa được click
                // thì bỏ check nó đi.
                if (button.id != clickedView.id) {
                    button.isChecked = false
                }
            }
            // Cập nhật lại danh sách sau khi đã chọn
            updateNumberList()
        }

        // Gán listener này cho tất cả các RadioButton
        radioButtons.forEach { it.setOnClickListener(radioListener) }

        // Mặc định chọn một nút khi khởi động
        radioOdd.isChecked = true
        updateNumberList() // Cập nhật danh sách lần đầu
    }

    private fun updateNumberList() {
        val limitText = editTextNumberLimit.text.toString()
        val limit = limitText.toIntOrNull() ?: 0

        numberList.clear()

        // Tìm xem RadioButton nào đang được chọn
        val selectedButton = radioButtons.firstOrNull { it.isChecked }

        if (selectedButton != null && limit > 0) {
            for (i in 0 until limit) {
                val conditionMet = when (selectedButton.id) {
                    R.id.radioOdd -> isOdd(i)
                    R.id.radioEven -> isEven(i)
                    R.id.radioPrime -> isPrime(i)
                    R.id.radioSquare -> isPerfectSquare(i)
                    R.id.radioPerfect -> isPerfectNumber(i)
                    R.id.radioFibonacci -> isFibonacci(i)
                    else -> false
                }
                if (conditionMet) {
                    numberList.add(i)
                }
            }
        }

        // Hiển thị/ẩn danh sách hoặc thông báo
        if (numberList.isEmpty()) {
            listViewResults.visibility = View.GONE
            textViewEmpty.visibility = View.VISIBLE
        } else {
            listViewResults.visibility = View.VISIBLE
            textViewEmpty.visibility = View.GONE
        }
        listAdapter.notifyDataSetChanged()
    }

    // --- CÁC HÀM KIỂM TRA SỐ ---
    private fun isOdd(n: Int): Boolean = n % 2 != 0
    private fun isEven(n: Int): Boolean = n % 2 == 0
    private fun isPrime(n: Int): Boolean {
        if (n <= 1) return false
        for (i in 2..sqrt(n.toDouble()).toInt()) {
            if (n % i == 0) return false
        }
        return true
    }
    private fun isPerfectSquare(n: Int): Boolean {
        if (n < 0) return false
        val sqrt = sqrt(n.toDouble()).toInt()
        return sqrt * sqrt == n
    }
    private fun isPerfectNumber(n: Int): Boolean {
        if (n <= 1) return false
        var sum = 1
        for (i in 2..sqrt(n.toDouble()).toInt()) {
            if (n % i == 0) {
                sum += i
                if (i * i != n) {
                    sum += n / i
                }
            }
        }
        return sum == n
    }
    private fun isFibonacci(n: Int): Boolean {
        if (n < 0) return false
        return isPerfectSquare(5 * n * n + 4) || isPerfectSquare(5 * n * n - 4)
    }
}
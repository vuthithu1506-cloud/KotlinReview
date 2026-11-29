package jp.techacademy.vuthi.thu.kotlinreview

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import jp.techacademy.vuthi.thu.kotlinreview.ui.theme.KotlinReviewTheme
import android.util.Log

interface Thinkable {
    fun think()
}

// Humanクラス宣言
class Human(
    name: String,
    age: Int,
    val hobby: String
):
    Animal(name, age), Thinkable {
    override fun say() {
        Log.d("KotlinReview", "私の名前は${name}です。年は${age}歳です。")
    }
    override fun think() {
        Log.d("KotlinReview", "私は${hobby}について考える。")
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val human1 = Human("ブーチートゥ", 34,"神社巡り")
        val human2 = Human( name = "飯田　惠介", age = 49, hobby = "読書")

        human1.say()
        human1.think()

        human2.say()
        human2.think()

        enableEdgeToEdge()
        setContent {
            KotlinReviewTheme{
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding -> Greeting(
                    name = "Android",
                    modifier = Modifier.padding(innerPadding)
                )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    KotlinReviewTheme {
        Greeting("Android")
    }
}
import kotlinx.coroutines.*

fun main() = runBlocking {
    try {
        var cars = arrayOfNulls<Car>(3)

        for (i in 0..2) {
            println("Машина № ${i + 1}")

            print("Марка: ")
            val brand = readLine()!!.toString()
            if (brand.isBlank()) throw Exception ("Марка не может быть пустой!")

            print("Мощность(л.с) : ")
            val power = readLine()!!.toInt()
            if (power <= 0) throw Exception ("Мощность должна быть больше 0!")

            print("Цена(руб): ")
            val price = readLine()!!.toDouble()
            if (price <= 0) throw Exception ("Цена должна быть больше 0!")

            cars[i] = Car(brand, power, price)

            println("Машина добавлена!")
        }

        println("Все машины:")

        for (i in 0..2) {
            println("Машина № ${i + 1}")
            cars[i]?.showInfo()
            println("Налог: ${cars[i]?.getTax()} руб.")
        }

        println("Сколько раз запустить функцию в сопрограмме?")
        val n = readLine()!!.toInt()
        if (n <= 0) throw Exception ("Число должно быть больше 0!")

        println("Функция с задержкой:")
        cars[0]?.slowInfo()

        println("Функция в сопрограмме:")
        launch {
            cars[1]?.repeatShow(n)
        }.join()


    } catch (e: NumberFormatException) {
        println("Ошибка: введите число!")
    } catch (e: Exception) {
        println("Ошибка: ${e.message}")
    }
}